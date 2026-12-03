package johnsmith.enchantingoverhauled.registry;

import johnsmith.enchantingoverhauled.api.enchantment.recipe.EnchantRecipe;
import johnsmith.enchantingoverhauled.api.enchantment.recipe.EnchantRecipes;
import johnsmith.enchantingoverhauled.api.enchantment.school.MagicSchool;
import johnsmith.enchantingoverhauled.api.enchantment.school.MagicSchools;
import johnsmith.enchantingoverhauled.api.enchantment.spellfield.AiSpellField;
import johnsmith.enchantingoverhauled.api.enchantment.spellfield.AiSpellFields;
import johnsmith.enchantingoverhauled.api.enchantment.theme.EnchantmentTheme;
import johnsmith.enchantingoverhauled.api.enchantment.theme.EnchantmentThemes;
import johnsmith.enchantingoverhauled.api.loot.LootInjection;
import johnsmith.enchantingoverhauled.api.loot.LootInjections;
import net.neoforged.neoforge.registries.NewDatapackRegistryEvent;

public final class NeoForgeRegistries {

    public static void initialize(NewDatapackRegistryEvent event) {
        event.worldRegistry(EnchantmentThemes.THEME_REGISTRY_KEY, EnchantmentTheme.CODEC, EnchantmentTheme.CODEC);
        event.worldRegistry(MagicSchools.REGISTRY_KEY, MagicSchool.CODEC, MagicSchool.CODEC);
        event.worldRegistry(EnchantRecipes.RECIPE_REGISTRY_KEY, EnchantRecipe.CODEC, EnchantRecipe.CODEC);
        event.worldRegistry(AiSpellFields.REGISTRY_KEY, AiSpellField.CODEC, AiSpellField.CODEC);
        event.worldRegistry(LootInjections.REGISTRY_KEY, LootInjection.CODEC, LootInjection.CODEC);
    }

    private NeoForgeRegistries() {}
}