# aGrep

A grep-like text search app for Android. It searches the text files in the folders you choose, by plain words or regular expression, and detects each file's character encoding automatically.

This is a modified version of [aGrep by Jiro (Aquamarine Networks)](https://github.com/jiro-aqua/aGrep), published by [Krashkource](https://github.com/Krashkource). It adds 64-bit support and works with current Android versions. Please report problems with this version here, not to the original author.

## Download

Get the latest APK from the [Releases page](https://github.com/Krashkource/aGrep/releases/latest). If you have the original aGrep or an earlier test build installed, uninstall it first, because it was signed with a different key.

## Requirements

- Android 5.0 or later, 32-bit or 64-bit (ARM and x86)
- On Android 11 or later, "All files access". Android requires it for an app that searches files anywhere in storage. aGrep has no internet permission.

## How to use

1. Open aGrep and allow file access when asked.
2. Add a target directory: tap **+**, browse to the folder, then **long-press** its name to select it.
3. Add the file extensions to search, such as `txt`. Use **No Extension** for files without one.
4. Enter a search word and search. Without **Regular Expression**, words separated by spaces match any of the words.
5. Tap a result to view the file. In the viewer, tap a line to copy it, or long-press it to open the file in another app.

To remove a directory or extension, long-press it.

## Building

You need Android Studio, or JDK 17 with the Android SDK and NDK.

```
./gradlew assembleDebug
```

The APK is written to `build/outputs/apk/debug/`. The GitHub Actions workflow in `.github/workflows/build.yml` runs the same build and attaches the APK to each run.

### Release signing

Android only installs an update over an existing copy if both are signed with the same key. Add these repository secrets under **Settings > Secrets and variables > Actions**, and the workflow builds a signed release APK (`aGrep-release-apk`):

- `KEYSTORE_BASE64`: a PKCS12 keystore containing a key with the alias `agrep`, encoded as base64
- `KEYSTORE_PASSWORD`: the keystore password

Without them, the workflow builds a debug APK signed with a temporary key. Never commit the keystore.

To publish a release, increase `versionCode` and change `versionName` in `build.gradle`, add a section for the version to `CHANGELOG.md`, then create a release on GitHub with a matching tag such as `v2026.12`. The workflow attaches the APK and fills in the notes.

## Changes from the original

See [CHANGELOG.md](CHANGELOG.md).

## Credits

- **aGrep**: Copyright (C) 2010-2014 Jiro, Aquamarine Networks. [Source](https://github.com/jiro-aqua/aGrep), [blog](http://pandora.sblo.jp/), Twitter: @jiro_aqua
- **Jota+ (Text Editor)**, also by Jiro, Aquamarine Networks: the color picker screen (`ColorPickerActivity.java`) was ported from Jota+ by its author. The "Send Intent with line number" option is designed for Jota+ and [Jota Text Editor](https://github.com/jiro-aqua/JotaTextEditor).
- **universalchardet** (`jni/universalchardet`): Mozilla's character encoding detector, Copyright (C) Netscape Communications Corporation, ported to a C library by Kohei Taketa. See [jni/readme.txt](jni/readme.txt).
- **Icon**: designed by Non Miyabi.
- Earlier versions of aGrep also used [juniversalchardet](http://code.google.com/p/juniversalchardet/) and a ColorPickerDialog by [Y.A.M.](http://y-anz-m.blogspot.com/2010/05/androidcolorpickerdialog.html), based on Google's Android API Demos. Both have since been replaced.

## License

- aGrep is distributed under the NYSL, version 0.9982. See [LICENSE](LICENSE).
- universalchardet is available under the MPL 1.1, GPL 2.0 or later, or LGPL 2.1 or later. See [jni/MPL-1.1.txt](jni/MPL-1.1.txt).
- [NOTICE](NOTICE) holds the Apache License 2.0 text included with the original project.
