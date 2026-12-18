# Silicon Simulator 3D

**Bahasa / Language:** [English](README.md) | Bahasa Indonesia

Sandbox 3D untuk belajar tata letak (layout) chip pada tingkat transistor. Versi 1.0.1, oleh **ZenPy101**.

Banyak simulator meminta Anda mengatur tegangan, arus, dan daya, atau malah mengabaikan jalur daya sama sekali. Simulator ini berada di tengah-tengah: Anda wajib menghubungkan `VDD` dan `GND`, tetapi transistor bekerja sebagai sakelar sederhana sehingga tidak ada resistor atau catu daya yang perlu disetel.

Baru mengenal transistor? Tonton [video penjelasan ini](https://www.youtube.com/watch?v=_Pqfjer8-O4).

## Fitur

- Seret sel yang sudah ditempatkan untuk memindahkannya, undo dan redo, serta pintasan papan ketik (tercantum di Tutorial dalam aplikasi)
- Tata letak 3D dengan lapisan silicon, gate, dan hingga 8 lapisan metal pada grid tanpa batas
- Mode simulasi **Instant**, **Propagation**, dan **Clocked**
- Sel yang dapat digunakan ulang beserta pustaka sel (*Cell library*) dan riwayat versi
- Proyek terpisah, dengan simpan otomatis (*autosave*), duplikasi, ekspor, dan impor
- Tutorial bawaan, serta opsi grafis **Lite graphics** untuk perangkat yang lambat
- Tersedia sebagai PWA yang dapat berjalan offline, APK Android, Linux (`.deb` dan biner mandiri `.x86_64`), dan Windows (`.exe`)

## Cara menggunakan

### Membangun rangkaian (*Build*)

Pilih lapisan (*layer*), lalu pilih alat (*tool*). Hanya lapisan yang sedang aktif yang dapat diedit.

| Lapisan | Apa yang ditempatkan |
|---|---|
| Silicon | Jalur N dan P |
| Gate | Gerbang (*gate*), digambar melintasi silicon untuk membuat transistor |
| Metal 1 ke atas | Kabel (*wire*), VDD, GND, Input, Output, Clock |

- **Transistor N** menyala dengan nilai `1`. **Transistor P** menyala dengan nilai `0`.
- Komponen yang bertetangga pada lapisan yang sama saling terhubung (silicon N dan P tidak saling terhubung).
- Untuk menghubungkan antarlapisan, pasang kabel di metal lalu tambahkan **Via down**.
- Gunakan **Toggle input** untuk mengubah nilai input antara `0` dan `1`.

**Latihan pertama:** buat sebuah inverter. Pasang transistor P di antara `VDD` dan output, transistor N di antara output dan `GND`, lalu hubungkan kedua gate-nya ke satu input yang sama.

### Navigasi tampilan

Dengan **Select / rotate**, seret untuk memutar dan memiringkan tampilan, lalu ketuk komponen untuk menelusuri jalurnya. Cubit (*pinch*) atau gulir (*scroll*) untuk memperbesar/memperkecil. Geser tampilan (*pan*) dengan dua jari, Shift-seret, atau seret klik tengah. **Find circuit** memusatkan kembali tampilan ke rangkaian.

### Membaca sinyal

- **Titik kuning:** `1`
- **Titik gelap:** `0`
- **Tanpa titik terisi:** mengambang (*floating*, tidak digerakkan sumber)
- **Merah:** korsleting (*short circuit*)
- **Ungu:** tidak stabil, biasanya akibat loop umpan balik (*feedback loop*)

### Mode simulasi

| Mode | Perilaku |
|---|---|
| Instant (default) | Menampilkan hasil akhir secara langsung |
| Propagation | Setiap tahap transistor memerlukan `0.2 s`; kabel tidak memiliki jeda |
| Clocked | Memiliki jeda propagasi, ditambah komponen Clock yang berjalan pada `0.1` hingga `5 Hz` |

### Sel (*Cells*)

1. Ketuk **New cell** (atau gunakan yang ada di lembar kerja), bangun rangkaiannya, dan sertakan pin-pinnya.
2. Ketik nama sel dan ketuk **Save cell**.
3. Tempatkan dari **Cell library**.

Sel yang ditempatkan menampilkan bagian dalamnya. Pin-pinnya menjadi terminal: **oranye** untuk `VDD`, **hitam** untuk `GND`, dan **emas** untuk lainnya. Transistor di dalamnya tetap mati hingga `VDD` dan `GND`-nya terhubung.

Menyimpan sel yang diubah akan membuat versi baru. Salinan yang sudah ditempatkan akan diperbarui otomatis jika versi baru muat; jika tidak, salinan tersebut ditandai **outdated**. Kosongkan ruang di sekitarnya, lalu ketuk salinan tersebut dengan **Select** untuk memperbaruinya. Anda juga dapat memulihkan versi sebelumnya yang masih ada di riwayat.

## Data Anda

Proyek disimpan di perangkat Anda, bukan di dalam program. Sel dimiliki oleh masing-masing proyek.

- Gunakan **Export file** untuk mencadangkan proyek atau memindahkannya ke perangkat lain.
- Di browser, PWA, atau aplikasi Android, proyek disimpan di `localStorage` dengan cadangan `IndexedDB` (`ss3d`); menghapus data situs/aplikasi akan menghapusnya. **Export file** menyimpan ekspor proyek `.json` langsung ke folder Downloads perangkat Anda (di browser/PWA melalui unduhan blob `application/json`, dan di APK Android secara native melalui plugin `DownloadExport` ke `Downloads/`).
- Di aplikasi desktop Windows dan Linux (`silicon-sim-tauri/`), data juga ditulis secara atomik ke `silicon-sim.json` di folder Documents Anda (atau direktori data aplikasi sebagai cadangan), dan **Export file** menyimpan file `.json` langsung ke folder Downloads Anda.

## Instalasi

### Aplikasi web (PWA)

Buka [Rilis GitHub Page](https://zenhub101.github.io/silicon-simulator-3d/), buka menu browser (kanan atas atau kanan bawah, ikon tiga titik), lalu pilih **Install app** atau **Add to Home Screen**. Jangan pilih **Add Shortcut**, karena itu hanya membuat pintasan browser, bukan aplikasinya.

File-file di root (`index.html`, `manifest.webmanifest`, `sw.js`, `icon-192.png`, `icon-512.png`, `icon-1024.png`) juga dapat disajikan dari host statis HTTPS mana pun (GitHub Pages, Netlify, dll.) dan tetap bekerja secara offline setelah kunjungan pertama. Membuka `index.html` langsung dari disk (`file://`) tidak akan menginstal service worker.

### Unduhan siap pakai (`executables/`)

Build siap pakai v1.0.1 tersedia di `executables/`:

- **Android:** `executables/silicon-simulator-3d-v1.0.1.apk` (APK rilis bertanda tangan yang dapat berjalan offline)
- **Linux (Debian / Ubuntu):** `executables/silicon-simulator-3d-v1.0.1.deb` (instal dengan `sudo apt install ./executables/silicon-simulator-3d-v1.0.1.deb`)
- **Linux (biner x86_64):** `executables/silicon-simulator-3d-v1.0.1.x86_64` (jadikan executable dengan `chmod +x` lalu jalankan)
- **Windows:** `executables/silicon-simulator-3d-v1.0.1.exe`

## Struktur repositori

```text
.
├── index.html                  # Aplikasi PWA mandiri (HTML/CSS/JS dalam satu file)
├── manifest.webmanifest        # Manifes web app PWA
├── sw.js                       # Service worker untuk caching offline
├── icon-192.png                # Ikon PWA (192x192)
├── icon-512.png                # Ikon PWA (512x512)
├── icon-1024.png               # Sumber ikon utama 1024x1024 dengan padding
├── README.txt                  # Catatan singkat hosting PWA
├── executables/                # Biner rilis siap pakai v1.0.1 (.apk, .deb, .exe, .x86_64)
├── build packages/             # Arsip paket sumber (silicon-sim-pwa.zip, silicon-sim-tauri.zip)
├── silicon-sim-tauri/          # Proyek aktif Tauri v2 (desktop) + Capacitor (Android)
│   ├── src/index.html          # Frontend desktop dengan binding penyimpanan & ekspor native window.__TAURI__
│   ├── src-tauri/              # Backend Rust Tauri v2, konfigurasi (tauri.conf.json), dan ikon aplikasi
│   ├── www/                    # File PWA root mandiri yang disinkronkan untuk Capacitor Android (di-gitignore)
│   ├── capacitor.config.json   # Konfigurasi Capacitor (appId: com.zenpy101.siliconsimulator3d)
│   ├── android/                # Proyek Gradle Android Capacitor
│   ├── release/                # Folder keluaran lokal APK rilis (di-gitignore)
│   └── .github/workflows/      # Template workflow GitHub Actions untuk build Tauri Windows/Linux
├── src-tauri/                  # Kerangka awal Tauri di root (disimpan sebagai referensi; gunakan silicon-sim-tauri/)
├── package.json                # devDependency Node di root (@tauri-apps/cli)
└── LICENSE                     # Lisensi MIT
```

## Membangun dari kode sumber

Seluruh build desktop dan Android yang aktif dikonfigurasi di dalam `silicon-sim-tauri/`.

### Windows dan Linux (Tauri v2)

Instal Node.js, Rust, dan [prasyarat Tauri](https://tauri.app/start/prerequisites/), lalu jalankan di dalam `silicon-sim-tauri/`:

```sh
cd silicon-sim-tauri
npm install
npm run tauri build
```

Untuk membangun paket Debian `.deb` saja di Linux:

```sh
cd silicon-sim-tauri
npm run tauri build -- --bundles deb
```

Untuk membuat ulang ikon aplikasi desktop dari `icon-1024.png` di root:

```sh
cd silicon-sim-tauri
npx tauri icon ../icon-1024.png
```

Hasil build ditempatkan di `silicon-sim-tauri/src-tauri/target/release/` (dan `bundle/`, misalnya `bundle/deb/` dan `bundle/appimage/`), atau `silicon-sim-tauri/src-tauri/target/x86_64-pc-windows-msvc/release/` untuk Windows.

### APK Android (Capacitor + Gradle CLI)

Proyek Android membungkus PWA root mandiri (`silicon-sim-tauri/www/`, **bukan** `silicon-sim-tauri/src/index.html` yang mengandalkan binding desktop `window.__TAURI__`) agar dapat berjalan offline di WebView Capacitor. `MainActivity.java` mendaftarkan plugin Capacitor `DownloadExport` (dipertahankan melalui R8 di `proguard-rules.pro`) agar **Export file** menulis ekspor `.json` langsung ke folder `Downloads` ponsel (`MediaStore.Downloads` pada Android 10+, atau `Environment.DIRECTORY_DOWNLOADS` dengan izin `WRITE_EXTERNAL_STORAGE` `maxSdkVersion="28"` pada Android 6–9).

**Prasyarat:**
- Node.js
- Android SDK (`ANDROID_HOME`, misalnya `/usr/lib/android-sdk`)
- JDK 17 (diatur melalui `org.gradle.java.home` di `silicon-sim-tauri/android/gradle.properties`; `silicon-sim-tauri/android/build.gradle` menyelaraskan subproyek Android ke `JavaVersion.VERSION_17`)

1. Pastikan `silicon-sim-tauri/www/` berisi file PWA root (`index.html`, `manifest.webmanifest`, `sw.js`, `icon-192.png`, `icon-512.png`, `icon-1024.png`) lalu sinkronkan Capacitor:

   ```sh
   cp index.html manifest.webmanifest sw.js icon-192.png icon-512.png icon-1024.png silicon-sim-tauri/www/
   cd silicon-sim-tauri
   npx cap sync android
   ```

2. Bangun APK debug:

   ```sh
   cd silicon-sim-tauri/android
   ANDROID_HOME=/usr/lib/android-sdk ./gradlew assembleDebug --no-daemon
   ```

3. Bangun APK rilis bertanda tangan (dengan minifikasi R8 dan *resource shrinking* aktif):

   - Buat keystore di `silicon-sim-tauri/android/app/silicon-sim-release.jks` dan buat `silicon-sim-tauri/android/keystore.properties` (`storeFile`, `storePassword`, `keyAlias`, `keyPassword`). Kedua file ini ada di `.gitignore`—simpan cadangan offline yang aman untuk keystore dan kata sandinya.
   - Jalankan:

     ```sh
     cd silicon-sim-tauri/android
     ANDROID_HOME=/usr/lib/android-sdk ./gradlew assembleRelease --no-daemon
     ```

   APK bertanda tangan akan dibuat di `silicon-sim-tauri/android/app/build/outputs/apk/release/app-release.apk`.

## Batasan

Ini adalah model pembelajaran, bukan simulator kelistrikan. Simulator ini tidak memodelkan level tegangan, arus, daya, ukuran transistor, maupun jeda kabel. Jangan digunakan untuk memverifikasi desain chip nyata.

## Lisensi

Lisensi MIT — lihat [LICENSE](LICENSE).
