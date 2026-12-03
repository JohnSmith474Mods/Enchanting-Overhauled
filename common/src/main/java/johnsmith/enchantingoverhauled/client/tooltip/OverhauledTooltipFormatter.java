package johnsmith.enchantingoverhauled.client.tooltip;

import johnsmith.enchantingoverhauled.Config;
import johnsmith.enchantingoverhauled.Constants;
import johnsmith.enchantingoverhauled.api.lib.EnchantmentLib;
import johnsmith.enchantingoverhauled.client.UIFormattingUtil;
import johnsmith.enchantingoverhauled.api.config.type.EnchantmentHeaderMode;
import johnsmith.enchantingoverhauled.api.config.type.ObfuscationLevel;
import johnsmith.enchantingoverhauled.api.tag.Tags;

import johnsmith.enchantmentcore.api.tooltip.DynamicDescriptionFormatter;
import johnsmith.enchantmentcore.api.tooltip.EnchantmentTooltipFormatter;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Custom {@link EnchantmentTooltipFormatter} implementation for Enchanting Overhauled.
 * <p>
 * Applies configurable curse concealment, Standard Galactic Alphabet obfuscation,
 * section headers, theme/level coloring, and dynamic enchantment descriptions to item tooltips.
 */
public class OverhauledTooltipFormatter implements EnchantmentTooltipFormatter {
    private static final Identifier ID = Identifier.fromNamespaceAndPath(Constants.MOD_ID, "overhauled");

    private static final List<ContextStyle> CONTEXT_STYLES = List.of(
            ContextStyle.of(
                    DynamicDescriptionFormatter.ModifierMetadata.style("theme")
                            .syntax("<theme:text>")
                            .description("Colors enclosed text using the enchantment's assigned Enchantment Theme color")
                            .snippet("<theme:>", 1)
                            .icon(johnsmith.enchantingoverhauled.item.Items.ENCHANTED_TOME::get)
                            .build(),
                    (style, arg) -> style
            ),
            ContextStyle.of(
                    DynamicDescriptionFormatter.ModifierMetadata.style("level")
                            .syntax("<level:text>")
                            .description("Colors enclosed text according to the enchantment's active level tier")
                            .snippet("<level:>", 1)
                            .icon(() -> Items.EXPERIENCE_BOTTLE)
                            .build(),
                    (style, arg) -> style
            )
    );

    @Override
    public Identifier getId() {
        return ID;
    }

    @Override
    public Component getDisplayName() {
        return Component.literal(Constants.MOD_NAME);
    }

    @Override
    public boolean isEnabled() {
        return Config.ENABLE_TOOLTIP_MODIFICATIONS.get();
    }

    @Override
    public int getPriority() {
        return Config.TOOLTIP_FORMATTER_PRIORITY.get();
    }

    @Override
    public List<ContextStyle> getContextStyles() {
        return CONTEXT_STYLES;
    }

    @Override
    public String getDescriptionKey(Identifier enchantmentId) {
        if (enchantmentId == null) {
            return "enchantment.unknown.description.precise";
        }
        return Util.makeDescriptionId("enchantment", enchantmentId) + ".description.precise";
    }

    @Override
    public Optional<List<Component>> format(Holder<Enchantment> enchantment, int level, ItemStack stack) {
        List<Component> tooltip = new ArrayList<>();

        boolean isStored = stack.has(DataComponents.STORED_ENCHANTMENTS);
        boolean obfuscate = this.shouldObfuscate(stack, isStored);

        boolean conceilCurse = this.conceilCurse(enchantment, isStored);
        if (conceilCurse) return Optional.of(new ArrayList<>());

        this.injectHeader(tooltip, enchantment, stack, isStored);

        tooltip.add(UIFormattingUtil.formatEnchantmentName(enchantment, level, obfuscate, Config.THEME_COLORING.get(), Config.LEVEL_COLORING_LEVEL.get(), Config.SHOW_FIRST_LEVEL.get()));
        tooltip.addAll(UIFormattingUtil.formatEnchantmentDescription(enchantment, level, obfuscate, Config.THEME_COLORING.get(), Config.LEVEL_COLORING_LEVEL.get()));

        return Optional.of(tooltip);
    }

    @Override
    public List<Component> formatPreview(Holder<Enchantment> enchantment, int level, ItemStack itemStack, String rawDescriptionOverride) {
        List<Component> tooltip = new ArrayList<>();
        tooltip.add(UIFormattingUtil.formatEnchantmentName(
                enchantment,
                level,
                false,
                Config.THEME_COLORING.get(),
                Config.LEVEL_COLORING_LEVEL.get(),
                Config.SHOW_FIRST_LEVEL.get()
        ));
        tooltip.addAll(UIFormattingUtil.formatRawEnchantmentDescription(
                enchantment,
                level,
                rawDescriptionOverride,
                false,
                Config.THEME_COLORING.get(),
                Config.LEVEL_COLORING_LEVEL.get()
        ));
        return tooltip;
    }

    /**
     * Checks whether the given enchantment is a curse that should be hidden on the tooltip
     * according to {@link Config#CURSE_CONCEALMENT_MODE}.
     *
     * @param enchantment The enchantment holder to inspect.
     * @param isStored    {@code true} if the stack stores enchantments rather than applying them.
     * @return {@code true} if the enchantment should be concealed, {@code false} otherwise.
     */
    private boolean conceilCurse(Holder<Enchantment> enchantment, boolean isStored) {
        return EnchantmentLib.isCurseConcealed(enchantment, isStored);
    }

    private void injectHeader(List<Component> tooltip, Holder<Enchantment> enchantment, ItemStack stack, boolean isStored) {
        EnchantmentHeaderMode mode = Config.ENCHANTMENT_HEADER_MODE.get();
        if (mode == EnchantmentHeaderMode.NONE) return;
        if (isStored && mode == EnchantmentHeaderMode.APPLIED) return;
        if (!isStored && mode == EnchantmentHeaderMode.STORED) return;

        ItemEnchantments enchantments = stack.getOrDefault(isStored ? DataComponents.STORED_ENCHANTMENTS : DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY);

        // Only draw the header once by checking if the current enchantment is the first entry in the map
        if (!enchantments.isEmpty() && enchantments.entrySet().iterator().next().getKey().equals(enchantment)) {
            Component baseHeader = Component.translatable(isStored ? "item.enchanting_overhauled.stored_enchantments" : "item.enchanting_overhauled.applied_enchantments");
            tooltip.add(baseHeader.copy().withColor(Config.HEADER_COLOR_VALUE.get()));
        }
    }

    private boolean shouldObfuscate(ItemStack stack, boolean isStored) {
        if (!isStored || stack == null || stack.isEmpty()) return false;

        ObfuscationLevel obsLevel = Config.OBFUSCATION_LEVEL.get();
        if (obsLevel == ObfuscationLevel.NONE) return false;
        if (obsLevel == ObfuscationLevel.FULL) return true;

        boolean isFleeting = stack.is(Tags.FLEETING_ENCHANTMENT_SOURCE);
        boolean isPersistent = stack.is(Tags.PERSISTENT_ENCHANTMENT_SOURCE);

        if (obsLevel == ObfuscationLevel.FLEETING) return isFleeting;
        if (obsLevel == ObfuscationLevel.UNTAGGED) return isFleeting || !isPersistent;

        return false;
    }
}