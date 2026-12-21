package johnsmith.enchantingoverhauled.client.gui.screen;

import johnsmith.enchantingoverhauled.client.gui.screen.enchant.EnchantmentScreen;
import johnsmith.enchantingoverhauled.client.gui.screen.scribe.ScribeScreen;
import johnsmith.enchantingoverhauled.menu.MenuTypes;
import johnsmith.enchantingoverhauled.menu.enchant.EnchantmentMenu;
import johnsmith.enchantingoverhauled.menu.scribe.ScribeMenu;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class NeoForgeMenuScreens {
    public static void initialize(RegisterEvent event) {
        event.register(ClientRegistries.MENU_SCREEN, helper -> {
            helper.register(
                    BuiltInRegistries.MENU.getKey(MenuTypes.ENCHANT.get()),
                    (MenuScreens.ScreenConstructor<EnchantmentMenu, EnchantmentScreen>) EnchantmentScreen::new
            );
            helper.register(
                    BuiltInRegistries.MENU.getKey(MenuTypes.SCRIBE.get()),
                    (MenuScreens.ScreenConstructor<ScribeMenu, ScribeScreen>) ScribeScreen::new
            );
        });
    }

    private NeoForgeMenuScreens() {}
}