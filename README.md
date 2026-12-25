# CodeTest

A Minecraft mod designed for prototyping and testing various types of content.
Currently, it primarily includes a collection of QoL enhancements and creative
features. As some of these features mature, they may eventually be spun off
into standalone mods.

> [!IMPORTANT]
>
> **For the Forge version**, the default Mixin (SpongePowered version `0.8.5`)
> does not support Mixins targeting interface methods (such as
> `SharedSuggestionProvider_Mixin`). You must use a version of Mixin that supports
> this functionality; otherwise, the game will fail to launch due to Mixin
> injection errors.
>
> The easiest way to use a newer version of Mixin is to install the
> [Sinytra Connector](https://github.com/Sinytra/Connector) mod. It replaces the
> default SpongePowered Mixin with an updated fork from FabricMC, providing access
> to features specific to Fabric Mixin. However, some mods may not be compatible
> with Sinytra Connector.
>
> Alternatively, you can manually edit the game's JSON file. The detailed
> steps is in section [`Replace the default Mixin`](#replace-the-default-mixin).

## Example Config

```json
{
  "enhancedCursorEnabled": true,
  "enhancedMatchingEnabled": true,
  "enhancedSchematicPastingEnabled": true,
  "noAutoCreateWorldScreen": true,
  "blockInfoCommandEnabled": true,
  "cameraInfoCommandEnabled": true,
  "gcCommandEnabled": true,
  "glfwCommandEnabled": true,
  "hitTestCommandEnabled": true,
  "litematicaPrinterCommandEnabled": true,
  "reflectionQueryCommandEnabled": true,
  "offlineIntegratedServer": true,
  "customGameModeSwitcherScreen": true,
  "gameModes": [
    {
      "type": null,
      "name": {
        "translate": "gui.cancel"
      },
      "command": null,
      "item": null
    },
    {
      "type": "creative",
      "name": {
        "translate": "gameMode.creative"
      },
      "command": "gamemode creative",
      "item": "minecraft:grass_block"
    },
    {
      "type": "survival",
      "name": {
        "translate": "gameMode.survival"
      },
      "command": "gamemode survival",
      "item": "minecraft:iron_sword"
    },
    {
      "type": "adventure",
      "name": {
        "translate": "gameMode.adventure"
      },
      "command": "gamemode adventure",
      "item": "minecraft:map"
    },
    {
      "type": "spectator",
      "name": {
        "translate": "gameMode.spectator"
      },
      "command": "gamemode spectator",
      "item": "minecraft:ender_eye"
    },
    {
      "type": null,
      "name": "time set day",
      "command": "time set day",
      "item": "minecraft:clock"
    },
    {
      "type": null,
      "name": {
        "text": "summon a super fireball",
        "bold": true
      },
      "command": "summon minecraft:fireball ~ ~ ~ {ExplosionPower:127b}",
      "item": "minecraft:fire_charge"
    }
  ]
}
```

## Replace the default Mixin

The version JSON contains libraries required by the game. 

- In vanilla-style installations (e.g. official launcher or HMCL), it typically
  shares the same name as the game `.jar` file, but with a `.json` extension.

- In MultiMC-style installations (e.g. MultiMC or Prism Launcher), the default
  library configuration is shared between instances. You should enable `Customize`
  option of Forge/NeoForge component within the launcher's version editing
  interface, then find `patches/net.minecraftforge.json` or
  `patches/net.neoforged.json` under the instance folder.

To modify the Mixin version, you need to open the JSON file mentioned above and
locate a JSON object similar to the following:
```json
{
  "name": "org.spongepowered:mixin:0.8.5",
  "downloads": {
    "artifact": {
      "path": "org/spongepowered/mixin/0.8.5/mixin-0.8.5.jar",
      "url": "https://maven.minecraftforge.net/org/spongepowered/mixin/0.8.5/mixin-0.8.5.jar",
      "sha1": "9d1c0c3a304ae6697ecd477218fa61b850bf57fc",
      "size": 1089277
    }
  }
},
```

Adjust the relevant parameters to specify a different Mixin version—for example,
version `0.8.6` (or higher) provided by SpongePowered, or version
`0.12.0+mixin.0.8.5` (or higher) maintained by the FabricMC fork. For example:
```json
{
  "name": "net.fabricmc:sponge-mixin:0.13.4+mixin.0.8.5",
  "downloads": {
    "artifact": {
      "path": "net/fabricmc/sponge-mixin/0.13.4+mixin.0.8.5/sponge-mixin-0.13.4+mixin.0.8.5.jar",
      "url": "https://maven.fabricmc.net/net/fabricmc/sponge-mixin/0.13.4+mixin.0.8.5/sponge-mixin-0.13.4+mixin.0.8.5.jar",
      "sha1": "8adf0cff1795a169141b9e16ad7b9f6e2527a990",
      "size": 1458874
    }
  }
},
```

However, changing the Mixin version may still lead to compatibility issues.
Please ensure that all mods are compatible with the target version. Generally,
for a Minecraft 1.20.1 Forge environment, using a version of Fabric Mixin
based on `0.8.5` (with a version string format like `x.x.x+mixin.0.8.5`) tends
to offer better compatibility than using versions `0.8.6` or higher provided by
SpongePowered or FabricMC.