package com.evandev.modulation.util;

import com.evandev.modulation.modules.vanilla.VanillaGameplayModule;
import net.minecraft.core.BlockPos;
import net.minecraft.world.RandomizableContainer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.List;

public class TargetHelper {

    private static final double TARGET_RANGE = 16.0;
    private static final int REVEAL_TICKS = 60;

    public static boolean isLootContainerBlocked(Level level, BlockPos pos, Player player) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (!(blockEntity instanceof RandomizableContainer container) || container.getLootTable() == null) {
            return false;
        }
        List<Mob> targeting = getTargetingMobs(level, player);
        if (targeting.isEmpty()) {
            return false;
        }
        if (!level.isClientSide() && VanillaGameplayModule.REVEAL_TARGETING_MONSTERS.on()) {
            for (Mob mob : targeting) {
                mob.addEffect(new MobEffectInstance(MobEffects.GLOWING, REVEAL_TICKS));
            }
        }
        return true;
    }

    private static List<Mob> getTargetingMobs(Level level, Player player) {
        if (player.isCreative() || player.isSpectator()) {
            return List.of();
        }
        return level.getEntitiesOfClass(Mob.class, player.getBoundingBox().inflate(TARGET_RANGE), mob -> mob.isAlive() && mob.getTarget() == player);
    }
}
