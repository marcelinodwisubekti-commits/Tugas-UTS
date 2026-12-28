/* =====================================================================
 *  TombolModern.java  -  TOMBOL BULAT BERWARNA (turunan JButton)
 *
 *  KAPAN FILE INI DIUBAH:
 *    - Mengubah bentuk, jarak dalam, atau efek hover tombol
 *
 *  TERKAIT: dipakai di KasirApp
 * ===================================================================== */
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TombolModern extends JButton {
    private Color dasar;
    private boolean hover;

    public TombolModern(String teks, Color dasar) {
        super(teks);
        this.dasar = dasar;
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setOpaque(false);
        setForeground(Color.WHITE);
        setFont(Tema.font(Font.BOLD, 13));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));   // <- jarak dalam tombol
        addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { hover = true; repaint(); }
            @Override public void mouseExited(MouseEvent e) { hover = false; repaint(); }
        });
    }

    /** Mengganti warna latar dan teks (dipakai oleh menu halaman aktif/tidak aktif). */
    public void setGaya(Color latar, Color teks) {
        this.dasar = latar;
        setForeground(teks);
        repaint();
    }

    private static boolean terang(Color c) {
        return (c.getRed() * 299 + c.getGreen() * 587 + c.getBlue() * 114) / 1000 > 225;
    }

    private static Color campur(Color a, Color b, double t) {
        return new Color((int) (a.getRed() + (b.getRed() - a.getRed()) * t),
                (int) (a.getGreen() + (b.getGreen() - a.getGreen()) * t),
                (int) (a.getBlue() + (b.getBlue() - a.getBlue()) * t));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Color c = !isEnabled() ? Tema.GARIS_TUA
                : getModel().isPressed() ? campur(dasar, Color.BLACK, 0.2)
                : hover ? (terang(dasar) ? campur(dasar, Color.BLACK, 0.05) : campur(dasar, Color.WHITE, 0.15))
                : dasar;
        int r = getHeight();                                   // bentuk kapsul (pill)
        g2.setColor(c);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), r, r);
        if (terang(dasar)) {                                   // tombol putih diberi garis tepi
            g2.setColor(Tema.GARIS_TUA);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, r, r);
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
