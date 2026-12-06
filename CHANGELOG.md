### Fixed

* **Anvil Repair Cost & "Too Expensive!" Enforcement When XP Cost Is Disabled**:

    * Fixed an issue where anvils continued tracking and incrementing `minecraft:repair_cost` and rejecting operations as "Too Expensive!" even when `stations.anvil.xp_cost` ("Enable Anvil XP Cost") was set to `false`.

    * When anvil XP cost is disabled, the anvil now completely disregards XP cost thresholds, forces the menu cost `DataSlot` to `0`, prevents `calculateIncreasedRepairCost` accumulation, and resets `minecraft:repair_cost` on output items to `0` across Fabric, Forge, and NeoForge.

* **NeoForge 26.3.0.104+ Bootstrap Mixin Crash**:

    * Fixed a startup crash in `NeoForgeAnvilMenuMixin` (`enchanting_overhauled$onInstabuild`) on NeoForge `26.3.0.104` and newer, where NeoForge's `AnvilMenu` patch cleanup (`neoforged/NeoForge#3612`) switched the creative check in `createResultInternal` from `Abilities#instabuild` back to `Player#hasInfiniteMaterials()`.

    * Scoped the injector with a `@Slice` to the per-enchantment loop and matched both `Player#hasInfiniteMaterials()` and `Abilities#instabuild` so it remains compatible across both `26.3.0.76–26.3.0.103` and `26.3.0.104+`.
