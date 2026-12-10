# Making your boat lava-capable

Lava Boats 1.9.0 and newer will treat **your** boat as a lava boat if you ask it to. You bring the
boat: its model, textures, animations, hitbox and item. Lava Boats brings the lava.

There is no Java API to call and nothing to compile against. You add two tag files.

## What your boat gets

| Behaviour | Controlled by |
|---|---|
| Floats and steers on lava like a boat on water | entity type tag |
| Never burns or breaks from lava or fire | entity type tag |
| Riders cannot be set on fire or hurt by lava while seated | entity type tag |
| The dropped item survives lava and floats to the surface | item tag |

## Requirements

1. Your boat entity **extends the vanilla boat class**:
   - Minecraft 1.21.2 and newer: `AbstractBoat` (boats, chest boats and rafts).
   - Minecraft 1.21.1 and older: `Boat` or `ChestBoat`.
   (Class names are Mojang mappings. In Yarn they are `AbstractBoatEntity` / `BoatEntity`.)
2. Keep vanilla's boat physics. If you override `tick()` or `getWaterLevelAbove()`, call `super`.
   Replacing the floating logic removes the lava behaviour.
3. Players need Lava Boats installed on **both the server and the client**.

## Step 1: tag your boat entity

Create this file in your mod's resources. The folder name depends on the Minecraft version:

| Minecraft | Path |
|---|---|
| 1.21 and newer | `data/lavaboats/tags/entity_type/lava_capable.json` |
| 1.20.6 and older | `data/lavaboats/tags/entity_types/lava_capable.json` |

```json
{
  "replace": false,
  "values": [
    "yourmod:your_boat",
    "yourmod:your_chest_boat"
  ]
}
```

Keep the folder name `lavaboats`: you are adding to Lava Boats' tag, not making your own. Keep
`"replace": false` so you do not remove anyone else's boats.

## Step 2: tag your boat item

| Minecraft | Path |
|---|---|
| 1.21 and newer | `data/lavaboats/tags/item/lava_capable.json` |
| 1.20.6 and older | `data/lavaboats/tags/items/lava_capable.json` |

```json
{
  "replace": false,
  "values": [
    "yourmod:your_boat",
    "yourmod:your_chest_boat"
  ]
}
```

## Step 3: make sure players can place it on lava

If your item extends vanilla `BoatItem`, you are done: vanilla's placement already targets fluids.
If you wrote your own placement code, ray-trace with `ClipContext.Fluid.ANY` so it can hit lava.

## Do I need a dependency?

No. If Lava Boats is not installed, the tag files do nothing. Your mod works as before. If you want
launchers to suggest it, add it as an optional / recommended dependency (mod id `lavaboats`).

## Pack makers

The same two files work in a **data pack**, with no code, for any mod's boats or for vanilla boats.

## Check that it works

On a test world with cheats on, make a small pool of lava, then:

1. `/summon yourmod:your_boat <x> <y> <z>` just above the lava. It should settle on the surface and stay.
2. Ride it, then run `/damage @s 2 minecraft:lava`. The game should answer that the target is
   invulnerable to that damage type.
3. Drop your boat item into the lava. It should rise to the surface instead of burning.

If step 1 fails, check the tag path for your Minecraft version and that the entity id is spelled
exactly as in `/summon`. If both are right and it still sinks, please report it.

## Questions and bugs

<https://github.com/Kishku7/mod_support/issues>
