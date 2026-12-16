Build on your own computer (Windows builds on Windows, Linux builds on Linux):
  Install Node.js, Rust and the Tauri prerequisites (https://tauri.app/start/prerequisites/)
  npm install
  npm run tauri build
Results: src-tauri/target/release/ (program) and its bundle/ folder (installer, AppImage, deb).

Or push this folder to a GitHub repository; the Actions tab builds both and offers downloads.
Your data is also saved to silicon-sim.json in Documents.
