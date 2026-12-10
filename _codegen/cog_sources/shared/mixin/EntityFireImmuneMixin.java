// SHARED SOURCE -- canonical location: _codegen/cog_sources/shared. Pre-26 cell gen/ copies are
// materialized from here by scripts/cog-gen.ps1; the plain 26-shaped twin lives in shared_minecraft (keep in sync).
package com.kishku7.lavaboats.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.kishku7.lavaboats.LavaCapable;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;

/**
 * Fire safety. A lava-capable boat, anything riding one, and a lava-capable dropped item report
 * {@code fireImmune() == true} - no fire/lava damage, never ignited, no flame overlay.
 * Vanilla Mixin injectors only (no MixinExtras) so no runtime lib is required on any loader.
 */
@Mixin(Entity.class)
public abstract class EntityFireImmuneMixin {

    @Inject(method = "fireImmune", at = @At("RETURN"), cancellable = true)
    private void lavaboats$lavaWorthyThingsDontBurn(CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ()) {
            return;
        }
        Entity self = (Entity) (Object) this;
        Entity vehicle = self.getVehicle();
        // Our own boats are built fire-immune; the type check covers other mods' tagged boats.
        if ((vehicle != null && LavaCapable.boat(vehicle.getType()))
                || LavaCapable.boat(self.getType())
                || (self instanceof ItemEntity item && item.getItem().is(LavaCapable.ITEM_TAG))) {
            cir.setReturnValue(true);
        }
    }
}
