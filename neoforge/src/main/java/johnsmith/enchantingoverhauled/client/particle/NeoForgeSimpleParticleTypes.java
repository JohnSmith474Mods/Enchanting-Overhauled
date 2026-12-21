package johnsmith.enchantingoverhauled.client.particle;

import johnsmith.enchantingoverhauled.particle.SimpleParticleTypes;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.ParticleResources;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

public final class NeoForgeSimpleParticleTypes {
    public static void initialize(RegisterEvent event) {
        event.register(ClientRegistries.PARTICLE_PROVIDER, helper -> helper.register(
                BuiltInRegistries.PARTICLE_TYPE.getKey(SimpleParticleTypes.SGA_RUNE.type()),
                ParticleResources.instantiateSpriteParticleRegistration(SimpleParticleTypes.SGA_RUNE.type(), SgaRuneParticle.Provider::new)
        ));
    }

    private NeoForgeSimpleParticleTypes() {}
}