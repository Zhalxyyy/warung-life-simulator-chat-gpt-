# Warung Auto Bot (Android prototype)

Prototype aplikasi Android dengan floating bubble, panel Start/Stop, dan AccessibilityService untuk membaca teks UI yang diekspos oleh aplikasi/game.

## Fitur yang sudah ada
- Floating bubble dan panel kontrol.
- Start/Stop bot.
- AccessibilityService mengumpulkan teks dan content description yang tersedia dari layar aktif.
- Log deteksi sederhana untuk teks `PESANAN`.
- Tidak ada fitur stok/inventory.
- GitHub Actions untuk membangun APK debug.

## Batasan penting
Video referensi memperlihatkan bot PC yang kemungkinan membaca tampilan game dan melakukan klik berdasarkan posisi visual. Game dapat menggambar UI sebagai kanvas/engine khusus sehingga teks dan tombolnya tidak selalu tersedia melalui Android Accessibility. Pada kondisi itu, prototype ini hanya dapat menampilkan overlay dan belum bisa membaca pesanan atau mengklik item. Diperlukan pengujian di perangkat dan modul tangkapan layar/OCR berbasis MediaProjection, dengan izin sistem yang diminta secara jelas. Jangan gunakan untuk melewati anti-cheat atau mekanisme keamanan game.

## Build lewat GitHub dari HP
1. Buat repository baru, misalnya `warung-auto-bot`.
2. Upload seluruh isi folder proyek ini ke root repository (bukan folder pembungkus `WarungAutoBot`).
3. Buka tab **Actions** dan jalankan workflow **Build Android APK** (atau push ke branch main/master).
4. Setelah selesai, buka hasil workflow dan unduh artifact `WarungAutoBot-debug`.
5. Ekstrak ZIP artifact lalu instal APK di perangkat Android. Android mungkin meminta izin instalasi dari sumber yang dipilih.

## Izin yang diperlukan
- Accessibility: diaktifkan manual oleh pengguna melalui Settings.
- Display over other apps: diminta oleh aplikasi saat tombol floating ditekan.

Versi: 0.1.0 — prototype awal, belum menjanjikan auto-fulfillment penuh.
