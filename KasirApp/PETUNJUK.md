# Peta Kode: "Ingin mengubah X, buka file mana?"

Gunakan tabel ini sebagai daftar rujukan. Di VS Code, tekan **Ctrl+P** untuk membuka file berdasarkan nama, dan **Ctrl+F** untuk mencari teks di dalam file.

## A. Pengaturan umum (paling sering diubah)
| Ingin mengubah | Buka file | Cari / bagian |
|---|---|---|
| Nama toko (header dan struk) | `Konfigurasi.java` | `NAMA_TOKO` |
| Slogan di bawah nama toko | `Konfigurasi.java` | `SLOGAN` |
| Pesan penutup di struk | `Konfigurasi.java` | `PESAN_STRUK` |
| Ukuran jendela awal | `Konfigurasi.java` | `LEBAR_JENDELA`, `TINGGI_JENDELA` |
| Nama file penyimpan riwayat | `Konfigurasi.java` | `FILE_RIWAYAT` |
| Batas digit di kolom uang | `Konfigurasi.java` | `MAKS_DIGIT_UANG` |

## B. Tampilan
| Ingin mengubah | Buka file | Cari / bagian |
|---|---|---|
| Warna aplikasi (tombol, header, tabel) | `Tema.java` | `[1] WARNA` |
| Jenis huruf | `Tema.java` | `[2] FONT` (`"Segoe UI"`) |
| Tinggi baris tabel | `Tema.java` | `setRowHeight` |
| Warna judul kolom tabel | `Tema.java` | `HEADER_TABEL` |
| Bentuk atau jarak tombol | `TombolModern.java` | `createEmptyBorder`, `fillRoundRect` |
| Lengkung sudut atau bayangan kartu | `PanelBulat.java` | `TEBAL_BAYANGAN`, `radius` |
| Lengkung kartu di halaman kasir | `KasirApp.java` | `Tema.PUTIH, 22` |
| Warna gradasi header | `Tema.java` | `HEADER_AWAL`, `HEADER_AKHIR` |
| Teks tombol (BAYAR, Kosongkan, dll.) | `KasirApp.java` | `[BAGIAN 3]`, cari `new TombolModern("` |
| Judul kolom tabel produk | `KasirApp.java` | `buatModel("Kode", "Nama"` |
| Judul kolom tabel keranjang | `KasirApp.java` | `buatModel("Nama", "Harga"` |
| Kartu rekap di header | `KasirApp.java` | `buatKartuStat` |
| Menu halaman (Kasir / Riwayat) | `KasirApp.java` | `buatMenu` |

## C. Perhitungan dan aturan
| Ingin mengubah | Buka file | Cari / bagian |
|---|---|---|
| Rumus total belanja | `Transaksi.java` | `getTotal()` |
| Aturan pembayaran (uang kurang, keranjang kosong) | `Transaksi.java` | `bayar(` |
| Isi dan susunan struk | `Transaksi.java` | `[STRUK]`, `cetakStruk` |
| Aturan stok (tidak boleh minus) | `Produk.java` | `kurangiStok` |
| Rumus diskon persen atau batasnya | `DiskonPersen.java` | `hitung` |
| Format rupiah (`Rp15.000`) | `Util.java` | `rupiah` |
| Format tanggal dan jam | `Util.java` | `TANGGAL_PANJANG`, `WAKTU` |
| Format nomor transaksi (`TRX20261024-001`) | `RiwayatPenjualan.java` | `nomorBerikut` |

## D. Data
| Ingin mengubah | Buka file | Cari / bagian |
|---|---|---|
| Produk contoh yang muncul saat aplikasi dibuka | `ProdukRepository.java` | konstruktor, `data.add(new` |
| Cara pencarian produk | `ProdukRepository.java` | `cariKeyword` |
| Data yang disimpan untuk setiap transaksi | `CatatanPenjualan.java` | `toBaris`, `dariBaris` |
| Rekap harian (jumlah, pendapatan) | `RiwayatPenjualan.java` | `jumlahTransaksi`, `totalPendapatan` |

## E. Menambah fitur
**Menambah jenis diskon baru** (misalnya potongan nominal)
1. Buat file baru, misalnya `DiskonNominal.java`, dengan `implements Diskon`, lalu isi `hitung()` dan `getKeterangan()`.
2. Di `KasirApp.java`, method `terapkanDiskon()` (`[BAGIAN 6]`), pakai kelas baru itu dengan `transaksi.setDiskon(new DiskonNominal(...))`.

**Menambah kategori produk baru** (misalnya `Obat`)
1. Salin `Barang.java` menjadi `Obat.java`, ganti nama kelas, `getKategori()`, dan data khususnya.
2. Di `KasirApp.java`, method `dialogProdukBaru()` (`[BAGIAN 7]`): tambahkan `"Obat"` ke daftar `JComboBox`, dan tambahkan satu `case "Obat":` di `switch`.

**Menambah halaman baru** (misalnya Laporan)
1. Buat method `buatPanelLaporan()` mirip `buatPanelRiwayat()`.
2. Di `buildUI()` tambahkan `isiHalaman.add(buatPanelLaporan(), "laporan");`.
3. Di `buatMenu()` tambahkan tombol menu baru, dan sesuaikan `tampilkanHalaman()`.

## F. Mencari bagian di `KasirApp.java`
File ini paling panjang, jadi bagiannya diberi nomor. Tekan **Ctrl+F** lalu ketik `[BAGIAN` untuk melompat antar bagian:

| Penanda | Isi |
|---|---|
| `[BAGIAN 1]` | Atribut dan variabel komponen |
| `[BAGIAN 2]` | Kerangka halaman: header, menu, kartu rekap |
| `[BAGIAN 3]` | Halaman Kasir (daftar produk dan keranjang) |
| `[BAGIAN 4]` | Halaman Riwayat Penjualan |
| `[BAGIAN 5]` | Memperbarui tampilan (isi ulang tabel dan angka) |
| `[BAGIAN 6]` | Aksi kasir: tambah ke keranjang, diskon, BAYAR |
| `[BAGIAN 7]` | Kelola produk: produk baru, tambah stok, hapus |

Setiap file juga punya komentar di baris paling atas yang menjelaskan fungsinya dan kapan file itu perlu diubah.

## G. Setelah mengubah kode
1. Simpan semua file (**Ctrl+K lalu S**).
2. Compile dan jalankan:
   ```
   javac (Get-ChildItem *.java).Name
   java Main
   ```
3. Kirim perubahan ke GitHub:
   ```
   git add .
   git commit -m "Jelaskan perubahan Anda"
   git push
   ```
