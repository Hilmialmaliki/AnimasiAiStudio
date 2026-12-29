# Animasi AI Studio — Android starter project

Versi sumber: 0.2.0 (prototipe editor naskah)

## Fitur yang sudah ada
- Aplikasi Android native dengan Kotlin dan Jetpack Compose.
- Input nama proyek dan naskah cerita.
- Pemisahan adegan berdasarkan baris kosong.
- Penyimpanan otomatis nama proyek dan naskah di perangkat.
- Pratinjau suara menggunakan Android Text-to-Speech (bahasa Indonesia jika tersedia pada perangkat).
- Workflow GitHub Actions untuk membangun APK debug di cloud.

## Belum tersedia
- Generator karakter 3D otomatis dan rigging.
- Animasi berjalan/berbicara dan sinkronisasi bibir.
- Generator suara neural AI.
- Timeline penyuntingan dan render/ekspor MP4.

Fitur-fitur tersebut belum boleh dianggap selesai. Proyek ini adalah fondasi awal dan belum diuji pada perangkat fisik.

## Membangun APK hanya dengan HP
1. Ekstrak ZIP menggunakan aplikasi pengelola file di Android.
2. Buat repositori baru di GitHub melalui browser HP.
3. Unggah seluruh isi folder `AnimasiAIStudio` ke repositori, termasuk folder tersembunyi `.github/workflows`.
4. Buka tab **Actions** pada repositori dan jalankan workflow **Build Animasi AI Studio APK** (atau push ke branch `main`).
5. Setelah proses berhasil, buka hasil run workflow, cari bagian **Artifacts**, lalu unduh `AnimasiAIStudio-debug-apk`.
6. Ekstrak ZIP artifact dan instal `app-debug.apk`. Android mungkin meminta izin instalasi dari sumber tersebut. Hanya instal APK dari repositori milikmu sendiri.

## Catatan
- Workflow membangun APK debug, bukan APK rilis Play Store.
- GitHub Actions menyediakan kuota gratis dengan batas dan ketentuan akun yang dapat berubah.
- Build memerlukan internet. Tidak perlu Android Studio atau komputer lokal.
- Untuk build lokal, proyek memakai Android Gradle Plugin 8.7.3, Gradle 8.9, JDK 17, dan Android SDK 35.
