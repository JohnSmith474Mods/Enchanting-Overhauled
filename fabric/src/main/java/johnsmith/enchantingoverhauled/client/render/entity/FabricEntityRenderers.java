package johnsmith.enchantingoverhauled.client.render.entity;

import johnsmith.enchantingoverhauled.entity.Entities;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public final class FabricEntityRenderers {
    public static void initialize() {
        for (Entities entity : Entities.values()) {
            Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, BuiltInRegistries.ENTITY_TYPE.getKey(entity.get()), EntityRenderers.getRenderer(entity));
        }
    }

    private FabricEntityRenderers() {}
}
