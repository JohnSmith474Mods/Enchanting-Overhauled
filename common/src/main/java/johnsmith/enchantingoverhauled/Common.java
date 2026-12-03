package johnsmith.enchantingoverhauled;

import johnsmith.enchantingoverhauled.api.damagesource.DamageTypes;
import johnsmith.enchantingoverhauled.api.enchantment.recipe.EnchantRecipes;
import johnsmith.enchantingoverhauled.api.enchantment.school.MagicSchools;
import johnsmith.enchantingoverhauled.api.enchantment.spellfield.AiSpellFields;
import johnsmith.enchantingoverhauled.api.enchantment.theme.EnchantmentThemes;
import johnsmith.enchantingoverhauled.item.enchantment.spellfield.SpellFieldEffects;

import johnsmith.enchantmentcore.api.registry.ValueImporterRegistry;

/**
 * The common entry point for Enchanting Overhauled.
 * <p>
 * Only initializes static {@link net.minecraft.resources.ResourceKey} definitions that do not
 * mutate frozen vanilla {@link net.minecraft.core.registries.BuiltInRegistries}, ensuring compatibility
 * with NeoForge and Forge's strict {@code RegisterEvent} lifecycle.
 */
public final class Common {
    public static void initialize() {
        Config.MANAGER.init();
        ValueImporterRegistry.registerTargetConfigId(Constants.MOD_ID, Config.ENCHANTMENTS_CONFIG.id());
        SpellFieldEffects.registerDataTransformerProperties();

        EnchantmentThemes.initialize();
        MagicSchools.initialize();
        EnchantRecipes.initialize();
        AiSpellFields.initialize();

        DamageTypes.initialize();
    }

    private Common() {}
}