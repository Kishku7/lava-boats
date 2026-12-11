# Changelog

All notable changes to lava-boats are documented here. Format based on Keep a Changelog.
Lava Boats is a Fabric/Forge/NeoForge/Quilt mod adding Crimson & Warped boats (plain + chest)
that ride on lava like normal boats ride on water. Modrinth: hZpGaYjV. GitHub: Kishku7/lava-boats.

## [1.9.1] - 2026-12-11

For the Minecraft 26.4 NeoForge build only. Every other build is unchanged.

- Fixed: the boats did not load on NeoForge 26.4.0.19-beta and newer, because NeoForge renamed the register that holds entity renderers. The same jar now runs on every NeoForge 26.4 build.

## [1.9.0] - 2026-12-10

### Added
- **Other mods and data packs can make their own boats lava-capable** with the `lavaboats:lava_capable` entity type
  and item tags. Their models, textures and hitboxes are unchanged. See `MOD-AUTHORS.md`.
- Lava Boats' own items are now in the vanilla `boats` / `chest_boats` item tags (and `non_flammable_wood`, so they
  are not furnace fuel).

### Changed
- **Minecraft 1.21.1 and older: lava boat items and renderers are now vanilla's boat item and boat renderer**, so
  mods that change boats (such as Seaworthy Boats: reinforcement tiers, durability, names, hull trim) apply to lava
  boats too.

## [1.8.0] - 2026-12-08 (26.4 cells)

### Added
- **Minecraft 26.4 (release) support on Fabric and NeoForge.** The jars accept the whole 26.4 line.
  NeoForge is built against 26.4.0.0-beta.

## [1.7.2] - 2026-12-04

### Changed
- **Lava Boats now shares its game hooks with other mods.** The Depth Strider lava speed and drag hooks and the
  boat-floats-on-lava hook use MixinExtras stacking injectors on every loader, so another mod changing the same
  spot no longer has to crash at launch. Forge and NeoForge 1.20.1 jars bundle MixinExtras.

## [1.7.1] - 2026-12-04 (Fabric 1.21.11 cell only)

### Fixed
- **Crash at launch alongside LateGamePlus.** Both mods changed the same lava movement value with an injector only
 one mod can hold. On Fabric the Depth Strider lava speed hook now stacks with other mods, and it never lowers a
 speed another mod has already raised.

## [1.7.0] - 2026-11-24 (Fabric 26.4 cell only)

### Added
- **Minecraft 26.4 (pre-release 1) support on Fabric.** New 26.4 cell, pinned to 26.4-pre-1 (pack_format 104). The jar
  accepts 26.4-pre.1 only, like every pre-release build of a new line; the other lines are not rebuilt.

## [1.6.0] - 2026-11-14

### Changed
- **Vanilla-style textures are now the default** (mod_support #21). The boats and their item icons
  were 4x vanilla resolution (boat 512x256, items 128x128) and looked out of place next to vanilla
  art. They are now the vanilla birch boat and birch boat item, recoloured to Crimson and Warped at
  vanilla size (boat 128x64, chest boat 128x128, items 16x16), value-matched to the matching planks.

### Added
- **Optional "Lava Boats HD" resource pack** (`lava-boats-hd-pack-1.6.0.zip`) with the previous
  high-resolution art and its PBR maps. Drop it in `resourcepacks/` and enable it to get the old look back.

## [1.5.1] - 2026-10-07

### Fixed
- **Boats could not be crafted on MC 1.21 and 1.21.1** (mod_support #43). The recipes shipped in
  `data/lavaboats/recipes/`, but 1.21 renamed that folder to `recipe/` and loads nothing from the
  old name -- no error, the boats were simply in the creative menu and nowhere in a crafting table.
  The resource generator moved the folder at 1.21.2 together with the recipe schema change; the
  folder actually moved one release earlier. Rebuilt cells: Fabric 1.21.1 (covers 1.21-1.21.1),
  Forge 1.21, Forge 1.21.1, NeoForge 1.21, NeoForge 1.21.1. Every other cell keeps the version it
  shipped.

## [1.5.0] - 2026-09-18

### Added
- **NeoForge support on MC 26.3.** The 26 NeoForge matrix stopped at 26.2 under a "no 26.3 loader"
  note that was wrong twice over: NeoForge has shipped 26.3 betas (now `26.3.0.6-beta`), and the
  thing that actually failed was ModDevGradle. On 2.0.141 the NFRT `:createMinecraftArtifacts`
  recompile dies inside Minecraft's own source -- NeoForge's access transformer widens
  `HolderSet.Named.contents()` to public and the widening is not propagated to the anonymous subclass
  `HolderSet.emptyNamed` returns, so javac rejects the recompiled game before any mod source is
  compiled. That reads exactly like a broken loader, which is how it got recorded as one. MDG 2.0.147
  builds the identical cell clean.

### Changed
- **26.3 cell moved from MC 26.3-snapshot-7 to MC 26.3 (stable, 2026-09-15).** The snapshot-exclusive
  single-build pin is replaced by the ordinary closed prerelease-inclusive range `>=26.3- <26.4`
  (Fabric) / `[26.3,26.4)` (NeoForge). Resource `pack_format` `95` -> `97`, read from 26.3's own
  `resources/version.json`: the 26.3 ladder ran 89,90,91,92,93,94,95 across the snapshots and then
  jumped TWO to 97 at pre-1, so it is read and never extrapolated.
- fabric-api `0.156.2+26.3` -> `0.161.0+26.3`, fabric-loader `0.19.3` -> `0.19.5`,
  NeoForge `26.3.0.6-beta`, ModDevGradle `2.0.147`.

### Notes
- **No source change required.** The 26.3 gates that land after snapshot-7 were checked against this
  mod one by one and none are touched: the pre-1 worldgen rewrite and `ChunkStatus` NOISE/SURFACE/
  CARVERS merge, `RegionFileStorage`, `getStructureManager` -> `getStructureTemplateManager`, the
  eight renamed explorer-map item ids, the pre-2 `tickChunks` change, the rc-1 `blockUsingItem` /
  `blockedByItem` re-signature and `LevelExtractor` rewrite. The mod's mixins target boat buoyancy
  and fluid status, which the 26.3 line does not move.
- Only the 26.3 cells were rebuilt; every other cell keeps the version it already shipped.

## [1.4.10] - 2026-08-17

### Fixed
- **Lava boats sank on dedicated servers.** The two mixins that create lava buoyancy --
  `AbstractBoatLavaMixin` (the float boost and resurface bob) and the per-loader fluid hook
  (`BoatWaterFabricMixin` / `BoatFluidForgeMixin` / `BoatFluidNeoForgeMixin`) -- were registered
  under the `"client"` key of their mixin configs, so Mixin skipped them entirely in a SERVER
  environment. On a dedicated server `AbstractBoat.getStatus()` never saw lava as water, the status
  resolved to `IN_AIR`, and `floatBoat()` applied full gravity with no float boost. Because `tick()`
  gates `floatBoat()` on `isLocalInstanceAuthoritative()` -- true on the server whenever nobody is
  riding -- an unridden boat fell to the bottom of the lava, and a ridden one sank as soon as
  authority returned to the server (dismount, relog, chunk reload). Both mixins now register under
  `"mixins"` and run in either environment.
- Single-player was never affected, which is why this went unnoticed: an integrated server runs
  inside the client JVM, where the client-only configs apply normally.
- **Every jar from 1.4.0 through 1.4.9 was affected**, on all three loaders and every MC version
  from 1.20.1 to 26.3. The mixins were common before the 1.4.0 single-source unification; that
  commit filed them under `"client"` and silently undid the earlier multiplayer-sink fix.

### Changed
- Both fluid hooks now declare `require = 3` on their three-method `@Redirect`. Mixin's default of
  `require = 1` accepts a single successful injection out of the three target methods, so a partial
  application could pass silently; all three are now mandatory.
- Full 44-jar matrix rebuilt (Fabric 10 / Forge 15 / NeoForge 19), `-Xlint:all` clean, zero javac
  warnings.
- **D23 -- the loader now reports the real mod version.** Forge and early-NeoForge cells declare
  `version = "${file.jarVersion}"` in mods.toml, which FML fills from the jar manifest's
  `Implementation-Version`; that attribute was never written, so 18 cells reported `0.0NONE` to the
  loader and Forge/NeoForge 1.20.6 reported a stale hardcoded `1.2.0`. Every Forge and NeoForge cell
  now stamps `Implementation-Title` / `Implementation-Version` / `Implementation-Vendor`, with the
  `-forge` / `-neoforge` filename suffix stripped from the value. Caught by the pre-publish metadata
  gate, which lava-boats had never been run through before.

### Testing
- New **float gate** (`Server_Tests/lavaboat-float-gate/` on the harness) -- a server-side BEHAVIOUR
  gate in the shape of the storm and catch-up gates. It builds a stone basin, fills it with three
  layers of lava, summons an UNRIDDEN boat above it, and asserts the boat's Y at 6s and 12s. A boot
  smoketest cannot see this bug: the mod loads clean and logs nothing.
- **Proven in both directions before being trusted.** Pre-fix jars report Y=101.0 (resting on the
  basin floor, three lava layers down) on both the 1.20 `Boat` line and the 1.21.2+ `AbstractBoat`
  line; fixed jars report Y=103.72, stable across both samples.
- CRITICAL tier green on all three loaders: Fabric 1.20.1 / 1.21.1 / 1.21.11 / 26.1.2 / 26.2 /
  26.3-snapshot-7, NeoForge 1.20.1 / 1.21.1 / 1.21.11 / 26.1.2, Forge 1.20.1 / 1.21.1 / 1.21.11.

## [1.4.9] - 2026-08-05

### Changed
- **Fabric 26.3 cell moved to MC 26.3-snapshot-7** (from snapshot-6): fabric-api
  `0.156.1+26.3` -> `0.156.2+26.3`, resource `pack_format` `94` -> `95`, exclusive window
  `[26.3-alpha.6, 26.3-alpha.7)` -> `[26.3-alpha.7, 26.3-alpha.8)`. Every 26.3 snapshot bumps
  pack_format by one, so each jar stays snapshot-exclusive. No other cell changed.

### Notes
- **No source change required.** snapshot-7's breaking surfaces were checked against this mod and
  none are touched: the trailing `Prediction` argument on `LivingEntity.drop(ItemStack, boolean)` /
  `Inventory.placeItemBackInInventory`, the client-side `LocalPlayer.drop(boolean)` return type
  going `boolean` -> `void`, the `InteractionResult.SwingSource` `CLIENT`/`SERVER` ->
  `PREDICTED`/`SERVER_ONLY` rename together with the deletion of `ServerboundSwingPacket`, and the
  32 new concrete slab/stair blocks plus the filled-map colour component removals.
## [1.4.8] - 2026-07-28

### Changed
- **Fabric 26.3 cell moved to MC 26.3-snapshot-6** (from snapshot-5): fabric-api
  `0.155.3+26.3` -> `0.156.1+26.3`, `pack_format` `93` -> `94`, exclusive snapshot window
  `[26.3-alpha.5, 26.3-alpha.6)` -> `[26.3-alpha.6, 26.3-alpha.7)`.

### Notes
- **No source change required.** None of snapshot-6's breaking surfaces (worldgen noise
  overhaul, Entity invulnerability split, `startSleeping` return type, terrain multidraw
  path, options-screen reshuffle, block-entity loot helper move) appear anywhere in the
  Lava Boats tree.

## [1.4.7] - 2026-07-27
### Changed
- NeoForge 26 cells rebuilt against the now-PUBLISHED NeoForge builds: 26.1 -> 26.1.2.87, 26.2 -> 26.2.0.35-beta (previously pinned 26.1.2.30-beta / 26.2.0.1-beta). mavenLocal() dropped from the NeoForge/26 cell - a leftover of the era when 26.2 had to be built from source, and a risk of resolving a stale local artifact over the published one.
- No source or behaviour change. Targeted release: only the two NeoForge 26 jars rebuilt; every other cell stays at its current version. Server-boot smoketested on NeoForge 26.1.2 and 26.2 with the new loaders; -Xlint:all clean.

## [1.4.6] - 2026-07-21
### Changed
- MC 26.3 Fabric cell bumped 26.3-snapshot-4 -> 26.3-snapshot-5 (fabric-api 0.155.3+26.3, loader 0.19.3, dep 26.3-alpha.5, pack_format 93). Loads and renders in-world on the snapshot's reworked GPU/shader ("renderpearl") pipeline with no source changes; verified on the headless client harness. Targeted release: only the 26.3 Fabric jar rebuilt + republished at 1.4.6.

## [1.4.5] - 2026-07-16
### Fixed
- D4 dead-zone (1.21.9/1.21.10/1.21.11) textures: the previous plain-int pack_format (Option C, 1.4.3) left Crimson/Warped boats UNTEXTURED on Forge/NeoForge dead-zone clients. Doctrine-correct fix that makes both the client resource codec and server data codec work: Fabric + NeoForge ship NO pack.mcmeta (each loader synthesises the correct per-type metadata); Forge ships the exact range on the DATA major (1.21.9/1.21.10 = 88, 1.21.11 = 94). Boats now render textured on all three loaders in the dead zone (client-render eyeballed on Forge 1.21.10/1.21.11, NeoForge 1.21.10/1.21.11, Fabric 1.21.9/1.21.11).
### Changed
- MC 26.3 Fabric cell bumped 26.3-snapshot-3 -> 26.3-snapshot-4 (fabric-api 0.155.1+26.3, loader 0.19.3, dep 26.3-alpha.4, pack_format 92).
- Targeted release: only the 8 changed cells rebuilt + republished (Fabric 1.21.9/1.21.11/26.3, NeoForge 1.21.9/1.21.10/1.21.11, Forge 1.21.10/1.21.11); the other 36 jars remain at 1.4.4. All 8 build -Xlint:all with zero warnings.

## [1.4.4] - 2026-07-09
### Fixed
- Unified the MC 26 cells onto the single-source cog pipeline (D15): the 26 Fabric/NeoForge cells no longer keep hand-maintained "plain twins" of the entrypoints, ModEntities, ModItems and mixins. This fixes silent drift where the shipped 26 jars ran older entity/item code than the pre-26 jars -- the pre-26 dropItemFor/init refactor never reached the 26 twins, and check-sync.ps1 only compared 2 of ~11 twinned files so it went unnoticed.
### Changed
- Fabric creative-tab registration consolidated into one version-branched place (ModItems): itemgroup.v1 pre-26, creativetab.v1 CreativeModeTabEvents on 26 (the Fabric API renamed it). Client model-layer registrar EntityModelLayerRegistry -> ModelLayerRegistry, and recipe-unlock getPlayer() -> player on 26, both now cog-version-branched.
- Retired check-sync.ps1 (the 26 twins it guarded no longer exist; 26 is fully cog-generated like every other cell).

## [1.4.3] - 2026-07-08
### Added
- Forge cells 1.21.10 (forge 60.1.9) and 1.21.11 (forge 61.1.0); Forge ceiling raised from a false-claimed 1.21.8 to a real, end-to-end 1.21.11 (Forge now 15 cells; 1.21.9 stays gated).
- `_codegen/compat_forge.py` gained the `renamed(>=1.21.11)` axis (id_type/boat_pkg/boat_model_pkg, mirrored from NeoForge) and an `eb8` (forge 60+) branch.
- Published full 44-jar matrix to Modrinth (ADD-only): Fabric 10, NeoForge 19, Forge 15; new Forge 1.21.10 (XFwWoqXz) and 1.21.11 (fTvPE4DX); 26.3-snapshot-3 = beta.
### Changed
- Whole matrix version bumped 1.4.1/1.4.2 -> 1.4.3. All 44 jars build with -Xlint:all, zero warnings.
- D12: all 39 manifests + branch README issue links repointed from lava-boats/issues to mod_support/issues.
- Repo made PUBLIC; Issues/Projects/Wiki/Discussions turned OFF; Modrinth source_url set to the repo.
- D4 pack-format codec-split (1.21.9-1.21.11): kept plain int (Option C). Accepted cost: untextured boats on Forge/NeoForge clients for those 3 versions; servers + Fabric unaffected.
### Fixed
- Stripped 3 non-ASCII em-dashes from AbstractBoatLavaMixin and LavaDepthStriderMixin.
- New Forge 1.21.10 + 1.21.11 boot-passed CRITICAL server smoketest (lavaboats loaded, 3 mixin configs applied, clean stop).

## [1.4.2] - 2026-07-07
### Changed
- Fabric 26.3 cell bumped to MC 26.3-snapshot-3 (snapshot-3 exclusive). Retargeted mc=26.3-snapshot-3, fabric-api 0.154.3+26.3, pack_format 91, dep pinned 26.3-alpha.3. No source change.
### Added
- Modrinth 1.4.2+26.3-snapshot-3 (id OpPwxx9s, loader fabric, fabric-api required), ADD-only, beta.
### Fixed
- Smoketest on Raider (Fabric 26.3-snapshot-3 headless): client boots/renders, all mixins apply (AbstractBoat client mixin injection points held across snap-2 -> snap-3). Cell pass.

## [1.4.1] - 2026-07-03
### Changed
- Published all 42 jars to Modrinth (hZpGaYjV; release, 26.3-snapshot-2 = beta). Functionally-identical rebuild of the 59/59-boot-gated 1.4.0.
- Code-review round (commit 701cef2): build walkers consolidated to one scripts/build-<loader>.ps1 each (-26 scripts folded in); unified emit_boat_fluid_mixin + shared LAYERS/RENDER fragments in compat_core; Platform.java removed (id construction inlined via loader-aware make_id); added scripts/check-sync.ps1 drift tripwire; dead code pruned; NF/26 moved to 3-file mixins naming; MDG 2.0.141.
### Fixed
- Full 42-jar rebuild at zero warnings; check-sync caught and aligned 2 real cog-source drifts.

## [1.4.0] - 2026-07-02
### Changed
- Single-source campaign: collapsed 26 / 1.21.x / 1.20.x into ONE cross-version branch `minecraft-1.20-26.3` (M1/ChunkSmith pattern). 42 jars from one shared_minecraft + _codegen brain (Fabric 10, NeoForge 19, Forge 13), all -Xlint:all zero warnings.
- Convergence: 1.20 LavaBoat/LavaChestBoat subclasses -> BoatDropMixin; 26-Fabric WrapOperation buoyancy retired for shared AbstractBoatLavaMixin + BoatWaterFabricMixin. Architectury and Stonecutter fully removed.
- Added Fabric 26.3-snapshot-2 cell (NeoForge 26.3 = loader gap).
### Fixed
- Exhaustive boot gate green: Fabric 25/25, NeoForge 21/21, Forge 13/13 (Forge/1.20.5 = loader gap, floor-gated).
- 26-line pack_format corrected from plain-int to range form (84/88/90); 26.1 NeoForge loader floor lowered [26.1.2.0-beta,) -> [26.1.0-alpha,) so 26.1/26.1.1 servers load; classic 1.20.x tomls made honest per-version; fapi EntityRendererRegistry deprecation removed; NeoForge FluidType deprecations suppressed narrowly; Forge 51 orphan line + ctx injection map + RL factory backport at 49.2.
### Note
- Not published at 1.4.0; superseded by the 1.4.1 Modrinth publish. Old 1.20.x/1.21.x/26 branches deleted from origin (pre-unify/* rollback tags kept).

## [1.2.4 / 1.3.0] - 2026-06-22
### Changed
- Pre-unification version lines: 26.x line at 1.2.4, the 1.20.x/1.21.x lines at 1.3.0. Superseded by the 1.4.0 single-source unify; used as the diff baseline that surfaced the 1.4.0 defect fixes.
- 1.21.x branch consolidated to Cog-only (Stonecutter removed), Option A shared common module: three separate loader trees plus a sibling common/ cog-materialized per MC version (GitHub fe2788c).
### Fixed
- Legacy 1.21/1.21.1 crafting recipes corrected (recipe/ vs recipes/, flat vs object ingredient) via shared per-version resource generator.
- Validated all 25 jars build (Fabric 5, Forge 8, NeoForge 12); boot-smoketested every drift boundary. Modrinth publishing for the 1.21.x line was HELD at this stage.

## [1.2.3+26.2] - 2026-06-17
### Changed
- 26.2 STABLE release (Fabric + NeoForge), recompiled vs stable MC 26.2 / fabric-api 0.152.1+26.2 / NeoForge 26.2.0.1-beta. Modrinth + GitHub v1.2.3+26.2.
### Fixed
- NeoForge 26.2 confirmed working in-game live (2026-06-17), not just build-green.

## [1.2.2] - 2026-06-17
### Changed
- README hierarchy rebuild to the README-update spec: added platform-level (L2) READMEs on every branch, corrected stale per-version MC ranges, dropped the hardcoded mod_version in favor of a glob, fully-qualified all cross-folder links.
- Quilt Option A applied: 26.x = Fabric + NeoForge only (QFAPI retired at 26.1); Quilt kept on 1.20.x/1.21.x. Dropped `quilt` from the 5 26.x Fabric Modrinth versions (loaders=[fabric]).

## [1.2.0] - 2026-06-16
### Added
- De-Architectury full-coverage rollout: 22 jars (18 new standalone + 4 26.x rebuilt at 1.2.0). Fully standalone per-loader builds (no Common) - the model going forward.
- Coverage: Fabric/Quilt 1.20.1 -> 26.2; Forge 1.20.1 -> 1.21.8; NeoForge 1.20.1 -> 1.21.11 (incl the 1.20.2-1.20.4 gap) + 26.x.
- Modrinth: 22 versions (env=client_and_server; 8 fabric+quilt, 5 forge, 9 neoforge incl 26.2 beta). GitHub release v1.2.0 (20 stable assets; 26.2 excluded per pre-release rule). Branches restructured to standalone (no Common).
### Fixed
- Every jar smoke-tested on a real server (boot + boats summon + mixins apply). Caveat: boat-on-lava client rendering not manually verified in-game.

## [1.1.4+26.2-rc-2] - 2026-06-14
### Added
- 26.2-rc-2 pre-release: Fabric 1.1.4 (Modrinth yYGGlQ9c, fabric+quilt) + NeoForge 1.1.4 (zz42p26H). Modrinth beta only (no GitHub release per pre-release rule). MC 26.2-rc-2, loader 0.19.3, fapi 0.152.0+26.2.

## [1.1.2+26.2] - 2026-06-10
### Added
- Fabric-only ALPHA for the 26.2 pre-release line (game_versions 26.2-pre-1..pre-6). GitHub release v1.1.2+26.2; Modrinth version kNOinxjc (type alpha, loader fabric). NeoForge 26.2 pending upstream NeoForge release.

## [1.1.2] - 2026-06-10
### Fixed
- Server-side buoyancy: moved AbstractBoatLavaMixin from client-only to common. Root cause of multiplayer sinking - buoyancy was client-only, so on a passenger-handshake hiccup the server (no buoyancy) controlled the boat and it sank.
- Bob-up resurfacing: floatBoat TAIL @Inject drives a firm 0.10/tick rise while the eye is submerged in lava (vanilla UNDER_WATER buoyancy 0.01 was too weak to recover from a ghast knock).
- Depth Strider in lava (1.21.11 + 26.1.2 only): LavaDepthStriderMixin honours WATER_MOVEMENT_EFFICIENCY in travelInLava. 1.20.1 ships boat fixes only (lacks travelInLava + the attribute).
### Changed
- Published all families (parity GitHub <-> Modrinth). GitHub v1.1.2+1.20.4 (merged), +1.21.11, +26.1.2 (main, commit 458a3d9). Modrinth 1.1.2+1.20.4 (33eJfx2V), +1.21.11 (CdSEpFKZ), +26.1.2 (L5r6Zu8A).
- 1.20.4 shipped as a Forgix universal merged jar; 1.21.11 + 26.x stay per-loader (Forgix mixed-mapping relocation bug).
- GitHub branch model locked: every distinct release = its own branch named by MC version (main, 26.1.2, 1.21.11, 1.20.4); old arch/<ver> naming retired. main slimmed to a landing page; history scrubbed via filter-repo (2026-06-10).
### Removed
- Old v1.1.1 GitHub releases and tags deleted (superseded). Better Boat Movement (bbm) and moveboats decompiled and cleared as buoyancy conflicts - no compat mixin and no bbm PR needed.

## [1.1.1] - 2026-06-09
### Added
- First multi-loader release: Fabric + Quilt + Forge + NeoForge across MC 1.20.x, 1.21.11, and 26.1.2. Architectury restructure (common/fabric/forge); Quilt runs the Fabric jar, NeoForge 1.20.1 runs the Forge jar; Forgix-merged universal jar for the 1.20.x family.
- GitHub releases v1.1.1+1.20.4 (merged universal), +1.21.11 (fabric + neoforge), +26.1.2 (fabric + neoforge). README rewritten with full support matrix.
- Modrinth: 1.1.1+1.20.4 (V8OI5eYs, fabric/quilt/forge/neoforge, gv 1.20.1-1.20.4), +1.21.11 (PxdTYoNW, fabric/neoforge), +26.1.2 (ZdGBE95V, fabric/neoforge). All PATCHed to env client_and_server.
### Note
- Later superseded and deleted at 1.1.2 (GitHub releases/tags only; Modrinth 1.1.1 versions left intact per never-delete rule).

## [1.0.0] - 2026-06-08
### Added
- Initial release. Crimson & Warped boats plus chest variants (crimson_boat, warped_boat, crimson_chest_boat, warped_chest_boat) that float and steer on lava at water speed. Fabric, MC 26.1.2, depends Fabric API.
- Four features: lava buoyancy + full water-speed (client-authoritative), fireproof boats (.fireImmune() entity types), rider fire-immunity for any seated passenger, and floating fireResistant boat-item drops that rise to the lava surface.
- Recipes (boat = 5 matching planks; chest boat = chest + boat), birch-based recoloured art (crimson/warped palettes, vanilla chests), mod icon.
- Published to GitHub (Kishku7/lava-boats, public) and submitted to Modrinth (hZpGaYjV, slug lava-boats, License ARR).
### Development
- Iterated through beta.3 (rider switched to fireImmune while seated; float boost stabilised to +0.20, no bounce) and beta.4 (dropped boat items rise to surface) before the 1.0.0 release. Initial +0.42 float bounced; +0.20 keeps buoyancy engaged.


