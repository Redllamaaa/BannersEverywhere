# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this is

Fabric mod (Minecraft 26.3, Mojang names (no mappings dependency), Java 25, Fabric Loom 1.19 `net.fabricmc.fabric-loom`) that lets banners be placed in new ways. Versions are pinned in `gradle.properties` (also `mod_version`, which is expanded into `fabric.mod.json`). Branches are named after the MC version (`1.21` is the old 1.21.1/Yarn line).

## Commands

```bash
./gradlew runDatagen   # generate data (block models); CI runs this before build
./gradlew build        # compile + remap jars into build/libs/
./gradlew runClient    # launch a dev client
```

There are no tests. CI (`.github/workflows/build.yml`) runs `runDatagen` then `build` on Linux and Windows.

## Architecture

Source is split by Loom `splitEnvironmentSourceSets()`: `src/main` (common) and `src/client` (client-only; it may reference main, not the reverse).

Three custom banner placements, each a package with a `*Block` + `*BlockEntity` pair (all extend vanilla banner classes):
- `side/` – banner placed on the top/bottom edge of a wall face (hit Y < 0.25 or > 0.75)
- `sideways/` – banner turned sideways on a wall (sneak-placing in the middle of a wall face)
- `hanging/` – banner hung from a ceiling (placing against a block's DOWN face)

`BannersEverywhereMod` registers all of them in a loop: 16 dye colors × 3 types in `EnumMap`s (`get*BannerBlock(DyeColor)`), plus one `BlockEntityType` per type. Block settings are copied from the vanilla wall/standing banner (`Blocks.WALL_BANNER.pick(color)`).

Placement is decided in `mixin/BannerItemMixin` (on `StandingAndWallBlockItem.getPlacementState`), which picks the custom block from the click side/hit position/sneak state and otherwise falls through to vanilla. `util/OrientationHelper` holds the shared orientation block-state property.

Rendering is in `client/ModBannerRenderer`, a standalone `BlockEntityRenderer` (registered in `BannersEverywhereClientMod`) using the 26.x extract/submit render-state API. Submitted models are drawn later, so shared model parts must not be mutated per frame; instead it owns pole/bar/flag models in the old banner coordinates and positions them with the pose stack. Patterns reuse `BannerRenderer.submitPatterns`.

`BannersEverywhereDataGenerator` / `datagen/ModelGenerator` (client source set, since `FabricModelProvider` is client-only; `fabricApi.configureDataGeneration { client = true }`) generate particle-only block models into `src/main/generated` (gitignored); datagen runs first in CI. The only mixin is `BannerItemMixin`, listed in `src/main/resources/bannerseverywhere.mixins.json`; new mixins must be listed there (`defaultRequire: 1`, so a failed injection is fatal).
