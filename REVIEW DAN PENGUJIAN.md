# Review Kode dan Pengujian Manual

Dokumen ini disiapkan untuk mencatat pengujian manual. Isi kolom hasil setelah skenario dijalankan pada aplikasi

## Skenario pengujian

| ID | Fitur | Langkah dan data uji | Hasil yang diharapkan | Hasil aktual / status |
|---|---|---|---|---|
| T01 | Tambah | Buat pesanan: Aisyah, Nasi Goreng, harga 25000, jumlah 2 | Baris muncul; total Rp50.000; aktivitas Tambah tercatat | Belum dijalankan |
| T02 | Validasi wajib | Kosongkan nama pelanggan lalu simpan | Pesan validasi muncul; tidak ada baris baru | Belum dijalankan |
| T03 | Validasi angka | Isi harga `abc` atau jumlah `0`, lalu simpan | Pesan validasi muncul; data tidak tersimpan | Belum dijalankan |
| T04 | Pencarian | Cari `Aisyah` atau `Nasi Goreng` | Tabel hanya menampilkan baris yang cocok | Belum dijalankan |
| T05 | Pengurutan | Klik judul kolom Harga dua kali | Baris terurut naik lalu turun | Belum dijalankan |
| T06 | Edit | Pilih pesanan T01, edit jumlah menjadi 3, lalu simpan | Jumlah menjadi 3, total Rp75.000, aktivitas Ubah tercatat | Belum dijalankan |
| T07 | Hapus | Pilih pesanan dan konfirmasi Hapus | Baris hilang, aktivitas Hapus tercatat | Belum dijalankan |
| T08 | Persistensi | Tutup dan buka aplikasi setelah membuat pesanan | Pesanan dan riwayat masih tampil | Belum dijalankan |
| T09 | CSV dengan koma | Simpan pelanggan `Dina, Putri`, tutup lalu buka kembali | Nama terbaca utuh sebagai satu nilai | Belum dijalankan |
| T10 | Pilihan batal | Pada dialog hapus, pilih Tidak | Pesanan tetap ada dan riwayat tidak bertambah | Belum dijalankan |

## Review kode awal

Sumber awal FoodOrderApp sudah memiliki GUI Swing serta form dan tabel dasar. Temuan yang ditangani dalam versi ini:

| Area | Temuan | Perbaikan pada versi ini |
|---|---|---|
| Penyimpanan | Data hanya ada di model tabel dan hilang ketika aplikasi ditutup | Menyimpan pesanan dan riwayat ke `data/orders.csv` dan `data/history.csv` |
| Navigasi | Hanya ada form dan daftar | Menambahkan dashboard dan riwayat sehingga tersedia empat layar |
| Temu data | Daftar belum memiliki pencarian | Menambahkan filter nama pelanggan/makanan |
| Pengurutan | Daftar belum bisa diurutkan | Menambahkan `TableRowSorter` pada tabel pesanan |
| Validasi | Validasi input perlu mencegah total overflow | Memeriksa angka positif serta `Math.multiplyExact` |
| Edit | Seleksi tabel perlu dikonversi saat sorter aktif | Menggunakan `convertRowIndexToModel` sebelum membaca ID |