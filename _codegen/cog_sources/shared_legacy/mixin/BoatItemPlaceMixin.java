package com.kishku7.lavaboats.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import com.kishku7.lavaboats.item.LavaBoatItem;

import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.level.Level;

/** Legacy (pre-1.21.2): vanilla's boat item builds a plain Boat; for ours, build the lava boat type. */
@Mixin(BoatItem.class)
public abstract class BoatItemPlaceMixin {
    @WrapOperation(method = "getBoat", at = @At(value = "NEW", target = "net/minecraft/world/entity/vehicle/Boat"))
    private Boat lavaboats$createLavaBoat(Level level, double x, double y, double z, Operation<Boat> original) {
        if ((Object) this instanceof LavaBoatItem item) {
            Boat boat = item.entityType().create(level);
            if (boat != null) {
                boat.setPos(x, y, z);
                boat.xo = x;
                boat.yo = y;
                boat.zo = z;
                return boat;
            }
        }
        return original.call(level, x, y, z);
    }
}
