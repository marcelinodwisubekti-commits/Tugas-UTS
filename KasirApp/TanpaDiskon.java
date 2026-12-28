/* =====================================================================
 *  TanpaDiskon.java  -  DISKON KOSONG (implementasi Diskon)
 *
 *  KAPAN FILE INI DIUBAH:
 *    - Hampir tidak pernah diubah
 *
 *  TERKAIT: dipakai sebagai nilai awal di Transaksi
 * ===================================================================== */
public class TanpaDiskon implements Diskon {
    @Override public double hitung(double subtotal) { return 0; }
    @Override public String getKeterangan() { return "Tanpa diskon"; }
}
