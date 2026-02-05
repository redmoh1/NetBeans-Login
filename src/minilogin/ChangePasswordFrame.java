
package minilogin;

import javax.swing.*;
import java.awt.*;

public class ChangePasswordFrame extends JFrame {

    private final String username;

    private final HintPasswordField newPass = new HintPasswordField("New password");
    private final HintPasswordField confirmPass = new HintPasswordField("Confirm password");
    private final JToggleButton showHide = new JToggleButton("Show");

    private final JButton save = new JButton("Save");
    private final JButton cancel = new JButton("Cancel");

    private char echo1, echo2;

    public ChangePasswordFrame(String username) {
        super("Change Password");
        this.username = username;
        buildUI();
        wire();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 460);
        setLocationRelativeTo(null);
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);

        // reuse split layout but smaller right side
        JPanel left = new JPanel();
        left.setBackground(Color.WHITE);
        left.setBorder(BorderFactory.createEmptyBorder(36, 44, 36, 44));
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Reset your password");
        title.setFont(UIUtil.font(30, Font.BOLD));
        title.setForeground(UIUtil.TEXT_DARK);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sub = new JLabel("First login for: " + username);
        sub.setFont(UIUtil.font(14, Font.PLAIN));
        sub.setForeground(UIUtil.MUTED);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);

        left.add(title);
        left.add(Box.createVerticalStrut(6));
        left.add(sub);
        left.add(Box.createVerticalStrut(22));

        left.add(fieldLabel("New password"));
        left.add(Box.createVerticalStrut(8));
        left.add(wrapField(newPass, showHide));
        left.add(Box.createVerticalStrut(16));

        left.add(fieldLabel("Confirm password"));
        left.add(Box.createVerticalStrut(8));
        left.add(wrapField(confirmPass, null));
        left.add(Box.createVerticalStrut(18));

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);

        stylePrimary(save);
        styleSecondary(cancel);

        actions.add(cancel);
        actions.add(save);
        actions.setAlignmentX(Component.LEFT_ALIGNMENT);

        left.add(actions);

        GradientPanel right = new GradientPanel();
        right.setLayout(new BorderLayout());
        right.add(new ImagePanel("/images/illustration.png"), BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
        split.setDividerSize(0);
        split.setEnabled(false);
        split.setResizeWeight(0.62);

        root.add(split, BorderLayout.CENTER);
        setContentPane(root);

        echo1 = newPass.getEchoChar();
        echo2 = confirmPass.getEchoChar();
    }

    private JLabel fieldLabel(String t) {
        JLabel l = new JLabel(t);
        l.setFont(UIUtil.font(13, Font.BOLD));
        l.setForeground(UIUtil.TEXT_DARK);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }

    private JComponent wrapField(JComponent field, JComponent trailing) {
        RoundedPanel wrap = new RoundedPanel(14);
        wrap.setBackground(Color.WHITE);
        wrap.setBorderColor(UIUtil.BORDER);
        wrap.setLayout(new BorderLayout());
        wrap.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        wrap.setPreferredSize(new Dimension(420, 46));
        wrap.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        field.setFont(UIUtil.font(14, Font.PLAIN));
        field.setForeground(UIUtil.TEXT_DARK);
        wrap.add(field, BorderLayout.CENTER);

        if (trailing != null) {
            JPanel r = new JPanel(new GridBagLayout());
            r.setOpaque(false);
            trailing.setFont(UIUtil.font(12, Font.BOLD));
            trailing.setFocusable(false);
            trailing.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
            trailing.setForeground(new Color(55, 48, 163));
            trailing.setBackground(new Color(238, 242, 255));
            r.add(trailing);
            wrap.add(r, BorderLayout.EAST);
        }
        return wrap;
    }

    private void stylePrimary(JButton b) {
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setBackground(UIUtil.PRIMARY);
        b.setForeground(Color.WHITE);
        b.setFont(UIUtil.font(14, Font.BOLD));
        b.setPreferredSize(new Dimension(140, 44));
    }

    private void styleSecondary(JButton b) {
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBackground(Color.WHITE);
        b.setForeground(UIUtil.TEXT_DARK);
        b.setFont(UIUtil.font(14, Font.BOLD));
        b.setPreferredSize(new Dimension(140, 44));
        b.setBorder(BorderFactory.createLineBorder(UIUtil.BORDER, 1, true));
    }

    private void wire() {
        showHide.addActionListener(e -> {
            if (showHide.isSelected()) {
                showHide.setText("Hide");
                newPass.setEchoChar((char)0);
                confirmPass.setEchoChar((char)0);
            } else {
                showHide.setText("Show");
                newPass.setEchoChar(echo1);
                confirmPass.setEchoChar(echo2);
            }
        });

        cancel.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        save.addActionListener(e -> onSave());
        getRootPane().setDefaultButton(save);
    }

    private void onSave() {
        String p1 = new String(newPass.getPassword());
        String p2 = new String(confirmPass.getPassword());

        if (p1.isEmpty() || p2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "أدخل كلمة المرور الجديدة وتأكيدها", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        if (!p1.equals(p2)) {
            JOptionPane.showMessageDialog(this, "كلمتا المرور غير متطابقتين", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            new UserDAO().updatePassword(username, p1);
            JOptionPane.showMessageDialog(this, "تم تغيير كلمة المرور بنجاح ✅", "OK", JOptionPane.INFORMATION_MESSAGE);
            new WelcomeFrame(username).setVisible(true);
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "فشل الحفظ:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
