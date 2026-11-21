package com.evandev.modulation.mixin.minecraft.accessor;

//? if <26.3 {
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

@Mixin(AxeItem.class)
public interface AxeItemAccessor {
    @Accessor("STRIPPABLES")
    static Map<Block, Block> modulation$getStrippables() {
        throw new AssertionError();
    }
}
//?}
