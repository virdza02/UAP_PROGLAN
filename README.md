# RasaKita - Food Order Manager

Aplikasi desktop untuk mengelola pesanan makanan menggunakan **Java Swing**. Proyek ini dibuat sebagai implementasi materi Pemrograman Lanjut: GUI, CRUD, pencarian, sorting, File Handling, exception handling, dan version control Git.

## Teknologi dan kebutuhan

- Java JDK 17 atau lebih baru.
- Java Swing (termasuk dalam JDK; tidak perlu instalasi library GUI tambahan).
- Git dan GitHub untuk version control.
- Penyimpanan lokal menggunakan file CSV.

## Fitur aplikasi

1. **Dashboard** — ringkasan jumlah pesanan, nilai pesanan, dan aktivitas.
2. **Daftar Pesanan** — menampilkan pesanan, pencarian berdasarkan nama pelanggan/makanan, serta sorting dengan klik judul kolom.
3. **Form Pesanan** — tambah dan edit pesanan dengan validasi nama, harga, dan jumlah.
4. **Hapus Pesanan** — menghapus data setelah konfirmasi.
5. **Riwayat Aktivitas** — mencatat aktivitas tambah, ubah, dan hapus.
6. **File Handling CSV** — menyimpan dan membaca data dari `data/orders.csv` dan `data/history.csv`.

## Cara menjalankan di IntelliJ IDEA

1. Ekstrak folder proyek.
2. Buka IntelliJ IDEA, pilih **Open**, lalu pilih folder `ModulUAP`.
3. Pastikan Project SDK menggunakan JDK 17 atau lebih baru.
4. Buka `src/main/java/com/example/moduluap/FoodOrderApp.java`.
5. Klik ikon **Run** pada method `main()`.

## Cara menjalankan melalui Terminal

Jalankan perintah berikut dari folder utama proyek:

```bash
mkdir -p out
javac -d out src/main/java/com/example/moduluap/model/*.java src/main/java/com/example/moduluap/util/CsvManager.java src/main/java/com/example/moduluap/service/OrderService.java src/main/java/com/example/moduluap/FoodOrderApp.java
java -cp out com.example.moduluap.FoodOrderApp
```

Folder `data/` akan digunakan untuk menyimpan file CSV. Jika file belum tersedia, aplikasi memulai dengan data kosong dan file dibuat ketika data pertama kali disimpan.

## Struktur folder

```text
ModulUAP/
├── data/
│   ├── orders.csv
│   └── history.csv
├── src/main/java/com/example/moduluap/
│   ├── FoodOrderApp.java
│   ├── model/
│   │   ├── Order.java
│   │   └── History.java
│   ├── service/
│   │   └── OrderService.java
│   └── util/
│       └── CsvManager.java
├── README.md
└── REVIEW DAN PENGUJIAN.md
```

## Pembagian branch Git

- `main` — versi gabungan aplikasi.
- `feature-order-service` — logika CRUD, validasi, dan riwayat pesanan.
- `feature-csv-manager` — baca/tulis dan parsing file CSV.
- `feature-food-order` — antarmuka Java Swing, dashboard, tabel, form, pencarian, dan sorting.

Setelah semua branch digabung ke `main`, aplikasi dapat dijalankan dengan langkah di atas.

## Data dan privasi

File CSV berada di folder `data/` pada direktori kerja aplikasi. Jangan memasukkan data pribadi atau data pelanggan sungguhan ke repository publik. Gunakan data contoh saat demo.

## Anggota kelompok

- Anggota 1: [Nama Anggota 1]
- Anggota 2: [Nama Anggota 2]
