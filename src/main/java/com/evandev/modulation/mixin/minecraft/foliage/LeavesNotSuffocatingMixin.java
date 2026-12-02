package com.evandev.modulation.mixin.minecraft.foliage;

import com.evandev.modulation.mixin.minecraft.accessor.BlockPropertiesAccessor;
import com.evandev.modulation.modules.vanilla.PassableFoliageModule;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
//? if >=26.3
//import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(LeavesBlock.class)
public class LeavesNotSuffocatingMixin {

    @ModifyArg(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;<init>(Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)V"))
    private static BlockBehaviour.Properties modulation$neverSuffocate(BlockBehaviour.Properties properties) {
        BlockPropertiesAccessor accessor = (BlockPropertiesAccessor) properties;
        BlockBehaviour.StatePredicate suffocating = accessor.modulation$getIsSuffocating();
        //? if >=26.3 {
        /*BlockBehaviour.StateArgumentPredicate<AABB> viewBlocking = accessor.modulation$getIsViewBlocking();
        return properties
                .isSuffocating((state, level, pos) -> !PassableFoliageModule.LEAVES_NOT_SUFFOCATING.on() && suffocating.test(state, level, pos))
                .isViewBlocking((state, level, pos, box) -> !PassableFoliageModule.LEAVES_NOT_SUFFOCATING.on() && viewBlocking.test(state, level, pos, box));
        *///?} else {
        BlockBehaviour.StatePredicate viewBlocking = accessor.modulation$getIsViewBlocking();
        return properties
                .isSuffocating((state, level, pos) -> !PassableFoliageModule.LEAVES_NOT_SUFFOCATING.on() && suffocating.test(state, level, pos))
                .isViewBlocking((state, level, pos) -> !PassableFoliageModule.LEAVES_NOT_SUFFOCATING.on() && viewBlocking.test(state, level, pos));
        //?}
    }
}
