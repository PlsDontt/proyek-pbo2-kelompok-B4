| Bagian | Isi |
| ------ | --- |
| Nama use case | Login |
| Aktor | Pemilik Kos, Petugas |
| Prasyarat | Aplikasi terpasang dan database MySQL berjalan. Akun pengguna sudah terdaftar, dengan kata sandi tersimpan dalam bentuk hash. |
| Alur utama | 1. Aktor membuka aplikasi. <br> 2. Sistem menampilkan halaman login yang berisi kolom username dan kata sandi. <br> 3. Aktor mengisi username dan kata sandi, lalu menekan tombol **Masuk**. <br> 4. Sistem memeriksa bahwa kedua kolom sudah terisi. <br> 5. Sistem mencocokkan username dan hash kata sandi dengan data akun di database. <br> 6. Sistem menentukan peran pengguna (Pemilik kos atau Petugas) dan mengatur hitungan percobaan gagal kembali ke 0. <br> 7. Sistem menampilkan menu utama sesuai peran. Pemilik Kos melihat seluruh menu. Petugas tidak melihat menu kelola data kamar dan laporan pendapatan. |
| Alur alternatif | **4a. Kolom username atau kata sandi masih kosong** <br> 1. Sistem menampilkan pesan: “Username dan kata sandi wajib diisi. Lengkapi kedua kolom, lalu tekan masuk.” <br> 2. Hitungan percobaan gagal tidak bertambah. Alur kembali ke langkah 3. <br> **5a. Kata sandi salah atau username tidak ditemukan** <br> 1. Sistem menambah hitungan percobaan gagal berturut-turut. <br> 2. Sistem menampilkan pesan: “Username atau kata sandi salah. Periksa kembali huruf besar dan kecilnya, lalu coba lagi (percobaan gagal ke-N dari 3).” <br> 3. Alur kembali ke langkah 3. <br> **5b. Percobaan gagal mencapai batas (3 kali berturut-turut)** <br> 1. Sistem menampilkan pesan: “Login gagal 3 kali berturut-turut. Aplikasi akan ditutup. Buka kembali aplikasi untuk mencoba lagi.” <br> 2. Sistem menutup aplikasi. Use case berakhir tanpa login. |
| Hasil akhir | **Berhasil:** Aktor sudah masuk dan melihat menu utama sesuai perannya. <br> **Gagal:** Aktor tetap belum masuk. Setelah 3 kali gagal berturut-turut, aplikasi tertutup. |



| Bagian | Isi |
| ------ | --- |
| Nama use case | Mengelola Data Kamar |
| Aktor | Pemilik Kos |
| Prasyarat | Aktor sudah login sebagai Pemilik Kos |
| Alur utama | 1. Aktor memilik menu **Kelola Data Kamar**. <br> 2. Sistem menampilkan daftar kamar (nomor, tipe, tarif per bulan, status) beserta kolom cari dan tombol Tambah, Ubah, dan Hapus. <br> 3. Aktor menekan tombol **Tambah**. <br> 4. Sistem menampilkan form kamar (nomor kamar, tipe standar atau AC, tarif per bulan). <br> 5. Aktor mengisi form, lalu menekan tombol **Simpan**. <br> 6. Sistem memeriksa bahwa semua isian valid dan nomor kamar belum dipakai. <br> 7. Sistem menyimpan data kamar dengan status awal kosong. <br> 8. Sistem menampilkan pesan bahwa kamar berhasil ditambahkan dan memperbarui daftar kamar. |
| Alur alternatif | **2a. Aktor mencari kamar** <br> 1. Aktor mengisi nomor atau tipe kamar pada kolom cari. <br> 2. Sistem menampilkan kamar cocok beserta statusnya (kosong atau terisi). <br> 3. Jika tidak ada yang cocok, sistem menampilkan pesan "Kamar tidak ditemukan. Periksa nomor atau tipe yang dicari, lalu coba lagi." <br> 4. Alur kembali ke langkah 2. <br> **3a. Aktor mengubah data kamar** <br> 1. Aktor memilih satu kamar dari daftar, lalu menekan tombol **Ubah**. <br> 2. Sistem menampilkan form yang sudah terisi data kamar tersebut. <br> 3. Aktor mengubah data (nomor, tipe, atau tarif), lalu menekan tombol **Simpan**. <br> 4. Alur dilanjutkan ke langkah 6. <br> **3b. Aktor menghapus data kamar** <br> 1. Aktor memilih satu kaamr dari daftar, lalu menekan tombol **Hapus**. <br> 2. Sistem menampilkan dialog konfirmasi "Hapus kamar [nomor kamar]? Data yang dihapus tidak dapat dikembalikan." <br> 3. Aktor menekan tombol **Ya**. <br> 4. Sistem memeriksa bahwa kamar berstatus Kosong, lalu meenghapus data kamar. <br> 5. Sistem menampilkan pesan bahwa kamar berhasil dihapus. Alur kembali ke langkah 2. <br> **3c. Aktor membatalkan penghapusan** <br> 1. Pada dialog konfirmasi, aktor menekan tombol **Tidak**. <br> 2. Tidak ada data yang berubah. Alur kembali ke langkah 2. <br> **3d. Kamar yang akan dihapus sedang ditempati** <br> 1. Sistem menolak penghapusan dan menampilkan pesan "Kamar [nomor kamar] sedang ditempati. Hapud data penghuninya lebih dulu (kamar otomatis kembali kosong), lalu hapus kamar ini." <br> 2. Tidak ada data yang berubah. Alur kembali ke langkah 2. <br> **6a. Isian kosong atau tidak valid** <br> 1. Sistem menampilkan pesan "Nomor kamar, tipe, dan tarif wajib diisi, tarif harus berisi berupa angka lebih dari 0. Perbaiki isian tersebut, lalu tekan Simpan lagi." <br> 2. Alur kembali ke langkah 5. <br> **6b. Nomor kamar sudah dipakai** <br> 1. Sistem menampilkan pesan "Nomor kamar [nomor kamar] sudah ada. Gunakan nomor kamar yang lain." <br> 2. Alur kembali ke langkah 5. |
| Hasil akhir | **Berhasil:** Data kamar berhasil ditambahkan, diubah, atau dihapus, dan daftar kamar menampilkan data terbaru. <br>  **Gagal:** Tidak ada perubahan pada data kamar. |



| Bagian | Isi |
| ------ | --- |
| Nama use case | Mengelola Data Penghuni |
| Aktor | Pemilik Kos, Petugas |
| Prasyarat | Aktor sudah login. |
| Alur utama | 1. Aktor memilih menu **Kelola Data Penghuni**. <br> 2. Sistem menampilkan daftar penghuni (nama, nomor HP, asal, tanggal masuk, kamar) beserta kolom cari dan tombol Tambah, Ubah, dan Hapus. <br> 3. Aktor menekan tombol **Tambah**. <br> 4. Sistem menampilkan form penghuni (nama, nomor HP, asal, tanggal masuk). <br> 5. Aktor mengisi form, lalu menekan tombol **Simpan**. <br> 6. Sistem memeriksa bahwa semua isian **Simpan**. <7. Sistem menyimpan data penghuni. Kolom kamar masih kosong karena penempatan dilakukan lewat use case Menempatkan Penghuni. <br> 8. Sistem menampilkan pesan bahwa penghuni berhasil ditambahkan dan memperbarui daftar penghuni. |
| Alur alternatif | **2a. Aktor mencari penghuni** <br> 1. Aktor mengisi nama atau nomor HP pada kolom cari. <br> 2. Sistem menampilkan penghuni yang cocok. <br> 3. Jika tidak ada yang cocok, sistem menampilkan pesan "Penghuni tidak ditemukan. Periksa nama atau nomor HP yang dicari, lalu coba lagi." <br> 4. Alur kembali ke langkah 2. <br> **3a. Aktor mengubah data penghuni** <br> 1. Aktor memilih satu penghuni dari daftar, lalu menekan tombol **Ubah**. <br> 2. Sistem menampilkan form yang sudah terisi data penghuni tersebut. <br> 3. Aktor mengubah data, lalu menekan tombol **Simpan**. <br> 4. Alur dilanjutkan ke langkah 6. <br> **3b**. Aktor menghapus data penghuni <br> 1. Aktor memilih satu penghuni dari daftar, lalu menekan tombol **Hapus**. <br> 2. Sistem menampilkan dialog konfirmasi "Hapus penghuni [nama penghuni]? Data yang dihapus tidak dapat dikembalikan." <br> 3. Aktor menekan tombol **Ya**. <br> 4. Sistem menghapus data penghuni. Jika penghuni sedang menempati kamar, sistem mengubah status kamar itu menjadi kosong. <br> 5. Sistem menampilkan pesan bahwa penghuni berhasil dihapus. Alur kembali ke langkah 2. <br> **3c**. Aktor membatalkan penghapusan <br> 1. Pada dialog konfirmasi, aktor menekan tombol **Tidak**. <br> 2. Tidak ada data yang berubah. Alur kembali ke langkah 2. <br> **6a. Isian kosong atau tidak valid** <br> 1. Sistem menampilkan pesan "Nama, nomor HP, asal, tanggal masuk wajib diisi, dan nomor HP hanya boleh berisi angka. Perbaiki isian tersebut, lalu tekan Simpan lagi." <br> 2. Alur kembali ke langkah 5. |
| Hasil akhir | **Berhasil:** Data penghuni berhasil ditambahkan, diubah, atau dihapus, dan daftar penghuni menampilkan data terbaru. Jika penghuni yang dihapus menempati kamar, status kamar kembali kosong. <br> **Gagal:** Tidak ada perubaha pada data penghuni maupun status kamar. |



| Bagian | Isi |
| ------ | --- |
| Nama use case | Menempatkan Penghuni |
| Aktor | Pemilik Kos, Petugas |
| Prasyarat | Aktor sudah login |
| Alur utama | 1. Aktor memilih menu **Penempatan Penghuni**. <br> 2. Sistem menampilkan form penempatan yang berisi pencarian penghuni dan daftar kamar berstatus kosong. <br> 3. Aktor mencari penghuni berdasarkan nama atau nomor HP, lalu memilih penghuni yang akan ditempatkan. <br> 4. Sistem menampilkan data penghuni yang dipilih (nama, nomor HP, asal, tanggal masuk). <br> 5. Aktor memilih satu kamar dari daftar kamar berstatus kosong. <br> 6. Sistem menampilkan data kamar yang dipilih (nomor, tipe, tarif per bulan). <br> 7. Aktor menekan tombol **Tempatkan**. <br> 8. Sistem memeriksa bahwa penghuni belum menempati kamar lain dan kamar yang dipilih masih berstatus kosong. <br> 9. Sistem menyimpan kamar yang dipilih pada kolom kamar di data penghuni. <br> 10. Sistem mengubah status kamar menjadi terisi. <br> 11. Sistem menampilkan pesan bahwa penempatan berhasil. |
| Alur alternatif | **2a. Tidak ada kamar berstatus kosong** <br> 1. Sistem menampilkan pesan: “Semua kamar sedang terisi. Penempatan dapat dilakukan setelah ada kamar yang kosong.” <br> 2. Use case berakhir tanpa perubahan data. <br> **3a. Data penghuni belum terdaftar** <br> 1.	Pencarian tidak menemukan penghuni. Sistem menampilkan pesan: “Penghuni tidak ditemukan. Daftarkan dahulu lewat menu Kelola Data Penghuni, lalu mulai penempatan lagi.” <br> 2.	Use case berakhir. Aktor dapat mendaftarkan penghuni lewat menu Kelola Data Penghuni, lalu memulai penempatan lagi. <br> **8a. Kamar yang dipilih tidak berstatus kosong** <br> 1. (Msialnya kamar sudah ditempati lewat penempatan lain sejak daftar dimuat.) Sistem menampilkan pesan: “Kamar yang dipilih sudah terisi. Pilih kamar lain yang berstatus kosong.” <br> 2.	Sistem memuat ulang daftar kamar kosong. Alur kembali ke langkah 5. <br> **8b. Penghuni sudah menempati kamar lain** <br> 1. Sistem menolak penempatan dan menampilkan pesan: “Penghuni ini sudah menempati kamar [nomor kamar]. Satu penghuni hanya dapat menempati satu kamar. Pilih penghuni lain yang belum menempati kamar.” <br> 2. Tidak ada data yang berubah. Use case berakhir. |
| Hasil akhir | **Berhasil:** Kolom kamar pada data penghuni terisi dan status kamar berubah menjadi Terisi. <br> **Gagal:** Tidak ada perubahan pada data penghuni maupun status kamar. |



| bagian | Isi |
| ------ | --- |
| Nama use case | Mencatat Pembayaran Sewa (include Memeriksa Tagihan) |
| Aktor | Pemilik Kos, Petugas |
| Prasyarat | Aktor sudah login. Data penghuni sudah ada |
| Alur utama | 1. Aktor memilih menu **Pembayaran Sewa**. <br> 2. Sistem menampilkan form pembayaran sewa. <br> 3. Aktor memilih penghuni yang membayar. <br> 4. Sistem menampilkan kamar yang ditempati penghuni dan tarif per bulannya. <br> 5. Aktor memilih bulan tagihan dan mengisi tanggal bayar, lalu menekan tombol **Periksa Tagihan**. <br> 6. Sistem menjalankan **Memeriksa Tagihan** (include) memastikan bulan tagihan itu belum pernah dibayar oleh penghuni tersebut. <br> 7. Sistem menghitung jumlah yang harus dibayar. Karena tanggal bayar tidak melewati tanggal 10 pada bulan tagihan, jumlahnya sama dengan tarif kamar dan status pembayaran ditetapkan **Tepat Waktu**. <br> 8. Sistem menampilkan rincian pembayaran (penghuni, kamar, bulan tagihan, tanggal bayar, jumlah, status). <br> 9. Aktor memeriksa rincian, lalu menekan tombol **Simpan**. <br> 10. Sistem menyimpan data pembayaran ke database. <br> 11. Sistem menampilkan pesan bahwa pembayaran berhasil dicatat. |
| Alur alternatif | **4a. Penghuni belum menempati kamar** <br> 1. Sistem menolak pembayaran dan menampilkan pesan: “Penghuni ini belum menempati kamar. Tempatkan penghuni lebih dulu lewat menu Penempatan Penghuni, lalu catat pembayarannya. <br> 2. Tidak ada data yang tersimpan. Use case berakhir. <br> **5a. Bulan tagihan atau tanggal bayar kosong atau tidak valid** <br> 1. Isian dianggap tidak valid jika salah satu kolom kosong, tanggal bayar setelah hari ini, atau bulan tagihan sebelum bulan tanggal masuk penghuni. <br> 2. Sistem menampilkan pesan: “Bulan tagihan dan tanggal bayar harus diisi dengan benar. Tanggal bayar tidak boleh setelah hari ini, dan bulan tagihan tidak boleh sebelum bulan penghuni mulai masuk. Perbaiki isian tersebut, lalu tekan Periksa Tagihan lagi.” <br> 3. Alur kembali ke langkah 5. <br> **6a. Bulan tagihan sudah dibayar** <br> 1. Sistem menolak pembayaran dan menampilkan pesan: “Tagihan bulan [bulan tagihan] untuk penghuni ini sudah dibayar. Pilih bulnan tagihan yang lain.” <br> 2. Alur kembali ke langkah 5. <br> **7a. Dibayar setelah tanggal 10 (terlambat)** <br> 1. Sistem menambahkan denda Rp10.000 pada tarif kamar. Jumlah yang harus dibayar menjaddi tarif ditambah Rp10.000, dan status pembayaran ditetapkan **Terlambat**. <br> 2. Alur dilanjutkan ke langkah 8. |
| Hasil akhir | **Berhasil:** Data pembayaran (penghuni, kamar, bulan tagihan, tanggal bayar, jumlah, status) tersimpan. Status tepat waktu bila dibayar sampai tanggal 10, atau Terlambat dengan denda Rp10.000 bila dibayar setelahnya. <br> **Gagal:** Tidak ada data pembayaran yang tersimpan. |



| Bagian | Isi |
| ------ | --- |
| Nama use case | Memeriksa Tagihan (di include oleh Mencatat Pembayaran Sewa) |
| Aktor | Pemilik kos, Petugas (Mencatat Pembayaran Sewa)
| Prasyarat | Use cae Mencatat Pembayaran Sewa sedang berjalan, penghuni, bulan tagihan , serta tanggal bayar sudah terisi dengan valid. |
| Alur utama | 1. Sistem menerima penghuni dan bulan tagihan dari use case mencatat Pembayaran Sewa. <br> 2. Sistem mencari data pembayaran milik penghuni itu untuk bulan tagihan tersebut. <br> 3. Sistem tidak menemukan pembayaran, sehingga menetapkan bahwa tagihan bulan itu belum dibayar. <br> 4. Sistem mengembalikan hasil "belum dibayar" ke Mencatat Pembayaran Sewa, yang kemudian melanjutkan ke penghitungan jumlah. |
| alur alternatif | **3a. Pembayaran untuk bulan tagihan itu sudah ada** <br> 1. Sistem menetapkan bahwa tagihan bulan itu sudah dibayar. <br> 2. Sistem mengembalikan hasil "sudah dibayar" ke Mnecatat Pembayaran Sewa, yang menolak pembayaran dengan pesan "Tagihan bulan [bulan tagihan] untuk penghuni ini sudah dibayar. Pilih bulan tagihan yang lain." |
| Hasil akhir | **Berhasil:** Tagihan terbukti belum dibayar, sehingga pembayaran dapat dilakukan. <br> **Gagal:** Tagihan sudah dibayar, sehingga pembayaran ditolak dan tidak ada data yang disimpan. |



| Bagian | Isi |
| ------ | --- |
| Nama use case |  Melihat Laporan Pmebayaran |
| Aktor | Pemilik Kos, Petugas |
| Prasyarat | Aktor sudah login. |
| Alur utama | 1. Aktor memilih menu **Laporan Pembayaran**. <br> 2. Sistem menampilkan form penyaringan berisi rentang tanggl (dari dan sampai) dan status (Semua, Tepat Waktu, atau Terlambat). <br> 3. Aktor mengisi rentang tanggal dan memilih status, lalu menekan tombol **Tampilkan**. <br> 4. Sistem memeriksa bahwa rentang tanggal valid. <br> 5. Sistem menggabungkan data pembayaran, penghuni, dan kamar, lalu menyaringnya sesuai rentang tanggal dan status yang dipilih. <br> 6. Sistem menampilkan tabel laporan (tanggal bayar, penghuni, kamar, bulan tagihan, jumlah, status) beserta tombol **Ekspor CSV** dan **Cetak**. |
| Alur alternatif | **4a. Rentang tanggal kosong atau tidak valid** <br> 1. Sistem menampilkan pesan "Rentang tanggal tidak valid. Isi tanggal awal dan tanggal akhir, dan pastikan tanggal akhir tidak sebelum tanggal awal." <br> 2. Alur kembali ke langkah 3. <br> **5a. Tidak ada pembayaran yang sesuai** 1. Sistem menampilkan pesan "Tidak ada pembayaran pada rentang tanggal dan status yang dipilih. Ubah rentang tanggl atau status, lalu tampilkan lagi." <br> 2. Alur kembali ke langkah 3. <br> **6a. Aktor mengekspor laporan (extend)** <br> 1. Aktor menekan tombol **Ekspor CSV**. <br> 2. Sistem menjalankan use case Mengekspor Laporan, lalu kembali menampilkan laporan. <br> **6b. Aktor mencetak laporan (extend)** <br> 1. Aktor menekan tombol **Cetak**. <br> 2. Sistem menjalankan use case Mencetak Laporan, lalu kembali menampilkan laporan. |
| Hasil akhir | **Berhail:** Laporan pembayaran tampil sesuai rentang tanggal dan status yang dipilih. <br> **Gagal:** Laporan tidak ditampilkan karena rentang tanggal tidak valid atau tidak ada data yang sesuai. |



| Bagian | Isi |
| ------ | --- |
| Nama use case | Mengekspor Laporan (Extend dari Melihat Laporan Pembayaran) |
| Aktor | Pemilik Kos, Petugas |
| Prasyarat | Aktor sudah login. Laporan pembayaran sedang ditampilkan dan berisi data. |
| Alur utama | 1. Aktor menekan tombol **Ekspor CSV** pada laporan pembayaran yang sedang ditampilkan. <br> 2. Sistem menampilkan dialog simpan file dengan nama awal laporan-pembayaran.csv. <br> 3. Aktor memilih lokasi nama file, lalu menekan tombol **Simpan**. <br> 4. Sistem menulis semua baris laporan yang sedang ditampilkan, langkap dengan judul kolom, ke file CSV. <br> 5. Sistem menampilkan pesan "Laporan berhasil diekspor ke [lokasi file]." |
| Alur alternatif | **3a. Aktor membatalkan penyimpanan** <br> 1. Aktor menekan tombol **Batal** pada dialog simpan. <br> 2. Tidak ada file yang dibuat. Use case berakhir dan laporan tetap ditampilkan. <br> **4a. File tidak dapat disimpan** <br> 1. Sistem menampilkan pesan "File tidak dapat disimpan. Tutup file dengan nama yang sama jika sedang dibuka. atau pilih lokasi lain, lalu coba lagi." <br> 2. Alur kembali ke langkah 3. |
| Hasil akhir | **Berhasil:** File CSV berisi laporan pembayaran tersimpan di lokasis yang dipilih. <br> **Gagal:** Tidak ada file CSV yang dibuat. |



| Bagian | Isi |
| ------ | --- |
| Nama use case | Mencetak Laporan (extend dari Melihat Laporan Pembayaran) |
| Aktor | Pemilik Kos, Petugas |
| Prasyarat | Aktor sudah login. Laporan pembayaran sedang ditampilkan dan berisi data. |
| Alur utama | 1. Aktor menekan tombol **Cetak** pada laporan pembayaran yang sedang ditampilkan. <br> 2. Sistem menampilkan pratinjau cetak berisi laporan yang sedang ditampilkan. <br> 3. Aktor memilih printer, lalu menekan tombol **Cetak** pada pratinjau. <br> 4. Sistem mengirim laporan ke printer. <br> 5. Sistem menampilkan pesan "Laporan dikirim ke printer." |
| Alur alternatif | **3a. Aktor membatalkan pencetakan** <br> 1. Aktor menekan tombol **Batal** pada pratinjau. <br> 2. Tidak ada yang dicetak. Use case berakhir dan laporan tetap ditampilkan. <br> **4a. Printer tidak tersedia** <br> 1. Sistem menampilkan pesan "Printer tidak ditemukan. Pastikan printer menyala dan terhubung, lalu coba cetak lagi." <br> 2. Alur kembali ke langkah 3. |
| Hasil akhir | **Berhasil:** Laporan pembayaran terkirim ke printer dan tercetak. <br> **Gagal:** Tidak ada laporan yan dicetak. |



| Bagian | Isi |
| ------ | --- |
| Nama use case | Melihat Laporan Pendapatan |
| Aktor | Pemilik Kos |
| Prasyarat | Aktor sudah login sebagai Pemilik Kos. |
| Alur utama | 1. Aktor memilih menu **Laporan Pendapatan**. <br> 2. Sistem mengelompokkan data pembayaran per bulan, lalu menghitung jumlah pembayaran dan total pendapatan (termasuk denda) setiap bulan. <br> 3. Sistem menampilkan tabel laporan (bulan, jumlah pembayaran, total pendapatan). |
| Alur alternatif | **1a. Aktor adalah petugas** <br> 1. Menu Laporan Pendapatan tidak ditampilkan untuk Petugas, karena fitur ini hanya untuk Pemilik Kos. <br> 2. Use case tidak dapat dijalankan. <br> **2a. Belum ada pembayaran yang tercatat** <br> 1. Sistem menampilkan pesan "Belum ada pembayaran yang tercatat, sehingga laporan pendapatan masih kosong. Catat pembayaran lebih dulu lewat menu Pembayaran Sewa." <br> 2. Use case berakhir tanpa menampilkan tabel. |
| Hasil akhir | **Berhasil:** Laporan pendapatan per bulan tampil dengan jumlah pembayaran dan total pendapatan. <br> **Gagal:** Laporan tidak ditampilkan karena belum ada pembayaran atau aktor bukan Pemilik Kos. |   