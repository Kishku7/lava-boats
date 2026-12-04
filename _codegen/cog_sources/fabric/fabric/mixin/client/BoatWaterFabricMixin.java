package com.kishku7.lavaboats.fabric.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import com.kishku7.lavaboats.ModEntities;

import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
//[[[cog
// import sys; sys.path.insert(0, codegen); import compat_fabric as compat
// cog.outl("import " + compat.boat_pkg(ver) + "." + compat.boat_base_type(ver) + ";")
//]]]
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
//[[[end]]]
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;

/** Buoyancy detection: wrap FluidState.is(WATER) so lava counts for our boats; stacks with other mods. */
//[[[cog
// cog.outl("@Mixin(" + compat.boat_base_type(ver) + ".class)")
//]]]
@Mixin(AbstractBoat.class)
//[[[end]]]
public abstract class BoatWaterFabricMixin {

    @WrapOperation(
            method = {"checkInWater", "isUnderwater", "getWaterLevelAbove"},
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/world/level/material/FluidState;is(Lnet/minecraft/tags/TagKey;)Z"),
            // One call site per method in every MC version 1.20 - 26.3; require all three so a
            // partial application can never pass silently (defaultRequire 1 would accept 1 of 3).
            require = 3
    )
    // 26.4 deprecates FluidTags.WATER/LAVA but they still resolve and are the only tags that exist on every
    // supported version; the new fluid-category tags have no pre-26.4 equivalent.
    @SuppressWarnings("deprecation")
    private boolean lavaboats$treatLavaAsWater(FluidState state, TagKey<Fluid> tag, Operation<Boolean> original) {
        if (original.call(state, tag)) {
            return true;
        }
        Entity self = (Entity) (Object) this;
        return FluidTags.WATER.equals(tag) && ModEntities.isLavaBoat(self.getType()) && state.is(FluidTags.LAVA);
    }
}
