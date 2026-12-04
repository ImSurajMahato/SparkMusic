<p align="center">
  <img src="desktopApp/sparkmusic.png" alt="Spark Music logo" width="112" height="112">
</p>

<h1 align="center">Spark Music</h1>

<p align="center">
  Music and videos from YouTube, plus your own library. One open-source app for Android, desktop and iOS.
</p>

<p align="center">
  <a href="https://github.com/ImSurajMahato/SparkMusic/releases/latest"><img alt="Latest release" src="https://img.shields.io/github/v/release/ImSurajMahato/SparkMusic"></a>
  <a href="LICENSE"><img alt="License: GPL-3.0" src="https://img.shields.io/badge/license-GPL--3.0-2c7a2c"></a>
  <img alt="Platforms: Android, Android TV, macOS, Windows, Linux, iOS" src="https://img.shields.io/badge/platforms-Android%20%C2%B7%20TV%20%C2%B7%20macOS%20%C2%B7%20Windows%20%C2%B7%20Linux%20%C2%B7%20iOS-6a3fb5">
  <img alt="Built with Kotlin Multiplatform" src="https://img.shields.io/badge/built%20with-Kotlin%20Multiplatform-b35900">
  <img alt="Desktop app in Rust" src="https://img.shields.io/badge/desktop-Rust-b7410e">
</p>

<p align="center">
  <b><a href="https://github.com/ImSurajMahato/SparkMusic/releases/latest">Download</a></b> ·
  <b><a href="https://t.me/pearlspark">Telegram</a></b> ·
  <b><a href="CHANGELOG.md">Changelog</a></b> ·
  <b><a href="https://github.com/ImSurajMahato/SparkMusic/issues">Report a bug</a></b>
</p>

> [!CAUTION]
> **Only install Spark Music from the [GitHub Releases](https://github.com/ImSurajMahato/SparkMusic/releases) or the [Telegram channel](https://t.me/pearlspark).** Anyone can build a modified copy, and a fake app can steal your Google account when you sign in.
>
> The developer is not responsible for any misuse of the application.

## Features

Just another YouTube client, try it out yourself.
Missing something? [Open a new issue](https://github.com/ImSurajMahato/SparkMusic/issues/new).

## Download

Get the latest version from the **[Releases page](https://github.com/ImSurajMahato/SparkMusic/releases/latest)**.

| Platform                                  | Requires | File |
|-------------------------------------------|---|---|
| Android (phone, tablet, TV, Android Auto) | Android 7.0 | `.apk` |
| macOS (Apple silicon, Intel)              | macOS 11 | `.dmg` |
| Windows (x64, ARM64)                      | Windows 10 | `.exe` installer |
| Linux (x64, ARM64)                        | Ubuntu 22.04, Debian 12 (glibc 2.35) | `.deb` or `.AppImage` |
| iOS, iPadOS                               | iOS 15 | build from source |

The desktop app is a native app written in Rust ([`desktopRust/`](desktopRust/README.md)), built from the same
player, engine and strings as the Android and iOS apps. On Linux, the `.deb` installs system-wide and updates
from inside the app; the `.AppImage` runs without installing.

## Building

Every platform needs **JDK 17+** (CI uses 21), **Node.js** (CI uses 22) and **CMake 3.20+**, plus FFmpeg from
the [ffmpeg-build mirror](https://github.com/ImSurajMahato/ffmpeg-build) checked out next to this repository.
The desktop app also needs **Rust** and a few system libraries: [`desktopRust/README.md`](desktopRust/README.md).

```sh
./gradlew :androidApp:installDebug   # Android, on a connected device
# Desktop: build the engine bundles once, then run the Rust app
./gradlew :engine-js:closureJs :engine-js:closurePlayerJs
cd desktopRust && cargo run -p sparkmusic
```

`./gradlew :desktopApp:run` starts the JVM desktop shell, a development tool for trying the shared Compose UI
without a phone or emulator; it is not the desktop app that ships.

<details>
<summary><b>FFmpeg</b></summary>

FFmpeg comes from the [ffmpeg-build mirror](https://github.com/ImSurajMahato/ffmpeg-build), checked out next to
this repository (`../ffmpeg-build`) and built locally — nothing is downloaded. Check out the commit CI builds
against (`FFMPEG_BUILD_REF` in [`release.yml`](.github/workflows/release.yml)), then build the targets
you need (its README has the details). A missing build fails with the command that produces it.

```sh
# Windows: first `git config --global core.autocrlf false`, or the build scripts break on CRLF
git clone --recursive --shallow-submodules https://github.com/ImSurajMahato/ffmpeg-build ../ffmpeg-build
git -C ../ffmpeg-build checkout "$(sed -n 's/^ *FFMPEG_BUILD_REF: //p' .github/workflows/release.yml)"
cd ../ffmpeg-build
scripts/build-desktop.sh            # desktop: macOS, Linux, or Windows from an MSYS2 shell
scripts/build-android.sh arm64-v8a  # Android, once per ABI: armeabi-v7a, arm64-v8a, x86, x86_64
```

</details>

## Terms and privacy

The [Terms of Use & Privacy Policy](TERMS.md) covers everything: what the app keeps on your device,
what leaves it, and how to reach the developer.

## Credits and license

Spark Music is built on the open-source **YMusic** project and released under the
[GNU GPL v3.0](LICENSE). All product names, logos and brands are property of their respective owners.

**Maintained by Suraj Mahato** — [Telegram](https://t.me/pearlspark) ·
[GitHub](https://github.com/ImSurajMahato) · `admin@sparkkosh.com`
