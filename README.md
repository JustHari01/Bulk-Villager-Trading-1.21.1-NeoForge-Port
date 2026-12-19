# Bulk Villager Trading (UNOFFICIAL)

A client-side NeoForge port of [Bulk Villager Trading](https://github.com/bradcarnage/Bulk-Villager-Trading) by Bradley (bradcarnage), adapted from the original MIT-licensed project for Minecraft 1.21.1.

Port source: [JustHari01/Bulk-Villager-Trading-1.21.1-NeoForge-Port](https://github.com/JustHari01/Bulk-Villager-Trading-1.21.1-NeoForge-Port)

After you shift-click a completed villager trade, the mod waits briefly and reselects that offer so Minecraft can refill its input slots. It does not attempt to refill an offer that is sold out. The delay runs outside the game thread; all screen, menu, and network operations are returned to the Minecraft client thread and are cancelled if the merchant screen closes, changes, or the player selects another offer.

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1.x
- Client side only

## Attribution and license

Original project: https://github.com/bradcarnage/Bulk-Villager-Trading

The original project is licensed under the MIT License. The upstream `LICENSE` file is retained. This unofficial port is not affiliated with or endorsed by Bradley (bradcarnage).

This port was developed with AI assistance.
