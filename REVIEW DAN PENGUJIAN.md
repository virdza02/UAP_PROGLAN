# Review Kode dan Pengujian Manual

Dokumen ini menjadi lembar dokumentasi pengujian dan code review aplikasi RasaKita. Jalankan setiap skenario pada komputer kelompok, lalu ubah status dan isi hasil aktual berdasarkan hasil yang benar-benar diperoleh. Jangan menandai lulus sebelum pengujian dilakukan.

## A. Skenario pengujian manual

| ID | Fitur | Langkah dan data uji | Hasil yang diharapkan | Hasil aktual / status |
|---|---|---|---|---|
| T01 | Tambah pesanan | Tambahkan Aisyah, Nasi Goreng, harga 25000, jumlah 2 | Data tampil; total Rp50.000; riwayat Tambah tercatat | Belum diuji |
| T02 | Validasi kolom wajib | Kosongkan nama pelanggan lalu simpan | Pesan validasi tampil dan data tidak bertambah | Belum diuji |
| T03 | Validasi angka | Isi harga `abc`, lalu coba jumlah `0` | Pesan kesalahan tampil dan data tidak tersimpan | Belum diuji |
| T04 | Pencarian pelanggan | Cari `Aisyah` pada daftar pesanan | Hanya data yang cocok ditampilkan | Belum diuji |
| T05 | Pencarian makanan | Cari `Nasi Goreng` | Hanya pesanan yang cocok ditampilkan | Belum diuji |
| T06 | Sorting | Klik judul kolom Harga | Baris terurut; klik kembali untuk membalik urutan | Belum diuji |
| T07 | Edit pesanan | Ubah jumlah pesanan T01 menjadi 3 | Data berubah, total menjadi Rp75.000, riwayat Ubah tercatat | Belum diuji |
| T08 | Hapus pesanan | Pilih pesanan, klik Hapus, lalu konfirmasi | Data hilang dari daftar dan riwayat Hapus tercatat | Belum diuji |
| T09 | Batal hapus | Klik Hapus lalu pilih Tidak | Data tetap ada dan riwayat tidak bertambah | Belum diuji |
| T10 | Persistensi | Tambah data, tutup aplikasi, lalu buka kembali | Pesanan dan riwayat tetap tersedia | Belum diuji |
| T11 | CSV berisi koma | Gunakan nama pelanggan `Dina, Putri`, simpan lalu buka ulang | Nama terbaca utuh sebagai satu kolom | Belum diuji |
| T12 | Input overflow | Masukkan harga/jumlah yang hasil kalinya melampaui kapasitas integer | Aplikasi menolak input dan menampilkan pesan kesalahan | Belum diuji |

## B. Review kode

| Komponen | Bagian yang ditinjau | Hasil review / catatan |
|---|---|---|
| `OrderService.java` | Operasi tambah, baca, ubah, hapus, validasi, dan pencatatan riwayat | Memusatkan logika bisnis; memvalidasi teks kosong, panjang teks, angka positif, dan overflow perkalian. |
| `CsvManager.java` | Pembuatan folder, simpan/muat CSV, escaping dan parsing tanda kutip | Menggunakan UTF-8 serta menangani koma dan tanda kutip pada nilai teks. Baris yang tidak valid dilewati saat pemuatan. |
| `FoodOrderApp.java` | Navigasi empat halaman, form, tabel, pencarian, sorting, dan dialog | Menggunakan Swing; pemilihan baris tabel dikonversi ke indeks model agar tetap benar saat sorting/filter aktif. |
| `Order.java` dan `History.java` | Representasi data | Memisahkan objek pesanan dan catatan aktivitas dari tampilan GUI. |

## C. Temuan dan tindak lanjut

1. README awal memiliki instruksi kompilasi dan package yang tidak sesuai dengan struktur kode proyek. Dokumentasi diperbarui agar sesuai dengan package `com.example.moduluap` dan cara menjalankan aplikasi Swing.
2. Konfigurasi module awal masih meminta JavaFX, padahal antarmuka aplikasi menggunakan Java Swing. `module-info.java` disederhanakan agar hanya membutuhkan `java.desktop`.
3. Skenario pengujian pada tabel masih berstatus **Belum diuji**. Anggota kelompok harus menjalankan skenario dan mengisi hasil aktual.
4. Periksa kembali data CSV sebelum demo. Gunakan data contoh dan jangan mengunggah data pelanggan pribadi ke repository publik.

## D. Ringkasan hasil pengujian

- Jumlah skenario: 12
- Lulus: [isi setelah pengujian]
- Gagal: [isi setelah pengujian]
- Belum diuji: 12 (sebelum pelaksanaan pengujian)

## E. Catatan code review kelompok

- Reviewer 1: [Nama]
- Reviewer 2: [Nama]
- Tanggal review: [Tanggal]
- Perbaikan lanjutan: [Isi jika ada]
