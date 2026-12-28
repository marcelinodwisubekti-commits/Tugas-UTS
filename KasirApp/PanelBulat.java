/* =====================================================================
 *  PanelBulat.java  -  KARTU BERSUDUT BULAT DENGAN BAYANGAN (turunan JPanel)
 *
 *  KAPAN FILE INI DIUBAH:
 *    - Mengubah lengkung sudut, tebal atau warna bayangan kartu
 *
 *  TERKAIT: dipakai di KasirApp
 * ===================================================================== */
import javax.swing.*;
import java.awt.*;

public class PanelBulat extends JPanel {
    private static final int TEBAL_BAYANGAN = 4;
    private final Color warna;
    private final int radius;
    private Color tepi = Tema.GARIS;
    private boolean bayangan = true;

    public PanelBulat(LayoutManager lm, Color warna, int radius) {
        super(lm);
        this.warna = warna;
        this.radius = radius;
        setOpaque(false);
    }

    public void setTepi(Color c) { this.tepi = c; }
    public void setBayangan(boolean b) { this.bayangan = b; }

    /** Ruang isi dikurangi agar tidak menimpa bayangan di kanan dan bawah. */
    @Override
    public Insets getInsets() {
        Insets i = super.getInsets();
        int t = bayangan ? TEBAL_BAYANGAN : 0;
        return new Insets(i.top, i.left, i.bottom + t, i.right + t);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int t = bayangan ? TEBAL_BAYANGAN : 0;
        int w = getWidth() - t, h = getHeight() - t;
        for (int i = 1; i <= t; i++) {                         // bayangan lembut
            g2.setColor(new Color(15, 42, 46, 10));
            g2.fillRoundRect(i, i, w - 1, h - 1, radius, radius);
        }
        g2.setColor(warna);
        g2.fillRoundRect(0, 0, w - 1, h - 1, radius, radius);
        g2.setColor(tepi);
        g2.drawRoundRect(0, 0, w - 1, h - 1, radius, radius);
        g2.dispose();
        super.paintComponent(g);
    }
}
