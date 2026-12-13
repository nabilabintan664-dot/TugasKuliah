# Daftar Tugas Kuliah

Aplikasi Android untuk mencatat tugas kuliah. Data tetap tersimpan setelah aplikasi ditutup.

## Fitur
- Tambah, ubah, dan hapus tugas
- Menandai tugas selesai
- Menampilkan tugas yang belum selesai dan jumlahnya
- Menyimpan nama mahasiswa dan pilihan filter

## Cara Menjalankan
1. Clone repository ini.
2. Buka di Android Studio dan tunggu Gradle Sync selesai.
3. Sambungkan HP atau emulator, lalu klik Run.

## Alur Data
UI mengirim event → ViewModel → Repository → Room / DataStore → Flow → UiState → UI

## Penyimpanan
- **Room**: daftar tugas, karena berupa banyak baris yang bisa ditambah, diubah, dan dihapus.
- **DataStore**: nama mahasiswa dan saklar filter, karena hanya pengaturan kecil.
