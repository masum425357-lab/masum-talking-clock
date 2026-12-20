# Masum Talking Clock (Python/Kivy)

মাসুম বাংলা ঘড়ি বলে — Python/Kivy source version for Android APK building with Buildozer.

## Build APK on Linux

```bash
sudo apt update
sudo apt install -y git zip unzip openjdk-17-jdk python3-pip python3-venv \
  autoconf libtool pkg-config zlib1g-dev libncurses5-dev libncursesw5-dev \
  libtinfo6 cmake libffi-dev libssl-dev automake autopoint gettext

python3 -m venv .venv
source .venv/bin/activate
pip install --upgrade pip
pip install buildozer cython
buildozer -v android debug
```

The APK will appear in `bin/`.

The first build downloads the Android SDK and NDK, so it needs an internet connection and can take several minutes.

## Run on desktop (optional)

```bash
pip install kivy plyer
python main.py
```

Desktop TTS depends on the platform. On Android, Plyer uses the device's Text-to-Speech engine.
