package johnsmith.enchantingoverhauled.client;

import johnsmith.enchantingoverhauled.Config;

import johnsmith.enchantingoverhauled.api.enchantment.theme.EnchantmentTheme;
import johnsmith.enchantingoverhauled.api.enchantment.theme.EnchantmentThemes;
import johnsmith.enchantingoverhauled.api.config.type.ColoringMode;

import johnsmith.enchantmentcore.api.tooltip.DynamicDescriptionFormatter;
import johnsmith.enchantmentcore.api.tooltip.formatting.StyleModifier;
import johnsmith.enchantmentcore.api.util.RomanNumeralConverter;
import johnsmith.enchantmentcore.api.registry.EnchantmentEffectComponents;

import net.minecraft.ChatFormatting;
import net.minecraft.util.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.LevelBasedValue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * A centralized utility class for formatting GUI and Tooltip text components
 * according to the mod's configuration standards.
 */
public class UIFormattingUtil {
    public static final Identifier GALACTIC_FONT = Identifier.fromNamespaceAndPath("minecraft", "alt");
    public static final FontDescription GALACTIC_FONT_DESCRIPTION = new FontDescription.Resource(GALACTIC_FONT);

    /**
     * Formats an enchantment name and level into a single Component, applying obfuscation and theme colors.
     */
    public static MutableComponent formatEnchantmentName(Holder<Enchantment> enchantment, int level, boolean obfuscate, ColoringMode themeMode, ColoringMode levelMode, boolean showFirstLevel) {
        MutableComponent nameComponent = enchantment.value().description().copy();
        Style nameStyle = Style.EMPTY;
        Style levelStyle = Style.EMPTY;

        if (obfuscate) {
            nameStyle = nameStyle.withFont(GALACTIC_FONT_DESCRIPTION);
            levelStyle = levelStyle.withFont(GALACTIC_FONT_DESCRIPTION);
        }

        if (themeMode != ColoringMode.NONE) {
            nameStyle = nameStyle.withColor(getColor(enchantment, themeMode));
        }

        if (levelMode != ColoringMode.NONE) {
            levelStyle = levelStyle.withColor(getLevelColor(enchantment, level, levelMode));
        }

        nameComponent.withStyle(nameStyle);

        if (level != 1 || showFirstLevel && enchantment.value().getMaxLevel() != 1) {
            MutableComponent levelComponent = Component.literal(RomanNumeralConverter.toRoman(level)).withStyle(levelStyle);
            nameComponent.append(CommonComponents.SPACE).append(levelComponent);
        }

        return nameComponent;
    }

    /**
     * Formats an enchantment's description, resolving dynamic arguments, indentation, and wrapping.
     */
    public static List<Component> formatEnchantmentDescription(Holder<Enchantment> enchantment, int level, boolean obfuscate, ColoringMode themeMode, ColoringMode levelMode) {
        if (!Config.ENABLE_DESCRIPTION.get()) return new ArrayList<>();

        String baseKey = enchantment.unwrapKey().map(k -> Util.makeDescriptionId("enchantment", k.identifier())).orElse("");
        if (baseKey.isEmpty()) return new ArrayList<>();

        String preciseKey = baseKey + ".description.precise";
        String vagueKey = baseKey + ".description.vague";

        String descriptionString = Component.translatable(preciseKey).getString();
        if (descriptionString.equals(preciseKey)) {
            descriptionString = Component.translatable(vagueKey).getString();
            if (descriptionString.equals(vagueKey) || descriptionString.isEmpty()) {
                return new ArrayList<>();
            }
        }

        if (descriptionString.isEmpty()) return new ArrayList<>();

        return formatRawEnchantmentDescription(enchantment, level, descriptionString, obfuscate, themeMode, levelMode);
    }

    /**
     * Formats an explicit raw description template string for an enchantment, resolving dynamic arguments,
     * context style modifiers ({@code theme}, {@code level}), paragraph breaks, indentation, and wrapping.
     */
    public static List<Component> formatRawEnchantmentDescription(Holder<Enchantment> enchantment, int level, String rawDescription, boolean obfuscate, ColoringMode themeMode, ColoringMode levelMode) {
        if (rawDescription == null || rawDescription.isEmpty()) return new ArrayList<>();

        Map<String, LevelBasedValue> args = enchantment.value().effects().get(EnchantmentEffectComponents.DESCRIPTION_ARGS);
        int maxLevel = Math.max(1, enchantment.value().getMaxLevel());

        Style descStyle = Style.EMPTY.withColor(Config.DESCRIPTION_COLOR.get());
        if (obfuscate) {
            descStyle = descStyle.withFont(GALACTIC_FONT_DESCRIPTION);
        }

        Map<String, StyleModifier> contextStyles = createContextStyleModifiers(enchantment, level, themeMode, levelMode);
        int maxWidth = Config.DESCRIPTION_MAX_LINE_WIDTH.get();
        int indentation = Config.DESCRIPTION_INDENTATION_DEPTH.get();

        List<Component> lines = new ArrayList<>();
        for (String paragraph : rawDescription.split("\\R", -1)) {
            if (paragraph.isEmpty()) {
                lines.add(Component.empty());
                continue;
            }
            MutableComponent root = DynamicDescriptionFormatter.parseAndFormat(paragraph, level, maxLevel, args, descStyle, contextStyles);
            lines.addAll(DynamicDescriptionFormatter.wrapRich(root, maxWidth, indentation));
        }
        return lines;
    }

    /**
     * Creates Enchanting Overhauled's context-bound {@link StyleModifier} map ({@code theme} and {@code level})
     * for the given enchantment and active level.
     */
    public static Map<String, StyleModifier> createContextStyleModifiers(Holder<Enchantment> enchantment, int level, ColoringMode themeMode, ColoringMode levelMode) {
        Map<String, StyleModifier> contextStyles = new HashMap<>();
        contextStyles.put("theme", (style, arg) -> style.withColor(getColor(enchantment, themeMode)));
        contextStyles.put("level", (style, arg) -> style.withColor(getLevelColor(enchantment, level, levelMode)));
        return contextStyles;
    }

    /**
     * Resolves the primary text color for an enchantment based on its theme.
     */
    public static int getColor(Holder<Enchantment> enchantment, ColoringMode mode) {
        if (enchantment.is(EnchantmentTags.CURSE) && mode == ColoringMode.ENCHANTMENT) {
            Integer color = ChatFormatting.RED.getColor();
            return color != null ? color : 0xFFFF0000;
        }

        Minecraft client = Minecraft.getInstance();
        if (client.level != null) {
            ResourceKey<EnchantmentTheme> themeKey = EnchantmentThemes.getThemeKey(client.level.registryAccess(), enchantment);
            var themeRegistry = client.level.registryAccess().lookup(EnchantmentThemes.THEME_REGISTRY_KEY);

            if (themeRegistry.isPresent()) {
                var theme = themeRegistry.get().get(themeKey);
                if (theme.isPresent() && theme.get().value().colorCode().isPresent()) {
                    return theme.get().value().colorCode().get() | 0xFF000000;
                }
            }
        }

        Integer color = ChatFormatting.GRAY.getColor();
        return color != null ? color : 0xFFAAAAAA;
    }

    /**
     * Resolves the level text color for an enchantment based on its value.
     */
    public static int getLevelColor(Holder<Enchantment> enchantment, int level, ColoringMode mode) {
        if (enchantment.is(EnchantmentTags.CURSE) && mode == ColoringMode.ENCHANTMENT) {
            Integer color = ChatFormatting.RED.getColor();
            return color != null ? color : 0xFFFF5555;
        }

        Integer color = getFormattingForLevel(level, enchantment.value().definition()).getColor();
        return color != null ? color | 0xFF000000 : 0xFFAAAAAA;
    }

    /**
     * Resolves the formatting for a specific level.
     */
    public static ChatFormatting getFormattingForLevel(int level, Enchantment.EnchantmentDefinition definition) {
        if (level > definition.maxLevel()) {
            return ChatFormatting.LIGHT_PURPLE;
        }
        return switch (level) {
            case 1 -> ChatFormatting.WHITE;
            case 2 -> ChatFormatting.YELLOW;
            default -> ChatFormatting.AQUA;
        };
    }
}