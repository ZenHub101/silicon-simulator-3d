# Silicon Simulator 3D

**Language / Bahasa:** English | [Bahasa Indonesia](README.id.md)

A 3D sandbox for learning chip layout at the transistor level. Version 1.0.1, by **ZenPy101**.

Many simulators either ask you to configure voltage, current and power, or ignore power lines entirely. This one sits in between: you must wire VDD and GND, but transistors act as simple switches, so there are no resistors or power supplies to tune.

New to transistors? Watch [this explanation video](https://www.youtube.com/watch?v=_Pqfjer8-O4).

## Features

- Drag placed cells to move them, undo and redo, and keyboard shortcuts (listed in the in-app Tutorial)
- 3D layout with silicon, gate and up to 8 metal layers, on an unbounded grid
- Instant, Propagation and Clocked simulation modes
- Reusable cells with a cell library and version history
- Separate projects, with autosave, duplicate, export and import
- Built-in tutorial, and a Lite graphics option for slow devices
- Available as an offline-capable PWA, Android APK, Linux (`.deb` and standalone `.x86_64`), and Windows (`.exe`)

## How to use it

### Build

Pick a layer, then a tool. Only the active layer is edited.

| Layer | What goes there |
|---|---|
| Silicon | N and P strips |
| Gate | Gates, drawn across silicon to make transistors |
| Metal 1 and up | Wires, VDD, GND, Input, Output, Clock |

- An **N transistor** turns on with `1`. A **P transistor** turns on with `0`.
- Neighbors on the same layer connect (N and P silicon do not).
- To connect layers, place a wire on metal, then add **Via down**.
- Use **Toggle input** to switch an input between `0` and `1`.

**First exercise:** build an inverter. Put a P transistor between VDD and the output, an N transistor between the output and GND, and drive both gates from one input.

### Move around

With **Select / rotate**, drag to turn and tilt, and tap a part to trace its wire. Pinch or scroll to zoom. Pan with two fingers, Shift-drag or middle-drag. **Find circuit** recenters the view.

### Read the signals

- **Yellow dot:** `1`
- **Dark dot:** `0`
- **No filled dot:** floating (not driven)
- **Red:** short circuit
- **Purple:** unstable, usually a feedback loop

### Simulation modes

| Mode | Behavior |
|---|---|
| Instant (default) | Shows the final result at once |
| Propagation | Each transistor stage takes `0.2 s`; wires have no delay |
| Clocked | Propagation delays, plus Clock parts running at `0.1` to `5 Hz` |

### Cells

1. Tap **New cell** (or use what is on the sheet), build the circuit, and include its pins.
2. Type a name and tap **Save cell**.
3. Place it from the **Cell library**.

A placed cell shows its insides. Its pins become terminals: **orange** for VDD, **black** for GND, **gold** for the rest. Its transistors stay off until its VDD and GND are connected.

Saving a changed cell creates a new version. Placed copies update automatically if the new version fits; otherwise they are marked **outdated**. Make room, then tap the copy with **Select** to update it. You can restore earlier versions still in the history.

## Your data

Projects are stored on your device, not inside the program. Cells belong to one project.

- Use **Export file** to back up a project or move it to another device.
- In a browser, PWA, or Android app, projects are stored in `localStorage` with an `IndexedDB` (`ss3d`) backup; clearing site/app data erases them. **Export file** saves `.json` project exports directly to your device's Downloads folder (in the browser/PWA via `application/json` blob download, and in the Android APK natively via the `DownloadExport` plugin into `Downloads/`).
- In the Windows and Linux desktop apps (`silicon-sim-tauri/`), data is also written atomically to `silicon-sim.json` in your Documents folder (falling back to the app data directory), and **Export file** saves `.json` exports directly to your Downloads folder.

## Installing

### Web app (PWA)

Go to [the GitHub Page Release](https://zenhub101.github.io/silicon-simulator-3d/), open the browser menu (top-right or bottom-right, looks like three dots), then choose **Install app** or **Add to Home Screen**. Don't choose **Add Shortcut**, because that only gives a browser shortcut, not the app.

The root files (`index.html`, `manifest.webmanifest`, `sw.js`, `icon-192.png`, `icon-512.png`, `icon-1024.png`) can also be served from any HTTPS static host (GitHub Pages, Netlify, etc.) and work offline after the first visit. Opening `index.html` directly from disk (`file://`) will not install the service worker.

### Prebuilt downloads (`executables/`)

Ready-to-run v1.0.1 builds are available in `executables/`:

- **Android:** `executables/silicon-simulator-3d-v1.0.1.apk` (signed offline-capable release APK)
- **Linux (Debian / Ubuntu):** `executables/silicon-simulator-3d-v1.0.1.deb` (install with `sudo apt install ./executables/silicon-simulator-3d-v1.0.1.deb`)
- **Linux (x86_64 binary):** `executables/silicon-simulator-3d-v1.0.1.x86_64` (make executable with `chmod +x` and run)
- **Windows:** `executables/silicon-simulator-3d-v1.0.1.exe`

## Repository structure

```text
.
├── index.html                  # Standalone PWA app (self-contained HTML/CSS/JS)
├── manifest.webmanifest        # PWA web app manifest
├── sw.js                       # Service worker for offline caching
├── icon-192.png                # PWA icon (192x192)
├── icon-512.png                # PWA icon (512x512)
├── icon-1024.png               # Master padded 1024x1024 icon source
├── README.txt                  # Short PWA hosting note
├── executables/                # Prebuilt v1.0.1 binaries (.apk, .deb, .exe, .x86_64)
├── build packages/             # Archived source bundles (silicon-sim-pwa.zip, silicon-sim-tauri.zip)
├── silicon-sim-tauri/          # Active Tauri v2 (desktop) + Capacitor (Android) project
│   ├── src/index.html          # Desktop frontend with window.__TAURI__ native storage & export bindings
│   ├── src-tauri/              # Rust Tauri v2 backend, config (tauri.conf.json), and app icons
│   ├── www/                    # Standalone root PWA files synced for Capacitor Android (gitignored)
│   ├── capacitor.config.json   # Capacitor configuration (appId: com.zenpy101.siliconsimulator3d)
│   ├── android/                # Capacitor Android Gradle project
│   ├── release/                # Local release APK output folder (gitignored)
│   └── .github/workflows/      # GitHub Actions workflow template for Windows/Linux Tauri builds
├── src-tauri/                  # Earlier root-level Tauri scaffold (kept for reference; use silicon-sim-tauri/)
├── package.json                # Root Node devDependency (@tauri-apps/cli)
└── LICENSE                     # MIT License
```

## Building from source

All active desktop and Android builds are configured inside `silicon-sim-tauri/`.

### Windows and Linux (Tauri v2)

Install Node.js, Rust, and the [Tauri prerequisites](https://tauri.app/start/prerequisites/), then run inside `silicon-sim-tauri/`:

```sh
cd silicon-sim-tauri
npm install
npm run tauri build
```

To build only a Debian `.deb` package on Linux:

```sh
cd silicon-sim-tauri
npm run tauri build -- --bundles deb
```

To regenerate the desktop app icons from the root `icon-1024.png`:

```sh
cd silicon-sim-tauri
npx tauri icon ../icon-1024.png
```

Build outputs are placed in `silicon-sim-tauri/src-tauri/target/release/` (and `bundle/`, e.g. `bundle/deb/` and `bundle/appimage/`), or `silicon-sim-tauri/src-tauri/target/x86_64-pc-windows-msvc/release/` for Windows.

### Android APK (Capacitor + Gradle CLI)

The Android project wraps the standalone root PWA (`silicon-sim-tauri/www/`, **not** `silicon-sim-tauri/src/index.html` which expects desktop `window.__TAURI__` bindings) so it runs offline in Capacitor's WebView. `MainActivity.java` registers the `DownloadExport` Capacitor plugin (kept through R8 via `proguard-rules.pro`) so **Export file** writes `.json` exports directly to the phone's `Downloads` folder (`MediaStore.Downloads` on Android 10+, or `Environment.DIRECTORY_DOWNLOADS` with `WRITE_EXTERNAL_STORAGE` `maxSdkVersion="28"` on Android 6–9).

**Prerequisites:**
- Node.js
- Android SDK (`ANDROID_HOME`, e.g. `/usr/lib/android-sdk`)
- JDK 17 (configured via `org.gradle.java.home` in `silicon-sim-tauri/android/gradle.properties`; `silicon-sim-tauri/android/build.gradle` aligns Android subprojects to `JavaVersion.VERSION_17`)

1. Ensure `silicon-sim-tauri/www/` contains the root PWA files (`index.html`, `manifest.webmanifest`, `sw.js`, `icon-192.png`, `icon-512.png`, `icon-1024.png`) and sync Capacitor:

   ```sh
   cp index.html manifest.webmanifest sw.js icon-192.png icon-512.png icon-1024.png silicon-sim-tauri/www/
   cd silicon-sim-tauri
   npx cap sync android
   ```

2. Build a debug APK:

   ```sh
   cd silicon-sim-tauri/android
   ANDROID_HOME=/usr/lib/android-sdk ./gradlew assembleDebug --no-daemon
   ```

3. Build a signed release APK (with R8 minification and resource shrinking enabled):

   - Generate a keystore at `silicon-sim-tauri/android/app/silicon-sim-release.jks` and create `silicon-sim-tauri/android/keystore.properties` (`storeFile`, `storePassword`, `keyAlias`, `keyPassword`). Both files are gitignored—keep a secure offline backup of your keystore and passwords.
   - Run:

     ```sh
     cd silicon-sim-tauri/android
     ANDROID_HOME=/usr/lib/android-sdk ./gradlew assembleRelease --no-daemon
     ```

   The signed APK is written to `silicon-sim-tauri/android/app/build/outputs/apk/release/app-release.apk`.

## Limitations

This is a teaching model, not an electrical simulator. It does not model voltage levels, current, power, transistor sizing or wire delay. Do not use it to verify real chip designs.

## License

MIT License — see [LICENSE](LICENSE).
