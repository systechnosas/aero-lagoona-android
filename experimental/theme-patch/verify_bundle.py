from pathlib import Path
from zipfile import ZipFile
import hashlib, shutil
root = Path(__file__).resolve().parent
bundles = list((root / "patches/build/libs").glob("*.mpp"))
assert len(bundles) == 1, bundles
with ZipFile(bundles[0]) as z:
    assert z.testzip() is None
    names = z.namelist()
    assert "classes.dex" in names
    assert "com/systechno/aeroify/patches/AeroLagoonaPatchKt.class" in names
    assert "com/systechno/aeroify/patches/AquaColors.class" in names
    assert not any(n.endswith(".apk") or n.startswith("extensions/") for n in names)
dist = root / "dist"
dist.mkdir(exist_ok=True)
out = dist / "Aeroify-Theme-Patch-0.1.0.mpp"
shutil.copyfile(bundles[0], out)
(dist / "SHA256SUMS.txt").write_text(hashlib.sha256(out.read_bytes()).hexdigest()+"  "+out.name+"\n")
print("Verified package:", out.name)
