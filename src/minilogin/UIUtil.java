
package minilogin;

import javax.swing.*;
import java.awt.*;

public class UIUtil {
    private UIUtil(){}

    public static final Color TEXT_DARK = new Color(17, 24, 39);
    public static final Color MUTED = new Color(107, 114, 128);
    public static final Color BORDER = new Color(229, 231, 235);
    public static final Color PRIMARY = new Color(91, 43, 184);

    public static void setSystemLookAndFeel() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}
    }

    public static Font font(int size, int style) {
        return new Font("Segoe UI", style, size);
    }
}
