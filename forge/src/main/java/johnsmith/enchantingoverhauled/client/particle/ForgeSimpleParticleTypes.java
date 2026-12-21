package johnsmith.enchantingoverhauled.client.particle;

import johnsmith.enchantingoverhauled.mixin.client.particle.ParticleResourcesInvoker;
import johnsmith.enchantingoverhauled.particle.SimpleParticleTypes;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.core.WritableRegistry;
import net.minecraftforge.registries.RegisterEvent;

public final class ForgeSimpleParticleTypes {

    @SuppressWarnings("unchecked")
    public static void initialize(RegisterEvent event) {
        if (event.getRegistryKey().equals(ClientRegistries.PARTICLE_PROVIDER)) {
            ParticleResourcesInvoker.invokeRegister(
                    (WritableRegistry<ParticleProvider<?>>) BuiltInClientRegistries.PARTICLE_PROVIDER,
                    SimpleParticleTypes.SGA_RUNE.type(),
                    SgaRuneParticle.Provider::new
            );
        }
    }

    private ForgeSimpleParticleTypes() {}
}