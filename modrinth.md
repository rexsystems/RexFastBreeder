# RexFastBreeder

Change how long animals wait before they can breed again. Vanilla makes parents sit out 5 minutes. Set your own number of seconds, or 0 to breed again right away.

**Java 21. Paper, Purpur, Spigot, or Folia.**

## Features

- Breeding cooldown in seconds, from `0` (instant) upward
- World filter: all worlds, a whitelist, or a blacklist
- Animal filter by entity type
- Only apply when a player fed the animals, if you want natural breeding left alone
- Permission mode, so only players with `rexfastbreeder.fastbreed` get the faster cooldown
- Baby growth time is not changed, only the parents' cooldown
- Reload with `/rfb reload`
- Folia: the cooldown is set on each animal's own scheduler

## Commands

| Command | Description | Permission |
|---|---|---|
| `/rfb reload` | Reload `config.yml` | `rexfastbreeder.reload` |
| `/rfb info` | Show the version and the current cooldown | `rexfastbreeder.info` |
| `/rfb help` | Show help | `rexfastbreeder.help` |

Aliases: `/rexfastbreeder`, `/rexbreeder`

## Permissions

| Permission | Default | Description |
|---|---|---|
| `rexfastbreeder.reload` | op | Reload the configuration |
| `rexfastbreeder.info` | op | View plugin info |
| `rexfastbreeder.help` | op | View help |
| `rexfastbreeder.fastbreed` | true | Needed when `require-permission` is on |

## Configuration

```yaml
settings:
  enabled: true
  # Vanilla is 300 (5 minutes). 0 = breed again immediately.
  cooldown-seconds: 0
  # Only change the cooldown when a player fed the animals
  player-caused-only: false
  # Only for players with the permission below
  require-permission: false
  permission: "rexfastbreeder.fastbreed"

worlds:
  mode: all          # all | whitelist | blacklist
  list:
    - world

animals:
  mode: all          # all | whitelist | blacklist
  list:
    - COW
    - SHEEP
```

Messages take `&` codes, `&#RRGGBB`, and `#RRGGBB`.

## Installation

1. Put the jar in `plugins/`.
2. Restart the server.
3. Edit `plugins/RexFastBreeder/config.yml`, then run `/rfb reload`.

## Links

- [Documentation](https://docs.rexsystems.me/rexfastbreeder/)
- [Source code](https://github.com/rexsystems/RexFastBreeder)
- [Report an issue](https://github.com/rexsystems/RexFastBreeder/issues)

Licensed under AGPL-3.0.
