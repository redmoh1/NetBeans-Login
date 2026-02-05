
package minilogin;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final HintTextField userField = new HintTextField("Username");
    private final HintPasswordField passField = new HintPasswordField("Password");

    private final JToggleButton showHide = new JToggleButton("Show");
    private final JCheckBox remember = new JCheckBox("Remember for 30 days");
    private final LinkLabel forgot = new LinkLabel("Forgot password");
    private final JButton login = new JButton("Sign in");
    private final JButton google = new JButton("Sign in with Google");
    private final JLabel status = new JLabel(" ");

    private char echo;

    public LoginFrame() {
        super("Login 1");
        buildUI();
        wire();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1040, 660);
        setLocationRelativeTo(null);
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Color.WHITE);

        // LEFT
        JPanel left = new JPanel();
        left.setBackground(Color.WHITE);
        left.setBorder(BorderFactory.createEmptyBorder(44, 56, 44, 56));
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));

        JLabel brand = new JLabel("");
        brand.setFont(UIUtil.font(18, Font.BOLD));
        brand.setForeground(UIUtil.TEXT_DARK);
        brand.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel("Welcome back");
        title.setFont(UIUtil.font(38, Font.BOLD));
        title.setForeground(UIUtil.TEXT_DARK);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Please enter your details");
        subtitle.setFont(UIUtil.font(14, Font.PLAIN));
        subtitle.setForeground(UIUtil.MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        left.add(brand);
        left.add(Box.createVerticalStrut(28));
        left.add(title);
        left.add(Box.createVerticalStrut(6));
        left.add(subtitle);
        left.add(Box.createVerticalStrut(26));

        left.add(fieldLabel("Username"));
        left.add(Box.createVerticalStrut(8));
        left.add(wrapField(userField, null));
        left.add(Box.createVerticalStrut(16));

        left.add(fieldLabel("Password"));
        left.add(Box.createVerticalStrut(8));
        left.add(wrapField(passField, showHide));
        left.add(Box.createVerticalStrut(14));

        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        remember.setOpaque(false);
        remember.setFont(UIUtil.font(13, Font.PLAIN));
        remember.setForeground(UIUtil.TEXT_DARK);
        row.add(remember, BorderLayout.WEST);

        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        left.add(row);

        left.add(Box.createVerticalStrut(18));

        stylePrimary(login);
        styleSecondary(google);

        left.add(login);

        left.add(Box.createVerticalStrut(18));

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        bottom.setOpaque(false);
        JLabel muted = new JLabel("");
        muted.setForeground(UIUtil.MUTED);
        muted.setFont(UIUtil.font(13, Font.PLAIN));
        bottom.add(muted);

        bottom.setAlignmentX(Component.LEFT_ALIGNMENT);
        left.add(bottom);

        left.add(Box.createVerticalStrut(10));
        status.setForeground(new Color(176, 0, 0));
        status.setFont(UIUtil.font(13, Font.PLAIN));
        status.setAlignmentX(Component.LEFT_ALIGNMENT);
        left.add(status);

     // RIGHT
GradientPanel right = new GradientPanel();
right.setLayout(new BorderLayout());


JPanel topBox = new JPanel();
topBox.setOpaque(false);
topBox.setLayout(new BoxLayout(topBox, BoxLayout.Y_AXIS));
topBox.setBorder(BorderFactory.createEmptyBorder(25, 10, 10, 10));


ImageIcon icon = new ImageIcon("database/Logo.png");
Image scaled = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
JLabel logo = new JLabel(new ImageIcon(scaled));
logo.setAlignmentX(Component.CENTER_ALIGNMENT);


JLabel text = new JLabel("Welcome To M'Sila university");
text.setForeground(Color.WHITE);
text.setFont(new Font("Segoe UI", Font.BOLD, 16));
text.setAlignmentX(Component.CENTER_ALIGNMENT);


topBox.add(logo);
topBox.add(Box.createVerticalStrut(10)); // مسافة صغيرة
topBox.add(text);


right.add(topBox, BorderLayout.NORTH);


right.add(new ImagePanel("/images/illustration.png"), BorderLayout.CENTER);







        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
        split.setDividerSize(0);
        split.setEnabled(false);
        split.setResizeWeight(0.46);

        root.add(split, BorderLayout.CENTER);
        setContentPane(root);

        echo = passField.getEchoChar();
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
        wrap.setPreferredSize(new Dimension(380, 46));
        wrap.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        field.setFont(UIUtil.font(14, Font.PLAIN));
        field.setForeground(UIUtil.TEXT_DARK);

        wrap.add(field, BorderLayout.CENTER);

        if (trailing != null) {
            JPanel right = new JPanel(new GridBagLayout());
            right.setOpaque(false);
            trailing.setFont(UIUtil.font(12, Font.BOLD));
            trailing.setFocusable(false);
            trailing.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
            trailing.setForeground(new Color(55, 48, 163));
            trailing.setBackground(new Color(238, 242, 255));
            right.add(trailing);
            wrap.add(right, BorderLayout.EAST);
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
        b.setPreferredSize(new Dimension(380, 48));
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void styleSecondary(JButton b) {
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBackground(Color.WHITE);
        b.setForeground(UIUtil.TEXT_DARK);
        b.setFont(UIUtil.font(14, Font.BOLD));
        b.setPreferredSize(new Dimension(380, 48));
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);

        b.setBorder(new javax.swing.border.AbstractBorder() {
            @Override
            public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(UIUtil.BORDER);
                g2.setStroke(new BasicStroke(1.2f));
                g2.drawRoundRect(0, 0, width - 1, height - 1, 14, 14);
                g2.dispose();
            }
            @Override public Insets getBorderInsets(Component c) { return new Insets(12, 12, 12, 12); }
        });
    }

    private void wire() {
        forgot.setOnClick(() ->
                JOptionPane.showMessageDialog(this, "Forgot password (demo)", "Info", JOptionPane.INFORMATION_MESSAGE)
        );

        showHide.addActionListener(e -> {
            if (showHide.isSelected()) {
                showHide.setText("Hide");
                passField.setEchoChar((char)0);
            } else {
                showHide.setText("Show");
                passField.setEchoChar(echo);
            }
        });

        login.addActionListener(e -> doLogin());
        getRootPane().setDefaultButton(login);

        google.addActionListener(e ->
                JOptionPane.showMessageDialog(this, "Google Sign-In (demo)", "Info", JOptionPane.INFORMATION_MESSAGE)
        );
    }

    private void doLogin() {
        String u = userField.getText().trim();
        String p = new String(passField.getPassword());

        if (u.isEmpty() || p.isEmpty()) {
            status.setText("أدخل username و password.");
            status.setForeground(new Color(176, 0, 0));
            return;
        }

        login.setEnabled(false);
        status.setForeground(new Color(60,60,60));
        status.setText("...جاري التحقق");

        try {
            UserDAO.AuthResult r = new UserDAO().authenticate(u, p);
            if (!r.ok) {
                JOptionPane.showMessageDialog(this,
                        "خطأ في username أو password",
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
                status.setForeground(new Color(176, 0, 0));
                status.setText("بيانات غير صحيحة.");
                return;
            }

            status.setForeground(new Color(0, 122, 0));
            status.setText("نجاح ✅");

            if (r.firstLogin) new ChangePasswordFrame(r.username).setVisible(true);
            else new WelcomeFrame(r.username).setVisible(true);

            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "مشكلة في الربط مع Access/UCanAccess:\n" + ex.getMessage(),
                    "DB Error",
                    JOptionPane.ERROR_MESSAGE);
            status.setForeground(new Color(176, 0, 0));
            status.setText("DB Error.");
        } finally {
            login.setEnabled(true);
        }
    }
}
