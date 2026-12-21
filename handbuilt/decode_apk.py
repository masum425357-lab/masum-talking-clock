import base64
from pathlib import Path

src = Path(__file__).with_name('MasumTalkingClock.apk.b64')
out = Path(__file__).with_name('MasumTalkingClock.apk')
out.write_bytes(base64.b64decode(src.read_text()))
print(f'Created {out.name}: {out.stat().st_size} bytes')
