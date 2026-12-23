# Tom's Simple Storage 1.7.10 Port

[简体中文](README_zh.md)

Tom's Simple Storage 1.7.10 Port is a lightweight backport of [Tom's Simple Storage](https://github.com/tom5454/Toms-Storage) for Minecraft 1.7.10 and the GT New Horizons ecosystem.

The mod is intended for early-game inventory management and simple automation. It provides convenient access to ordinary containers without replacing the larger storage and logistics systems available later in a GTNH playthrough. This is a focused port rather than a complete backport of every upstream feature.

## Download

- [Latest GitHub release](https://github.com/liansishen/TomsStorageNH/releases/latest)
- [All releases](https://github.com/liansishen/TomsStorageNH/releases)

## Required Dependencies

- NotEnoughItems, using the GTNH line or a compatible version
- GTNHLib
- UniMixins

The NEI integration uses GTNH NEI APIs and client-side mixins. A compatible NEI build must provide `AutoCraftingManager` and `DefaultOverlayHandler`.

NotEnoughCharacters is optional and improves Chinese and pinyin searching.

Gregory Tweaks For Crafting (`craftingtweaks`) is optional and adds rotate, balance and clear buttons to the left of the crafting grid.

## Features

### Storage Network

- Inventory Connectors combine touching storage containers into one storage network, with machine inventories excluded.
- Inventory Trim extends the connected path between inventories.
- Chests, barrels, drawers and other supported containers retain their storage and access rules. See the [container compatibility list](docs/storage-compatibility.md).
- Storage Terminals provide centralized insertion, extraction, sorting and searching.
- Crafting Terminals add a crafting grid with NEI recipe transfer and auto-crafting integration.
- Wireless Terminals can be bound to a terminal and used in the same dimension. Their four levels provide 16/32/64/128-block access, with white/green/blue/gold names displaying the level, such as `Wireless Terminal(Lv1)`. Tooltips show the range and binding information. Upgrade the same terminal in a crafting table: redstone in the four corners, iron/steel/aluminium ingots on the four sides, and the previous-level terminal in the center. Upgrades preserve its binding and other item data; NEI shows the recipes.

### Search

- Searches item names and tooltips; prefix a query with `@` to search by mod.
- Optional NotEnoughCharacters support for Chinese and pinyin matching.
- One search button cycles through four presets:
  1. Standard search
  2. Auto search
  3. Auto search with retained text
  4. Auto search with retained text and NEI synchronization
- Search state is stored locally, so multiple players using the same terminal do not overwrite each other.

### Basic Automation

- Inventory Cables connect only to other cables, an Inventory Connector, or the network side of a Basic Inventory Hopper.
- Cables do not directly connect ordinary inventories, machines, terminals or Inventory Trim.
- Multiple hoppers may share one cable network. A cable network containing multiple Inventory Connectors is disabled as a conflict.
- The Basic Inventory Hopper transfers one item every 10 ticks and respects sided inventories and redstone disabling.
- Its wide end is the input and its narrow nozzle is the output:
  - Connect the cable to the wide end to export from the storage network into the nozzle-side inventory.
  - Connect the cable to the narrow end to import from the wide-side inventory into the storage network.
- Exporting from the storage network requires an item filter. Import filters are optional.
- Right-click the hopper with an item to set its filter, or sneak-right-click it with an empty hand to clear the filter.

### Inventory Connector Range Preview

- Sneak-right-click an Inventory Connector with an empty hand to toggle a colored spherical range preview.
- The sphere represents the local inventory/Trim scan radius. Inventories still require a continuous connected path.
- Cable networks use their own node limit and are not restricted by this sphere.

## Quick Start

1. Place an Inventory Connector against the inventories you want to combine. Use Inventory Trim to extend the local connected path.
2. Place a Storage Terminal or Crafting Terminal against the Inventory Connector to access the complete network.
3. For automation, run Inventory Cable from the connector to one or more Basic Inventory Hoppers.
4. Orient each hopper so its narrow nozzle points toward the intended output. Attach the cable to the opposite end for network export, or to the nozzle for network import.
5. Set an item filter before exporting from the storage network.

## Building

Run the repository Gradle wrapper:

```shell
./gradlew build
```

The reobfuscated release jar is generated under `build/libs`. The build also packages the Modernity adapter under `build/resourcepacks`.

## Modernity Resource Pack

Releases include `Modernity-TomsStorage-<version>.zip`, a ready-to-install adapter for the storage-terminal and crafting-terminal GUIs. Place the ZIP in Minecraft's `resourcepacks` directory and enable it above Modernity. See the [adapter guide](resourcepacks/Modernity-Tom'sStorage/README.md) for installation details.

Build the adapter separately with `./gradlew packageResourcePacks`. Set `-PresourcePackVersion=<version>` to override the archive version.

## Releases

Changes go through a pull request to `master` and successful CI verification before merging. Version tags are pushed on merged commits after master-branch CI passes. Each release includes the main, development and sources JARs together with the Modernity resource-pack ZIP. See [the release workflow](docs/releasing.md) for the full procedure.

## Credits and License

This project is based on the concepts and assets of [Tom's Simple Storage](https://github.com/tom5454/Toms-Storage).

This project is licensed under the [MITNC-1.0 License](LICENSE) (`LicenseRef-MITNC-1.0`).
