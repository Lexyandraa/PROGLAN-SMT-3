
---

## 🧱 Deskripsi Kelas

### `KatalogBukuOnline`
- Menyediakan **menu utama** untuk berinteraksi dengan pengguna.
- Menggunakan objek `KatalogManager` untuk mengelola data buku.

### `KatalogManager`
- Menyimpan data buku dalam `ArrayList`.
- Memiliki method:
  - `tambahBuku(String judul, String penulis)`
  - `hapusBuku(String judul)`
  - `tampilkanDaftar()`

### `Buku` *(inner class di `KatalogManager`)*
- Menyimpan atribut:
  - `judul`  
  - `penulis`
- Override `toString()` untuk menampilkan informasi buku secara rapi.

---

## 🧠 Contoh Alur Program

1️⃣ Pilih menu **Tambah Buku** → masukkan judul dan penulis.  
2️⃣ Pilih menu **Lihat Daftar Buku** → tampilkan semua buku.  
3️⃣ Pilih menu **Hapus Buku** → hapus berdasarkan judul.  
4️⃣ Pilih **Keluar** untuk menutup aplikasi.

---

## 👨‍💻 Dibuat Oleh

**Nama:** Lexyandra Syahputra  
**Bahasa Pemrograman:** Java  
**IDE:** IntelliJ IDEA  
**Versi Program:** 1.0  
**Tanggal:** 2025

---

> ⚠️ Catatan:  
> Program ini hanya menyimpan data selama program berjalan.  
> Setelah aplikasi ditutup, semua data akan hilang karena belum menggunakan sistem penyimpanan permanen.
