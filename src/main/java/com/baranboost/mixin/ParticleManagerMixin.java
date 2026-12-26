package com.baranboost.mixin;

import com.baranboost.BaranBoostConfig;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.concurrent.ThreadLocalRandom;

@Mixin(ParticleManager.class)
public abstract class ParticleManagerMixin {
    @Inject(method = "addParticle(Lnet/minecraft/client/particle/Particle;)V",
            at = @At("HEAD"), cancellable = true)
    private void baranboost$reduceParticleLoad(Particle particle, CallbackInfo callback) {
        if (BaranBoostConfig.isParticleReductionEnabled()
                && ThreadLocalRandom.current().nextBoolean()) {
            callback.cancel();
        }
    }
}
