package johnsmith.enchantingoverhauled.client.render.entity;

import johnsmith.enchantingoverhauled.entity.Entities;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class NeoForgeEntityRenderers {
    public static void initialize(RegisterEvent event) {
        event.register(ClientRegistries.ENTITY_RENDERER, helper -> {
            for (Entities entity : Entities.values()) {
                helper.register(BuiltInRegistries.ENTITY_TYPE.getKey(entity.get()), EntityRenderers.getRenderer(entity));
            }
        });
    }

    private NeoForgeEntityRenderers() {}
}