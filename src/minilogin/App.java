
package minilogin;

import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        UIUtil.setSystemLookAndFeel();
        System.setProperty("awt.useSystemAAFontSettings", "on");
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
