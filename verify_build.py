import json
import sys
import zipfile
from pathlib import Path

jar = Path(sys.argv[1])
required = {
    "fabric.mod.json",
    "plaincraft-height-6000.mixins.json",
    "local/plaincraft/height6000/Height6000Patch.class",
    "local/plaincraft/height6000/mixin/BlockPosMixin.class",
    "local/plaincraft/height6000/mixin/TectonicConfigScreenBuilderMixin.class",
}

with zipfile.ZipFile(jar) as archive:
    names = set(archive.namelist())
    missing = sorted(required - names)
    if missing:
        raise SystemExit(f"Missing JAR entries: {missing}")
    metadata = json.loads(archive.read("fabric.mod.json"))
    mixins = json.loads(archive.read("plaincraft-height-6000.mixins.json"))

if metadata["id"] != "plaincraft_height_6000_patch":
    raise SystemExit("Unexpected mod id")
if "BlockPosMixin" not in mixins["mixins"]:
    raise SystemExit("BlockPos mixin is not registered")

print(f"verified={jar}")
print(f"entries={len(names)}")
print(f"version={metadata['version']}")
