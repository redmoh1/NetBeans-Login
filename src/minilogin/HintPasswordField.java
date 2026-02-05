
package minilogin;

import javax.swing.*;
import java.awt.*;

public class HintPasswordField extends JPasswordField {
    private final String hint;
    public HintPasswordField(String hint) { this.hint = hint; setOpaque(false); }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (getPassword().length == 0 && !isFocusOwner()) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setColor(new Color(150,150,150));
            Insets in = getInsets();
            FontMetrics fm = g2.getFontMetrics();
            int y = (getHeight() - fm.getHeight())/2 + fm.getAscent();
            g2.drawString(hint, in.left, y);
            g2.dispose();
        }
    }
}
