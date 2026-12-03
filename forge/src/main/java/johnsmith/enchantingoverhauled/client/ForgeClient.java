package johnsmith.enchantingoverhauled.client;

import johnsmith.enchantingoverhauled.client.gui.screen.ForgeMenuScreens;
import johnsmith.enchantingoverhauled.client.particle.ForgeSimpleParticleTypes;
import johnsmith.enchantingoverhauled.client.render.entity.ForgeEntityRenderers;
import johnsmith.enchantingoverhauled.client.render.entity.model.ForgeModelLayers;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public class ForgeClient {

    public static void initialize(BusGroup eventBus) {
        // Common init
        Common.initialize();

        // Platform init
        FMLClientSetupEvent.getBus(eventBus).addListener(ForgeMenuScreens::initialize);
        RegisterParticleProvidersEvent.BUS.addListener(ForgeSimpleParticleTypes::initialize);
        EntityRenderersEvent.RegisterLayerDefinitions.BUS.addListener(ForgeModelLayers::initialize);
        EntityRenderersEvent.RegisterRenderers.BUS.addListener(ForgeEntityRenderers::initialize);
    }
}