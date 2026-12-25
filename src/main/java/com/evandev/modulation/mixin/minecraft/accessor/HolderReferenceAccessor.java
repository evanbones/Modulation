package com.evandev.modulation.mixin.minecraft.accessor;

import net.minecraft.core.Holder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

//? if >=26.4 {
/*import it.unimi.dsi.fastutil.objects.ReferenceSet;
*///?} else {
import java.util.Set;
//?}

@Mixin(Holder.Reference.class)
public interface HolderReferenceAccessor {
    @Accessor("tags")
    //? if >=26.4 {
    /*ReferenceSet<?> getTags();
    *///?} else {
    Set<?> getTags();
    //?}
}
