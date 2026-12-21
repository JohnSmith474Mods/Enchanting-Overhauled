package johnsmith.enchantingoverhauled.client;

import johnsmith.enchantingoverhauled.client.gui.screen.ForgeMenuScreens;
import johnsmith.enchantingoverhauled.client.particle.ForgeSimpleParticleTypes;
import johnsmith.enchantingoverhauled.client.render.entity.ForgeEntityRenderers;
import johnsmith.enchantingoverhauled.client.render.entity.model.ForgeModelLayers;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.RegisterEvent;

public class ForgeClient {

    public static void initialize(BusGroup eventBus) {
        // Common init
        Common.initialize();

        // Platform init
        RegisterEvent.getBus(eventBus).addListener(ForgeMenuScreens::initialize);
        RegisterEvent.getBus(eventBus).addListener(ForgeSimpleParticleTypes::initialize);
        RegisterEvent.getBus(eventBus).addListener(ForgeEntityRenderers::initialize);
        EntityRenderersEvent.RegisterLayerDefinitions.BUS.addListener(ForgeModelLayers::initialize);
    }
}