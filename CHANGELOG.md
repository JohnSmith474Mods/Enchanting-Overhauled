### Added

* **Aberrant Enchantment Warning Toggle**:

    * Added a new `integration.school_validation.enable_aberrant_enchantment_warning` global configuration property (default `true`) allowing server administrators and singleplayer users to silence console and operator chat warnings for unassigned (Aberrant) enchantments during startup, datapack reload, and operator login.

    * Multi-school conflict warnings remain active independently, and empty alert headers are suppressed when only Aberrant warnings are silenced.

* **Client-Side Arcane Naming Configuration**:

    * Added three client-side toggles under the `client` sub-config's `tooltips_and_naming.arcane_naming` group (all default `true`) to customize how `Enchanted Book`, `Enchanted Page`, `Enchanted Tome`, and flying book entities are named:

        * `enable_theme_name_prefix`: Toggles Enchantment Theme name prefixes (e.g., `"Arcane"`, `"Alpine"`).

        * `enable_school_name_suffix`: Toggles Magic School name suffixes (e.g., `"of Obliteration"`).

        * `enable_aberrant_name_prefix`: Toggles the `"Aberrant"` prefix for unassigned (Aberrant) items and entities.

    * Added the `item.enchanting_overhauled.named.themed_only` localization pattern (`"<Theme> <Base Name>"`) for when school suffixes or Aberrant prefixes are disabled while theme prefixes remain enabled.

* **Enchantment Core 2.0.0 Designer & Description Editor Integration**:

    * Registered Enchanting Overhauled's custom enchantment components, entity effects, spell-field effects, and value-importer targets (`enchantments` sub-config) with Enchantment Core's `DesignerRegistry` and `JavaDatagenRegistry`.

    * Implemented `OverhauledTooltipFormatter` preview rendering, `Identifier`-based description key resolution, and custom tooltip style modifiers (`theme`, `curse`, `level`) so they appear in the Description Editor's token sidebar and live preview.

* **Mirrored Protection Scaling Configuration**:

    * Added mirrored `protection_numerator` (default `30.0`) and `protection_denominator` (default `40.0`) properties in the `enchantments` sub-config synced with Enchantment Core's protection scaling settings.

### Changed

* **Migrated to Config Overhauled 2.0.0 and Enchantment Core 2.0.0**:

    * Updated required dependency versions to Config Overhauled `[2.0.0, 3.0.0)` and Enchantment Core `[2.0.0, 3.0.0)`.

    * Removed the manual Fabric Mod Menu entrypoint in favor of Config Overhauled 2.0.0's automatic mod-screen integration.

* **Migrated to Stable NeoForge 26.3 (`26.3.0.76+`)**:

    * Updated the minimum required NeoForge version from `26.3.0.1-beta` to stable `26.3.0.76+` and migrated custom datapack registry registration from removed `DataPackRegistryEvent.NewRegistry` to `NewDatapackRegistryEvent`.

* **Redesigned Configuration Layout**:

    * Split the configuration into four dedicated containers (`main`, `enchantments`, `client`, and `resources`) with mod introduction screens, category/sub-config manifests, item/block icons, nested sub-groups, search tags, dynamic dependent bounds, and `0.01` slider precision on `[0, 1]` probability settings.

    * Moved the `Anvil` configuration group under `Stations` alongside `Enchanting Table`, `Enchant Menu`, and `Lectern`.

    * Updated all configurable adapted enchantment datapack definitions to target the `"enchantments"` sub-config (`"config_id": "enchantments"`) and migrated config localization keys to Config Overhauled 2.0.0's hierarchical format.

    * **Note:** Because config files and group paths were reorganized, existing `3.0.x` TOML customizations will not automatically migrate and should be reapplied in the new config screens/files.

* **Rescaled Protection Enchantments**:

    * Adjusted `Protection`, `Blast Protection`, `Fire Protection`, `Projectile Protection`, and `Feather Falling` scaling values to match the new `30/40` protection ratio defaults.

### Fixed

* **Fabric Spell-Field Data Transformer Parity**:

    * Registered spell-field `DataTransformerRegistry` properties in common initialization rather than only on Forge and NeoForge, fixing missing data-transformer registrations on Fabric.

* **Fabric Mod Description Formatting**:

    * Fixed literal `\n` sequences appearing in the multiline mod description displayed in Fabric's Mod Menu.
