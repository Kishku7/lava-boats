package com.kishku7.lavaboats.item;

import java.util.function.Supplier;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.BoatItem;

/**
 * A lava boat's item. It IS a vanilla {@link BoatItem}, so vanilla's own placing code runs and
 * anything another mod does to boat items (placement hooks, durability, names, upgrades) applies
 * to lava boats too. The one difference -- which entity gets created -- is swapped in by
 * {@code BoatItemPlaceMixin}.
 */
public class LavaBoatItem extends BoatItem {
    private final Supplier<? extends EntityType<? extends Boat>> type;

    public LavaBoatItem(Supplier<? extends EntityType<? extends Boat>> type, Properties properties) {
        // hasChest/variant only steer vanilla's constructor choice, which the mixin replaces; the
        // chest entity types create ChestBoat themselves.
        super(false, Boat.Type.OAK, properties);
        this.type = type;
    }

    public EntityType<? extends Boat> entityType() {
        return this.type.get();
    }
}
