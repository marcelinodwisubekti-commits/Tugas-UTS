/* =====================================================================
 *  Konfigurasi.java  -  PUSAT PENGATURAN
 *
 *  KAPAN FILE INI DIUBAH:
 *    - Mengganti nama toko, slogan, pesan penutup struk
 *    - Mengganti nama file riwayat atau ukuran jendela awal
 *    - Mengubah batas digit input uang
 *
 *  TERKAIT: dipakai KasirApp (header), Transaksi (struk), RiwayatPenjualan, FilterRibuan
 * ===================================================================== */
public final class Konfigurasi {
    private Konfigurasi() {}

    // [1] IDENTITAS TOKO  -> tampil di header aplikasi dan di struk
    public static final String NAMA_TOKO    = "Toko Serba Ada";
    public static final String SLOGAN       = "Aplikasi penjualan sederhana";
    public static final String PESAN_STRUK  = "Terima kasih atas kunjungan Anda";

    // [2] FILE PENYIMPANAN  -> dibuat di folder tempat aplikasi dijalankan
    public static final String FILE_RIWAYAT = "riwayat_penjualan.txt";

    // [3] UKURAN JENDELA AWAL (dalam piksel)
    public static final int LEBAR_JENDELA = 1200;
    public static final int TINGGI_JENDELA = 740;

    // [4] BATAS INPUT UANG  -> maksimal jumlah digit di kolom uang bayar / harga
    public static final int MAKS_DIGIT_UANG = 12;
}
