/* =====================================================================
 *  Barang.java  -  PRODUK KATEGORI BARANG (turunan Produk)
 *
 *  KAPAN FILE INI DIUBAH:
 *    - Mengubah data khusus barang (merek)
 *
 *  TERKAIT: induk: Produk.java
 * ===================================================================== */
public class Barang extends Produk {
    private String merek;

    public Barang(String kode, String nama, double harga, int stok, String merek) {
        super(kode, nama, harga, stok);
        this.merek = merek;
    }

    @Override public String getKategori() { return "Barang"; }
    @Override public String getInfoTambahan() { return "Merek: " + merek; }
}
