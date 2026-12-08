# RexFastBreeder

Skip the long wait between animal breeds. Set a custom breeding cooldown, or remove it entirely, with a clean config made for server owners.

![Minecraft](https://img.shields.io/badge/Minecraft-1.17+-green.svg)
![Java](https://img.shields.io/badge/Java-21-orange.svg)
![Platform](https://img.shields.io/badge/Paper%20%2F%20Spigot-supported-blue.svg)
![License](https://img.shields.io/badge/License-AGPL%20v3.0-blue.svg)

---

## What it does

In vanilla Minecraft, after two animals breed they sit out for **5 minutes** before they can breed again.

**RexFastBreeder** lets you change that:

| Goal | What to set |
|------|-------------|
| Breed instantly again | `cooldown-seconds: 0` |
| Faster farms (e.g. 30s) | `cooldown-seconds: 30` |
| Slower / balanced | `cooldown-seconds: 600` |
| Vanilla behavior | Disable the plugin or set `enabled: false` |

Works with cows, sheep, pigs, chickens, wolves, horses, bees, and other breedable animals.

---

## Features

- **Custom cooldown** - from `0` (instant) up to whatever you want (seconds)
- **World filter** - all worlds, whitelist, or blacklist
- **Animal filter** - limit which mob types are affected
- **Permission mode** - optional VIP / donor-only faster breeding
- **Player-caused only** - only apply when a player fed the animals
- **Hot reload** - `/rfb reload` without restarting
- **Folia support** - region-safe entity scheduling
- **RexSystems-style config** - clear comments, hex colors in messages

---

## Requirements

- **Java 21+**
- **Paper, Spigot, or Folia** (Minecraft **1.17+**, including modern versions like **26.2**)

No other plugins required.

---

## Installation

1. Download **RexFastBreeder.jar**
2. Drop it in your server's `plugins/` folder
3. Restart the server
4. Edit `plugins/RexFastBreeder/config.yml`
5. Run `/rfb reload` to apply changes

---

## Commands

| Command | Aliases | Description | Permission |
|---------|---------|-------------|------------|
| `/rexfastbreeder` | `/rfb`, `/rexbreeder` | Main command | - |
| `/rfb reload` | - | Reload config | `rexfastbreeder.reload` |
| `/rfb info` | - | Show version & current cooldown | `rexfastbreeder.info` |
| `/rfb help` | - | Show help | `rexfastbreeder.help` |

---

## Permissions

| Permission | Description | Default |
|------------|-------------|---------|
| `rexfastbreeder.reload` | Reload configuration | op |
| `rexfastbreeder.info` | View plugin info | op |
| `rexfastbreeder.help` | View help | op |
| `rexfastbreeder.fastbreed` | Used when `require-permission` is enabled | true |

---

## Configuration

Default setup = **no cooldown** (instant re-breed). Change one number if you want something else.

### Cooldown

```yaml
settings:
  enabled: true
  # Vanilla is 300 (5 minutes). 0 = breed again immediately.
  cooldown-seconds: 0

  # Only change cooldown when a player fed the animals
  player-caused-only: false

  # Only for players with the permission (VIP farms, etc.)
  require-permission: false
  permission: "rexfastbreeder.fastbreed"
```

### Worlds

```yaml
worlds:
  mode: all          # all | whitelist | blacklist
  list:
    - world
    - world_nether
```

### Animals

```yaml
animals:
  mode: all          # all | whitelist | blacklist
  list:
    - COW
    - SHEEP
    - PIG
    - CHICKEN
```

Use Bukkit entity type names (`WOLF`, `HORSE`, `BEE`, `AXOLOTL`, etc.).

### Example: VIP-only instant breeding in the farm world

```yaml
settings:
  enabled: true
  cooldown-seconds: 0
  player-caused-only: true
  require-permission: true
  permission: "rexfastbreeder.fastbreed"

worlds:
  mode: whitelist
  list:
    - farmworld

animals:
  mode: all
  list: []
```

Give donors `rexfastbreeder.fastbreed`. Everyone else keeps vanilla cooldown in that world (plugin simply won't override for them).

---

## FAQ

**Does this make babies grow up instantly?**  
No. Only the **parent breeding cooldown** is changed. Baby growth is untouched.

**Will it break my economy / farm balance?**  
Only if you set cooldown to `0` on a big farm server. Use a higher value, world filters, or permission mode to keep things fair.

**Paper 26.2 / newest Minecraft?**  
Yes. The breeding API is the same. Drop the jar in and go.

**Folia?**  
Yes. Cooldown updates run on each animal's entity scheduler.

---

## Support

- **Website:** [rexsystems.me](https://rexsystems.me)
- **Issues / ideas:** open a report on the project page where you downloaded this
- **bStats:** [RexFastBreeder](https://bstats.org/plugin/bukkit/RexFastBreeder/32886)

---

## Statistics

![bStats](https://bstats.org/signatures/bukkit/RexFastBreeder.svg)

---

## License

RexFastBreeder is licensed under the **GNU Affero General Public License v3.0**. See [LICENSE](LICENSE) and [NOTICE](NOTICE).

---

**Developed by RexSystems** - Version 1.0.0
