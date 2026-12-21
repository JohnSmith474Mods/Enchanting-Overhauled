package johnsmith.enchantingoverhauled.client.gui.screen;

import johnsmith.enchantingoverhauled.client.gui.screen.enchant.EnchantmentScreen;
import johnsmith.enchantingoverhauled.client.gui.screen.scribe.ScribeScreen;
import johnsmith.enchantingoverhauled.menu.MenuTypes;
import johnsmith.enchantingoverhauled.menu.enchant.EnchantmentMenu;
import johnsmith.enchantingoverhauled.menu.scribe.ScribeMenu;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class FabricMenuScreens {
    public static void initialize() {
        Registry.register(
                BuiltInClientRegistries.MENU_SCREEN,
                BuiltInRegistries.MENU.getKey(MenuTypes.ENCHANT.get()),
                (MenuScreens.ScreenConstructor<EnchantmentMenu, EnchantmentScreen>) EnchantmentScreen::new
        );
        Registry.register(
                BuiltInClientRegistries.MENU_SCREEN,
                BuiltInRegistries.MENU.getKey(MenuTypes.SCRIBE.get()),
                (MenuScreens.ScreenConstructor<ScribeMenu, ScribeScreen>) ScribeScreen::new
        );
    }
}
