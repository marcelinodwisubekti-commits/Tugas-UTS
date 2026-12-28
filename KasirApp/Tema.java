/* =====================================================================
 *  Tema.java  -  PUSAT WARNA, FONT, DAN GAYA TABEL
 *
 *  KAPAN FILE INI DIUBAH:
 *    - Mengganti warna aplikasi (bagian [1] WARNA)
 *    - Mengganti jenis huruf (bagian [2] FONT)
 *    - Mengubah tinggi baris atau header tabel (bagian [4] GAYA TABEL)
 *
 *  TERKAIT: dipakai hampir semua file tampilan
 * ===================================================================== */
import javax.swing.*;
import javax.swing.border.MatteBorder;
import javax.swing.plaf.FontUIResource;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;

public final class Tema {
    // ===== [1] WARNA  (ubah kode heksa 0xRRGGBB untuk mengganti warna) =====
    public static final Color LATAR        = new Color(0xF4F7F6);  // latar jendela
    public static final Color GELAP        = new Color(0x0F2A2E);  // warna teks utama
    public static final Color UTAMA        = new Color(0x0D9488);  // warna aksen / tombol utama (teal)
    public static final Color HEADER_AWAL  = new Color(0x134E4A);  // gradasi header: kiri
    public static final Color HEADER_AKHIR = new Color(0x0D9488);  // gradasi header: kanan
    public static final Color SUKSES       = new Color(0x10B981);  // tombol BAYAR, Produk Baru
    public static final Color BAHAYA       = new Color(0xEF4444);  // tombol Hapus
    public static final Color PERINGATAN   = new Color(0xF59E0B);  // tombol Tambah Stok
    public static final Color NETRAL       = new Color(0x64748B);  // tombol abu-abu & teks pelengkap
    public static final Color PUTIH        = Color.WHITE;
    public static final Color GARIS        = new Color(0xE2E8F0);  // garis tipis kartu
    public static final Color GARIS_TUA    = new Color(0xCBD5E1);  // garis kolom input
    public static final Color BARIS_GANJIL = new Color(0xF8FBFA);  // baris tabel selang-seling
    public static final Color PILIH        = new Color(0xCCFBF1);  // baris tabel yang diklik
    public static final Color HEADER_TABEL = new Color(0xE6F4F1);  // judul kolom tabel

    private Tema() {}

    // ===== [2] FONT  (ganti "Segoe UI" bila ingin huruf lain) =====
    public static Font font(int style, int size) { return new Font("Segoe UI", style, size); }

    public static void terapkanFontGlobal() {
        Enumeration<Object> keys = UIManager.getDefaults().keys();
        while (keys.hasMoreElements()) {
            Object k = keys.nextElement();
            if (UIManager.get(k) instanceof FontUIResource)
                UIManager.put(k, new FontUIResource(font(Font.PLAIN, 13)));
        }
    }

    // ===== [3] GAYA KOMPONEN =====
    public static void gayaField(JTextField f) {
        f.setFont(font(Font.PLAIN, 13));
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GARIS_TUA, 1), BorderFactory.createEmptyBorder(6, 10, 6, 10)));
    }

    public static JLabel judul(String teks) {
        JLabel l = new JLabel(teks);
        l.setFont(font(Font.BOLD, 17));
        l.setForeground(GELAP);
        return l;
    }

    public static JScrollPane scroll(JComponent c) {
        JScrollPane sp = new JScrollPane(c);
        sp.setBorder(BorderFactory.createLineBorder(GARIS));
        sp.getViewport().setBackground(PUTIH);
        return sp;
    }

    // ===== [4] GAYA TABEL  (tinggi baris, warna header, rata kanan angka) =====
    public static void gayaTabel(JTable t, int... kanan) {
        Set<Integer> kolomKanan = new HashSet<>();
        for (int k : kanan) kolomKanan.add(k);

        t.setRowHeight(34);                                   // <- tinggi baris tabel
        t.setShowGrid(false);
        t.setIntercellSpacing(new Dimension(0, 0));
        t.setSelectionBackground(PILIH);
        t.setSelectionForeground(GELAP);
        t.setFont(font(Font.PLAIN, 13));
        t.setFillsViewportHeight(true);

        DefaultTableCellRenderer isi = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(tb, v, sel, false, row, col);
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                setHorizontalAlignment(kolomKanan.contains(col) ? RIGHT : LEFT);
                if (!sel) { setBackground(row % 2 == 0 ? PUTIH : BARIS_GANJIL); setForeground(GELAP); }
                return this;
            }
        };
        t.setDefaultRenderer(Object.class, isi);
        t.setDefaultRenderer(Number.class, isi);

        JTableHeader h = t.getTableHeader();
        h.setReorderingAllowed(false);
        h.setPreferredSize(new Dimension(0, 38));
        h.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tb, Object v, boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(tb, v, false, false, row, col);
                setOpaque(true);
                setBackground(HEADER_TABEL);
                setForeground(GELAP);
                setFont(font(Font.BOLD, 13));
                setBorder(BorderFactory.createCompoundBorder(
                        new MatteBorder(0, 0, 2, 0, UTAMA), BorderFactory.createEmptyBorder(0, 10, 0, 10)));
                setHorizontalAlignment(kolomKanan.contains(col) ? RIGHT : LEFT);
                return this;
            }
        });
    }
}
