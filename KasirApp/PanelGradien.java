/* =====================================================================
 *  PanelGradien.java  -  PANEL DENGAN LATAR GRADASI (turunan JPanel)
 *
 *  KAPAN FILE INI DIUBAH:
 *    - Mengubah arah gradasi header (warnanya diatur di Tema.java)
 *
 *  TERKAIT: dipakai untuk header di KasirApp
 * ===================================================================== */
import javax.swing.*;
import java.awt.*;

public class PanelGradien extends JPanel {
    private final Color kiri, kanan;

    public PanelGradien(LayoutManager lm, Color kiri, Color kanan) {
        super(lm);
        this.kiri = kiri;
        this.kanan = kanan;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setPaint(new GradientPaint(0, 0, kiri, getWidth(), 0, kanan));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();
    }
}
