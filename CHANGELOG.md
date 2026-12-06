### Fixed

* **Anvil Repair Cost & "Too Expensive!" Enforcement When XP Cost Is Disabled**:

    * Fixed an issue where anvils continued tracking and incrementing `minecraft:repair_cost` and rejecting operations as "Too Expensive!" even when `stations.anvil.xp_cost` ("Enable Anvil XP Cost") was set to `false`.

    * When anvil XP cost is disabled, the anvil now completely disregards XP cost thresholds, forces the menu cost `DataSlot` to `0`, prevents `calculateIncreasedRepairCost` accumulation, and resets `minecraft:repair_cost` on output items to `0` across Fabric, Forge, and NeoForge.