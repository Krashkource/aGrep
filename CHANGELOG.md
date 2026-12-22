# Changelog

## 2026.12 (this fork)

- Added 64-bit support (`arm64-v8a`, `x86_64`), including devices with 16 KB memory pages. Dropped the obsolete `armeabi` and `mips` builds.
- File access now uses the permissions required by Android 6 and later, including "All files access" on Android 11 and later.
- Opening a file in another app now uses a content provider, because Android 7 and later block `file://` links.
- Fixed the default font size, which was stored as -1.
- The directory picker can reach SD cards on versions of Android that hide `/storage`.
- Rotating the screen no longer restarts the search screen.
- "View" now passes the correct line number (it was one too low).
- The minimum version is now Android 5.0.
- Replaced the Eclipse project with a Gradle build.
- Translated the documentation and code comments into English. The app's Japanese language option is unchanged.

## Original project

Translated and condensed from the commit messages by Jiro.

- **2014-11-03**: Material theme.
- **2014-05-25**: `{` and `}` are now escaped in plain-text searches.
- **2014-04-15**: New icons (thanks to Non Miyabi). Multiple-word search. Search history is saved. Rebuilt with NDK r9 for multiple architectures. The keyboard no longer goes full screen in landscape.
- **2014-04-14**: ICS theme. Color picker ported from Jota+. Checkboxes in the directory and extension lists. Message and back button fixes.
- **2014-04-04**: Button to open the search history.
- **2013-11-23**: Support for Android 4.4 (KitKat).
- **2012-11-21**: Bug fixes.
- **2011-04-17**: Extensions are compared without regard to case. Fixed a crash on inaccessible directories.
- **2010-12-07**: 0.2.1. Adjustable font size and highlight colors. Option to pass the line number to Jota Text Editor.
- **2010-10-11**: Can be installed on the SD card. Search and the text viewer are faster and use less memory.
- **2010-09-27**: Switched to the native universalchardet library. Search results no longer open twice.
- **2010-09-11**: 0.1.0. Repository created.
