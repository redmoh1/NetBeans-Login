
package minilogin;

import javax.swing.*;
import java.awt.*;

public class WelcomeFrame extends JFrame {

    public WelcomeFrame(String username) {
        super("Login 2 - Welcome");

        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(BorderFactory.createEmptyBorder(24,24,24,24));

        JLabel label = new JLabel("Welcome, " + username + "!");
        label.setFont(UIUtil.font(28, Font.BOLD));
        label.setForeground(UIUtil.TEXT_DARK);
        label.setHorizontalAlignment(SwingConstants.CENTER);

        JButton logout = new JButton("Logout");
        logout.setFont(UIUtil.font(14, Font.BOLD));
        logout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        JPanel south = new JPanel(new FlowLayout(FlowLayout.CENTER));
        south.add(logout);

        root.add(label, BorderLayout.CENTER);
        root.add(south, BorderLayout.SOUTH);

        setContentPane(root);
        setSize(520, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
