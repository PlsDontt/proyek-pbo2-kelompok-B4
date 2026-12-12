# Aplikasi Pengelolaan Kos-kosan

Proyek kelompok mata kuliah Pemrograman Berbasis Objek 2 (TIF1508), Program Studi Teknik Informatika, UNISKA Banjarmasin. Kelompok B4, topik Pengelolaan Kos-kosan.

Aplikasi desktop untuk mencatat kamar, penghuni, penempatan penghuni, dan pembayaran sewa kos. Pengguna aplikasi adalah Pemilik Kos dan Petugas.

## Anggota Kelompok

| No | Nama | NPM |
|----|------|-----|
| 1 | M. Radu Al-malikar | 2410010095 |
| 2 | Luthfia Agustina | 2410010202 |
| 3 | Muhammad Zihni Syauqi | 2410010549 |

## Prasyarat

Pastikan perangkat sudah memiliki:
- JDK 21 atau lebih baru.
- Apache NetBeans.
- Maven.
- Laragon atau MySQL Server.
- HeidiSQL atau aplikasi pengelola database MySQL lainnya.

## Persiapan Database

1. Jalankan Laragon dan pastikan layanan MySQL sudah aktif.
2. Buka HeidiSQL, lalu hubungkan ke server MySQL.
3. Buka file SQL yang tersedia di repository pada lokasi `database/pbo2_koskosan.sql`.
4. Jalankan seluruh perintah SQL untuk membuat database `pbo2_koskosan` beserta tabel dan data awal.
5. Pastikan database `pbo2_koskosan` berhasil dibuat.

**Catatan:** Jika database sudah berisi data penting, periksa isi file SQL sebelum menjalankannya kembali karena skrip pembuatan database dapat menghapus database lama.

## Konfigurasi Koneksi Database

1. Buka folder utama repository.
2. Salin file `config.example.properties`.
3. Ubah nama salinannya menjadi `config.properties`.
4. Buka `config.properties`, lalu sesuaikan konfigurasi koneksi MySQL.

Contoh konfigurasi untuk MySQL lokal dengan akun root tanpa password:

```properties
db.url=jdbc:mysql://localhost:3306/pbo2_koskosan
db.user=root
db.password=
```

Jika MySQL menggunakan password, isi nilai `db.password` sesuai password MySQL yang digunakan.

**Penting:** File `config.properties` merupakan konfigurasi lokal dan tidak boleh diunggah ke GitHub. Gunakan `config.example.properties` sebagai contoh konfigurasi untuk anggota kelompok lainnya.

## Cara Menjalankan Aplikasi

### Dari Apache NetBeans

1. Buka Apache NetBeans.
2. Pilih **File → Open Project**.
3. Pilih folder repository proyek ini.
4. Pastikan MySQL sudah aktif dan konfigurasi `config.properties` sudah benar.
5. Klik kanan proyek, lalu pilih **Clean and Build**.
6. Klik kanan file `AplikasiKos.java`, lalu pilih **Run File**.

Aplikasi akan terbuka dan menampilkan halaman pengelolaan kos-kosan.

## Fitur Aplikasi

- Pengelolaan data kamar (tambah, tampil, ubah, dan hapus).
- Pengelolaan data penghuni (tambah, tampil, ubah, dan hapus).
- Pencarian data penghuni berdasarkan nama atau nomor HP.
- Validasi nomor HP agar tidak terdaftar lebih dari satu kali.
- Pengelolaan status kamar berdasarkan penempatan penghuni.
- Pengelolaan pembayaran sewa kos.

## Dokumentasi

- `docs/diagram/`: file diagram `.drawio` dan hasil ekspor PNG (use case, activity, dan class diagram).
