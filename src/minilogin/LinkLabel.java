
package minilogin;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LinkLabel extends JLabel {
    private Runnable onClick;

    public LinkLabel(String text) {
        super("<html><u>" + text + "</u></html>");
        setForeground(new Color(109, 40, 217));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setFont(UIUtil.font(13, Font.PLAIN));
        addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { setForeground(new Color(91, 33, 182)); }
            @Override public void mouseExited(MouseEvent e) { setForeground(new Color(109, 40, 217)); }
            @Override public void mouseClicked(MouseEvent e) { if (onClick != null) onClick.run(); }
        });
    }

    public void setOnClick(Runnable r) { onClick = r; }
}
