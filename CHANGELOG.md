### Added

* **Aberrant Enchantment Warning Toggle**:

    * Added a new `global.school_validation.enable_aberrant_enchantment_warning` configuration property (default `true`) allowing server administrators and singleplayer users to silence console and operator chat warnings for unassigned (Aberrant) enchantments during startup, datapack reload, and operator login.

    * Multi-school conflict warnings remain active independently, and empty alert headers are suppressed when only Aberrant warnings are silenced.

* **Client-Side Arcane Naming Configuration**:

    * Added three client-side toggles under `client.arcane_naming` (all default `true`) to customize how `Enchanted Book`, `Enchanted Page`, `Enchanted Tome`, and flying book entities are named:

        * `enable_theme_name_prefix`: Toggles Enchantment Theme name prefixes (e.g., `"Arcane"`, `"Alpine"`).

        * `enable_school_name_suffix`: Toggles Magic School name suffixes (e.g., `"of Obliteration"`).

        * `enable_aberrant_name_prefix`: Toggles the `"Aberrant"` prefix for unassigned (Aberrant) items and entities.

    * Added the `item.enchanting_overhauled.named.themed_only` localization pattern (`"<Theme> <Base Name>"`) for when school suffixes or Aberrant prefixes are disabled while theme prefixes remain enabled.

### Changed

* Updated minimum required dependency versions to Config Overhauled `1.0.2` and Enchantment Core `1.1.1`.