# Praktikum 8 – Katalog Film

## Identitas Mahasiswa

- Nama: Nur Aiynun Mirsan
- NIM: 241088
- Program Studi: Sistem Informasi
- Mata Kuliah: Pemrograman Android
- Praktikum: 08

## Deskripsi Project

Praktikum 8 merupakan pengembangan aplikasi Android Katalog Film menggunakan bahasa pemrograman Kotlin. Aplikasi ini memanfaatkan REST API untuk mengambil dan menampilkan informasi film.

Pengembangan aplikasi menerapkan arsitektur **Model-View-ViewModel (MVVM)**, StateFlow, dan Kotlin Coroutines untuk mengelola data serta perubahan status tampilan aplikasi.

## Tujuan Praktikum

1. Memahami penerapan arsitektur MVVM pada aplikasi Android.
2. Mengimplementasikan ViewModel dan StateFlow.
3. Menggunakan Retrofit untuk mengakses REST API.
4. Menerapkan fitur pencarian film berdasarkan judul.
5. Mempertahankan state aplikasi ketika terjadi rotasi layar.
6. Mengelola kondisi Loading, Success, dan Error.

## Teknologi yang Digunakan

- Kotlin
- Android Studio
- MVVM Architecture
- StateFlow
- ViewModel
- Kotlin Coroutines
- Retrofit
- Gson
- OkHttp
- Coil 3
- REST API

## Fitur Aplikasi

1. **Login Member:** pengguna dapat masuk menggunakan akun yang terdaftar.
2. **Register Member:** pengguna dapat membuat akun baru.
3. **Katalog Film:** menampilkan daftar film dari REST API.
4. **Pencarian Film:** mencari film berdasarkan kata kunci.
5. **Detail Film:** menampilkan informasi detail film, termasuk poster, tahun, rating, kategori, tagline, dan sinopsis.
6. **Loading State:** menampilkan indikator ketika aplikasi mengambil data.
7. **Error Handling:** menampilkan pesan kesalahan ketika terjadi kegagalan koneksi atau permintaan API.
8. **State Management:** mempertahankan data melalui ViewModel ketika terjadi rotasi layar.
9. **Logout:** mengakhiri sesi pengguna.

## Arsitektur MVVM

Project ini menggunakan tiga bagian utama:

- **Model:** mengelola struktur data film dan respons API.
- **View:** menampilkan antarmuka aplikasi kepada pengguna.
- **ViewModel:** mengelola state dan menghubungkan View dengan Repository.

Repository digunakan sebagai perantara antara ViewModel dan sumber data API.

## Pengelolaan State

Aplikasi menggunakan StateFlow dengan tiga kondisi utama:

- **Loading:** proses pengambilan data sedang berlangsung.
- **Success:** data berhasil diterima dan ditampilkan.
- **Error:** terjadi kesalahan saat mengambil data.

## Pengujian Aplikasi

Pengujian dilakukan melalui beberapa skenario:

1. Pengujian login dan registrasi member.
2. Pengujian tampilan katalog film.
3. Pengujian pencarian film menggunakan kata kunci `spider`.
4. Pengujian katalog ketika kolom pencarian kosong.
5. Pengujian rotasi emulator untuk memastikan tidak terjadi permintaan API baru.
6. Pengujian ProgressBar dan penonaktifan tombol ketika Loading.
7. Pengujian penanganan Error menggunakan mode pesawat.
8. Pengujian endpoint API menggunakan Postman.

## Dokumentasi Screenshot

Screenshot hasil implementasi dan pengujian aplikasi tersedia pada folder `screenshot/`.

Dokumentasi meliputi:

- Halaman Login.
- Halaman Register.
- Halaman Katalog Film.
- Hasil Pencarian Film.
- Halaman Detail Film.
- Pengujian Logcat setelah rotasi.
- Pengujian API menggunakan Postman.
- Tampilan Loading.
- Tampilan Error.

## Cara Menjalankan Project

1. Clone atau download repository GitHub.
2. Buka project menggunakan Android Studio.
3. Pastikan konfigurasi Android SDK dan Gradle tersedia.
4. Siapkan service token API secara lokal sesuai konfigurasi project.
5. Lakukan Gradle Sync.
6. Jalankan aplikasi menggunakan emulator atau perangkat Android.

## Kesimpulan

Melalui praktikum ini, dilakukan implementasi arsitektur MVVM, StateFlow, ViewModel, Repository, dan Retrofit pada aplikasi Android Katalog Film. Aplikasi dikembangkan untuk menampilkan katalog film, melakukan pencarian, menampilkan detail film, serta menangani berbagai kondisi proses pengambilan data dari REST API.