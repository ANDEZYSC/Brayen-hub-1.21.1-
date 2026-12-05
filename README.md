# BRAYEN HUB 2.0 — Minecraft 1.21.1 Fabric

This ZIP contains a custom Fabric mod starter with a Meteor-inspired category GUI.

## Included now
- Right Shift GUI, eight categories, scrolling module list and ON/OFF catalog toggles.
- Module names from the requested list, including Combat, Movement, Player, Render, World, Misc, HUD and Systems.
- Basic working HUD toggles: watermark, XYZ coordinates, Nether coordinate conversion, FPS and speed.
- Panic toggle disables all catalog switches.
- GitHub Actions workflow, Java 21, Gradle 8.10.2.

## Important
This is a **catalog + GUI foundation**, not a fully implemented cheat client. Most listed modules currently appear as toggles/placeholders and do not yet perform their named gameplay actions. HUD entries beyond the basic working items are catalog placeholders. Baritone, macros and commands are not bundled engines yet. Use client modifications only in singleplayer or servers that permit them.

## Build from Android
1. Create a GitHub repository named BRAYEN-HUB.
2. Upload all ZIP contents to the repository root, including the hidden `.github` folder.
3. Open Actions and run **Build BRAYEN HUB 2.0**.
4. Download artifact `BRAYEN-HUB-2.0-Minecraft-1.21.1`.
5. Install Fabric Loader for Minecraft 1.21.1 and Fabric API 0.102.1+1.21.1, then place the JAR in the `mods` folder.
