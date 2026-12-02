package com.evandev.modulation.mixin.minecraft.foliage;

import com.evandev.modulation.modules.vanilla.PassableFoliageModule;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
//? if >=26.1 {
/*import net.minecraft.server.level.PlayerSpawnFinder;
*///?} else {
import net.minecraft.server.level.PlayerRespawnLogic;
//?}
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//? if >=26.1 {
/*@Mixin(PlayerSpawnFinder.class)
*///?} else {
@Mixin(PlayerRespawnLogic.class)
//?}
public class NoLeafSpawnsMixin {

    @Inject(method = {"getOverworldRespawnPos", "getLevelRespawnPos"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;isFaceFull(Lnet/minecraft/world/phys/shapes/VoxelShape;Lnet/minecraft/core/Direction;)Z"), cancellable = true)
    private static void modulation$rejectLeaves(ServerLevel level, int x, int z, CallbackInfoReturnable<BlockPos> cir, @Local BlockState state) {
        if (state.is(BlockTags.LEAVES) && PassableFoliageModule.NO_LEAF_SPAWNS.on()) {
            cir.setReturnValue(null);
        }
    }
}
