// SHARED SOURCE -- canonical location: _codegen/cog_sources/shared_legacy. Cell gen/ copies are
// materialized from here by scripts/cog-gen.ps1 (legacy era only); edit ONLY this copy.
package com.kishku7.lavaboats.client;

import java.util.EnumMap;
import java.util.Map;

import com.kishku7.lavaboats.LavaBoats;
import com.kishku7.lavaboats.mixin.client.BoatRendererAccessor;
import com.mojang.datafixers.util.Pair;

//[[[cog
// import sys; sys.path.insert(0, codegen); import compat_core
// compat_core.emit_environment_imports(cog, loader)
//]]]
//[[[end]]]
import net.minecraft.client.model.BoatModel;
import net.minecraft.client.model.ChestBoatModel;
import net.minecraft.client.model.ListModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.vehicle.Boat;

/**
 * Renders a lava boat with our texture. It IS vanilla's {@link BoatRenderer} and does not override
 * render(), so whatever other mods draw on boats appears on lava boats as well.
 */
//[[[cog
// compat_core.emit_environment(cog, loader)
//]]]
//[[[end]]]
@SuppressWarnings("this-escape") // the accessor call must run on this instance
public class LavaBoatRenderer extends BoatRenderer {

    //[[[cog
    // for n, p in [("CRIMSON", "boat/crimson"), ("WARPED", "boat/warped"),
    //              ("CRIMSON_CHEST", "chest_boat/crimson"), ("WARPED_CHEST", "chest_boat/warped")]:
    //     cog.outl("public static final ResourceLocation {0} =".format(n))
    //     cog.outl("        {0};".format(compat_core.make_id(ver, "LavaBoats.MOD_ID", '"textures/entity/{0}.png"'.format(p), loader)))
    //]]]
    //[[[end]]]

    public LavaBoatRenderer(EntityRendererProvider.Context ctx, ResourceLocation texture, boolean chest) {
        super(ctx, chest);
        ModelPart part = ctx.bakeLayer(chest
                ? ModelLayers.createChestBoatModelName(Boat.Type.OAK)
                : ModelLayers.createBoatModelName(Boat.Type.OAK));
        ListModel<Boat> model = chest ? new ChestBoatModel(part) : new BoatModel(part);
        Map<Boat.Type, Pair<ResourceLocation, ListModel<Boat>>> resources = new EnumMap<>(Boat.Type.class);
        for (Boat.Type variant : Boat.Type.values()) {
            resources.put(variant, Pair.of(texture, model));
        }
        ((BoatRendererAccessor) this).lavaboats$setBoatResources(resources);
    }
}
