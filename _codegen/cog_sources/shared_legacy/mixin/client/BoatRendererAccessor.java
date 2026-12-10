package com.kishku7.lavaboats.mixin.client;

import java.util.Map;

import com.mojang.datafixers.util.Pair;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.client.model.ListModel;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.vehicle.Boat;

/** Lets {@code LavaBoatRenderer} supply its textures while vanilla's render method does the drawing. */
@Mixin(BoatRenderer.class)
public interface BoatRendererAccessor {
    @Mutable
    @Accessor("boatResources")
    void lavaboats$setBoatResources(Map<Boat.Type, Pair<ResourceLocation, ListModel<Boat>>> resources);
}
