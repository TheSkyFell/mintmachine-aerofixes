# Create: Mint & Machine - Aeronautics Fixes

A NeoForge 1.21.1 mod, made for the Create: Mint & Machine modpack. Mod ID: `mintmachine_aerofixes`.

Each fix can be switched off in its config.

- **Drop guard:** building or taking apart a ship copies every block and then clears the old places, and blocks that drop their contents when removed (Item Drains, Table Cloths, Portable Engines' fuel, ...) duplicated them. Item and experience drops at the old places are discarded while Sable moves the blocks.
- **Deferred collisions:** a ship hitting leaves, crops, melons, ice or TNT broke or primed the block from inside the physics step, which froze the server. The break now waits until the step has finished.
- **Disassembly check:** the Physics Assembler refuses to take a ship apart where chests, machines, walls or other solid blocks are in the way, instead of overwriting them.
- **Portable Engine:** an engine that Create breaks for turning against its network used to put itself back in the same tick (setting its "lit" state from a remembered block state), so it dropped and stayed. It now stays broken.
- **Teleport guard:** a ship's blocks are stored far out in the world, in Sable's "plot grid", so anything that aims a player at a block on a ship (Relics' Chorus Staff, for example) gets a position out there. Sable 2.0.6 moves such positions onto the ship for two of the three ways a player is teleported, but not for `teleportTo(level, x, y, z, yaw, pitch)`, so the player landed in the void (Sable #1667). This moves the position onto the ship for all three, and stops the teleport, with a message, when the ship isn't loaded.
- **Chorus Staff trail:** Relics' Chorus Staff draws a particle trail one point per block to where it was aimed. Aimed at a ship, that was about 20 million points, and the server froze. The trail is skipped when its ends are over 512 blocks apart (patches Relics 0.12.11; if a Relics update renames that code, the game logs a mixin error and carries on without this fix).
- **Create Teleporters:** the Quantum Linker searched the world's blocks itself and looked straight through ships, and the entity teleporter's range check saw a ship as ~20 million blocks away. Now the linker can be aimed at a block on a ship, and the range counts world distance when the teleporter or its target is on a ship. Its teleport also called a Sable push/pop pair the wrong way round and left the player at the ship's stored position, which crashed the server; that pair is skipped (patches Create Teleporters Remastered 3.0.2).
- **Stranded players:** a player saved inside the ships' storage area would crash the server on every join (terrain generation fails out there). Such a player is moved to the Overworld's world spawn as their data is read, and told why.
- Needs Sable 2.0.x (2.0.6 or later).

**Settings:** `config/mintmachine_aerofixes-common.toml`

## Reporting a problem

Open an issue at [TheSkyFell/mintmachine-aerofixes/issues](https://github.com/TheSkyFell/mintmachine-aerofixes/issues/new/choose). The form asks for the mod and NeoForge versions and a link to the game log (`logs/latest.log`) or crash report.

## Building

```
./gradlew build
```

The jar lands in `build/libs/`. GitHub Actions builds every push; the latest jar and build log are pushed to the `ci-output` branch and attached to each run as an artifact.

Other mods' classes come from `stubs/`: compile-only stand-ins whose signatures are copied from the exact versions in the modpack. They are never packaged, and CI fails if a stub class ends up in the jar. If a mod this depends on changes its API, update the matching stub.

MIT-licensed (`LICENSE`). Moved here from [TheSkyFell/mint-machine-mods](https://github.com/TheSkyFell/mint-machine-mods), with its history.
