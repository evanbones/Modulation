package com.evandev.modulation.blocks;

//? if >=26.4 {
/*import com.evandev.modulation.mixin.minecraft.accessor.ConcretePowderBlockAccessor;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.block.ConcretePowderBlock;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.gameevent.GameEvent;

public class ConcretePowderDispenseBehavior implements DispenseBehavior {
    public static final ConcretePowderDispenseBehavior INSTANCE = new ConcretePowderDispenseBehavior();
    private static final MapCodec<ConcretePowderDispenseBehavior> CODEC = MapCodec.unit(INSTANCE);

    @Override
    public DispenseResult execute(BlockSource source, ItemStack dispensed) {
        ServerLevel level = source.level();
        BlockPos pos = source.pos();
        BlockPos target = pos.relative(source.state().getValue(DispenserBlock.FACING));
        if (!dispensed.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).is(Potions.WATER)
                || !(level.getBlockState(target).getBlock() instanceof ConcretePowderBlock powder)) {
            return DispenseResult.failure();
        }

        RandomSource random = level.getRandom();
        for (int i = 0; i < 5; i++) {
            level.sendParticles(ParticleTypes.SPLASH, pos.getX() + random.nextDouble(), pos.getY() + 1, pos.getZ() + random.nextDouble(), 1, 0.0, 0.0, 0.0, 1.0);
        }
        level.playSound(null, pos, SoundEvents.BOTTLE_EMPTY, SoundSource.BLOCKS, 1.0F, 1.0F);
        level.gameEvent(null, GameEvent.FLUID_PLACE, pos);
        level.setBlockAndUpdate(target, ((ConcretePowderBlockAccessor) powder).modulation$getConcrete().defaultBlockState());
        return DispenseBehavior.consumeWithRemainder(source, dispensed, new ItemStack(Items.GLASS_BOTTLE));
    }

    @Override
    public MapCodec<ConcretePowderDispenseBehavior> codec() {
        return CODEC;
    }
}
*///?}
