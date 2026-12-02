package com.evandev.modulation.mixin.minecraft.accessor;

import net.minecraft.world.level.block.state.BlockBehaviour;
//? if >=26.3
//import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(BlockBehaviour.Properties.class)
public interface BlockPropertiesAccessor {

    @Accessor("isSuffocating")
    BlockBehaviour.StatePredicate modulation$getIsSuffocating();

    @Accessor("isViewBlocking")
    //? if >=26.3 {
    /*BlockBehaviour.StateArgumentPredicate<AABB> modulation$getIsViewBlocking();
    *///?} else {
    BlockBehaviour.StatePredicate modulation$getIsViewBlocking();
    //?}
}
