package com.evandev.modulation.mixin.minecraft.visual.client;

import com.evandev.modulation.modules.vanilla.VanillaVisualModule;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public class LivingEntityEffectParticlesMixin {

    @WrapOperation(method = "tickEffects", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"))
    private void modulation$hideOwnInFirstPerson(Level level, ParticleOptions particle, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed, Operation<Void> original) {
        if (level.isClientSide() && VanillaVisualModule.HIDE_OWN_EFFECT_PARTICLES.on()) {
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.getCameraEntity() == (Object) this && minecraft.options.getCameraType().isFirstPerson()) {
                return;
            }
        }
        original.call(level, particle, x, y, z, xSpeed, ySpeed, zSpeed);
    }
}
