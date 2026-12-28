/* =====================================================================
 *  Main.java  -  TITIK MASUK PROGRAM (program mulai dari sini)
 *
 *  KAPAN FILE INI DIUBAH:
 *    - Hampir tidak pernah; hanya membuka jendela KasirApp
 *
 *  TERKAIT: KasirApp
 * ===================================================================== */
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
            Tema.terapkanFontGlobal();
            new KasirApp().setVisible(true);
        });
    }
}
