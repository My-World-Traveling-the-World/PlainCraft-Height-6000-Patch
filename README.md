# PlainCraft Height 6000 Patch

Experimental Fabric patch for Minecraft 1.21.1 and Tectonic 3.0.26.

## What it changes

- Changes `BlockPos` packed coordinates from the vanilla 26/26/12 bit layout to 25/25/14.
- Expands Minecraft's derived dimension coordinate validation to approximately Y -8176 through 8175.
- Changes Tectonic's `max_y` slider maximum from 2032 to 6000.
- Allows `tectonic.json` to use `max_y: 6000` with a 16-aligned `min_y`.

## Important warning

Use this patch only when creating a new world. The packed `BlockPos` long format changes, so existing worlds and mod data that saved packed positions may decode them differently.

All clients and the server must install the same patch. Removing it from a world created with the patch can corrupt saved positions or make the world unloadable.

The safe horizontal packed-coordinate range becomes approximately X/Z -16,777,216 through 16,777,215. Normal play is unaffected, but travelling near the vanilla 30-million-block border is unsupported.

Recommended Tectonic settings:

```json
"global_terrain": {
  "max_y": 6000,
  "min_y": -128
}
```

`max_y` is exclusive, so `6000` means the highest block coordinate is Y=5999.
