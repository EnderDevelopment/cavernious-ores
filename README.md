# OreBoost World — Minecraft Worldgen Mod (Fabric)

OreBoost World is a Minecraft mod (Fabric) that reworks vanilla world generation to give you a richer underground and a much taller sky. It boosts ore generation for every vanilla ore — coal, iron, copper, gold, redstone, lapis, diamond, emerald and ancient debris — with far more placement attempts per chunk and wider Y ranges, it deepens and extends the cave and canyon carvers so caverns stretch from near bedrock up to around Y 300, and it expands the overworld dimension to a height of 512 blocks (min Y -64, max Y 448), giving you an increased build height far above the vanilla limit. The changes ship entirely as vanilla worldgen JSON overrides inside the jar, so the mod is lightweight and easy to customize.

## Install

1. Install the Fabric Loader for Minecraft 26.3 (fabricloader 0.20.1 or newer, Java 25 or newer).
2. Install Fabric API — it is a required dependency.
3. Put the built `oreboost-1.0.0.jar` into your `mods` folder.
4. Start the game and **create a new world**. World generation overrides only apply to newly generated chunks and dimensions.

## Use

1. Create a fresh overworld and start exploring:
   - Ore veins appear much more frequently and across wider depth ranges (for example, coal up to ~40 attempts per chunk in the upper range, iron up to ~40, emerald up to 30).
   - Caves and canyons carve from about Y -10 up to Y 280–300 instead of stopping near the surface.
   - The build height is raised to Y 448, so you can construct far above the old limit.
2. Note that already-explored chunks in existing worlds keep their old generation; only new chunks use the boosted settings.
3. To customize, override the JSON files under `data/minecraft/worldgen/` with your own datapack (last definition wins).

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/1a46e20c-cf7e-4884-9968-fdb926cd5f85?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=1a46e20c-cf7e-4884-9968-fdb926cd5f85
