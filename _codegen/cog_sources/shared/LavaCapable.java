// SHARED SOURCE -- canonical location: _codegen/cog_sources/shared; edit ONLY this copy.
package com.kishku7.lavaboats;

//[[[cog
// import sys; sys.path.insert(0, codegen); import compat_core
// compat_core.emit_id_type_import(cog, loader, ver)
//]]]
//[[[end]]]
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * What counts as lava-worthy. Lava Boats' own boats always do; any other mod (or data pack) can add
 * its boats to the {@code lavaboats:lava_capable} entity type tag and their items to the item tag of
 * the same name, keeping its own models, textures and hitbox. No code or dependency needed.
 */
public final class LavaCapable {
    //[[[cog
    // _id = compat_core.make_id(ver, "LavaBoats.MOD_ID", '"lava_capable"', loader)
    // cog.outl("public static final TagKey<EntityType<?>> BOAT_TAG =")
    // cog.outl("        TagKey.create(Registries.ENTITY_TYPE, " + _id + ");")
    // cog.outl("public static final TagKey<Item> ITEM_TAG =")
    // cog.outl("        TagKey.create(Registries.ITEM, " + _id + ");")
    //]]]
    //[[[end]]]

    private LavaCapable() {}

    /** True if boats of this type sail on lava, never burn and shield their riders. */
    @SuppressWarnings("deprecation") // builtInRegistryHolder: the tag check present on every version
    public static boolean boat(EntityType<?> type) {
        return ModEntities.isLavaBoat(type) || type.builtInRegistryHolder().is(BOAT_TAG);
    }

    /** True if this dropped item survives lava and floats to the surface. */
    public static boolean item(ItemStack stack) {
        return ModItems.isLavaBoatItem(stack) || stack.is(ITEM_TAG);
    }
}
