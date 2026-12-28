/* =====================================================================
 *  Diskon.java  -  KONTRAK UNTUK SEMUA JENIS DISKON (interface)
 *
 *  KAPAN FILE INI DIUBAH:
 *    - Menambah kemampuan baru yang harus dimiliki setiap diskon
 *
 *  TERKAIT: diimplementasikan TanpaDiskon dan DiskonPersen
 * ===================================================================== */
/** Interface: kontrak untuk semua jenis diskon. */
public interface Diskon {
    double hitung(double subtotal);
    String getKeterangan();
}
