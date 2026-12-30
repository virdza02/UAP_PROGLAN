# RasaKita - Food Order Manager

Aplikasi desktop Java Swing untuk mengelola pesanan makanan. Aplikasi ini menyediakan dashboard, daftar pesanan dengan pencarian dan pengurutan, form tambah/edit, serta riwayat aktivitas. Data disimpan lokal dalam CSV.

## Persyaratan

- JDK 17 atau lebih baru (kode menggunakan API `Stream.toList()`).
- Tidak memerlukan library eksternal.

## Menjalankan

Buka terminal pada folder proyek, lalu jalankan:

```powershell
javac -d out src/main/java/com/example/foodorder/FoodOrderApp.java
java -cp out com.example.foodorder.FoodOrderApp
```

File data dibuat otomatis pada folder `data/` di direktori kerja saat aplikasi dijalankan:

- `data/orders.csv` menyimpan pesanan aktif.
- `data/history.csv` menyimpan aktivitas tambah, ubah, dan hapus.

Simpan salinan cadangan kedua file tersebut jika data perlu dipindahkan ke komputer lain.

## Fitur

1. **Dashboard** menampilkan jumlah pesanan, nilai total pesanan aktif, dan jumlah aktivitas.
2. **Daftar pesanan** menampilkan data pesanan. Kolom dapat diurutkan dengan klik judul kolom dan kotak cari memfilter nama pelanggan atau makanan.
3. **Form pemesanan** memvalidasi kolom kosong, angka positif, dan overflow total sebelum menyimpan atau memperbarui data.
4. **Riwayat aktivitas** mencatat waktu serta ringkasan perubahan data.
5. Operasi tambah, baca, ubah, dan hapus langsung memperbarui file CSV.

## Struktur data

Pesanan berisi ID, pelanggan, makanan, harga satuan, jumlah, dan waktu perubahan terakhir. ID dibuat otomatis. Teks CSV dikutip dan tanda kutip di-escape agar koma dalam nama pelanggan/makanan tetap terbaca.

## Catatan

Pengujian manual dan review kode perlu dijalankan/ditinjau oleh anggota kelompok sebelum demo. Lihat `docs/REVIEW_DAN_PENGUJIAN.md` untuk skenario dan formulir pencatatan hasil.