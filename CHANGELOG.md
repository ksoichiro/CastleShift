# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Added
- Minecraft 26.4.1 support (Fabric, NeoForge, Forge)
- Minecraft 26.3 Forge support
- Castle generation config: a `castleshift.toml` config file and an in-game settings screen to turn castle generation on or off and choose its frequency (Sparse / Default / Frequent presets, with optional spacing and separation overrides). The screen opens from the mod list (ModMenu on Fabric; the loader's own config button on NeoForge and Forge) or from an unbound keybind. While generation is off, `/locate structure` and explorer maps can no longer find castles, including ones generated before it was turned off. Available on every supported version and loader.

### Fixed
- Pack format in `pack.mcmeta` now matches each Minecraft 1.21.x and 26.x version

## [0.3.0] - 2026-09-17

### Added
- Minecraft 26.1.2 and 26.2 support (Fabric, NeoForge, Forge)
- Minecraft 26.3 support (Fabric, NeoForge; Forge pending upstream release)

### Changed
- Migrated Forge builds from ForgeGradle 6 to ForgeGradle 7 and upgraded the build toolchain to Gradle 9 (Minecraft 26.x requires JDK 25)

### Fixed
- Castle barrel loot table number providers now require an explicit type

## [0.2.0] - 2026-03-13

### Added
- Forge support
- Minecraft 1.21.2, 1.21.3, 1.21.4, 1.21.5, 1.21.6, 1.21.7, 1.21.8, 1.21.9, 1.21.10, 1.21.11 support

### Fixed
- Castles no longer generate too close to villages

## [0.1.0] - 2026-02-22

### Added

#### Structures
- Castle structure with multi-floor layout (floor1-floor4)
- Corner, wall, and center room structures with multiple variants
- North wall tower structures
- Barrel loot table for castle structures

#### Processors
- Roof material random replacement with dark prismarine, red nether brick, and crimson variants
- Wall material random replacement
- Stair material random replacement
- Wall weathering for stone brick and polished blackstone brick walls
- Material combination system to coordinate roof and wall material selection

#### Minecraft Version Support
- Minecraft 1.21.1
- Minecraft 1.20.1

#### Multi-Loader Support
- Fabric support for Minecraft 1.20.1, 1.21.1
- NeoForge support for Minecraft 1.21.1

[Unreleased]: https://github.com/ksoichiro/CastleShift/compare/v0.3.0...HEAD
[0.3.0]: https://github.com/ksoichiro/CastleShift/compare/v0.2.0...v0.3.0
[0.2.0]: https://github.com/ksoichiro/CastleShift/compare/v0.1.0...v0.2.0
[0.1.0]: https://github.com/ksoichiro/CastleShift/releases/tag/v0.1.0
