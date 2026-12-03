package johnsmith.enchantingoverhauled.client;

import johnsmith.enchantingoverhauled.client.gui.screen.NeoForgeMenuScreens;
import johnsmith.enchantingoverhauled.client.particle.NeoForgeSimpleParticleTypes;
import johnsmith.enchantingoverhauled.client.render.entity.NeoForgeEntityRenderers;
import johnsmith.enchantingoverhauled.client.render.entity.model.NeoForgeModelLayers;
import net.neoforged.bus.api.IEventBus;

public class NeoForgeClient {

    public static void initialize(IEventBus eventBus) {
        // Common init
        Common.initialize();

        // Platform init
        eventBus.addListener(NeoForgeMenuScreens::initialize);
        eventBus.addListener(NeoForgeSimpleParticleTypes::initialize);
        eventBus.addListener(NeoForgeModelLayers::initialize);
        eventBus.addListener(NeoForgeEntityRenderers::initialize);
    }
}