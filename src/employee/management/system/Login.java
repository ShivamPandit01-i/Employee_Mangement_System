package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {

    private JTextField tfUsername;
    private JPasswordField tfPassword;
    private JButton btnLogin;
    private JButton btnExit;
    private JCheckBox cbShowPass;

    Login() {
        setTitle("EMS — Login");
        setSize(860, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel bg = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(15, 32, 65),
                        getWidth(), getHeight(), new Color(26, 54, 93)
                );

                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        bg.setLayout(null);
        bg.setBounds(0, 0, 860, 500);
        add(bg);

        JPanel left = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(new Color(255, 255, 255, 15));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 0, 0);
            }
        };

        left.setLayout(null);
        left.setOpaque(false);
        left.setBounds(0, 0, 380, 500);
        bg.add(left);

        JLabel iconLabel = new JLabel("👥", SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 80));
        iconLabel.setBounds(90, 100, 200, 100);
        left.add(iconLabel);

        JLabel appName = new JLabel("Employee", SwingConstants.CENTER);
        appName.setFont(new Font("Segoe UI", Font.BOLD, 28));
        appName.setForeground(Color.WHITE);
        appName.setBounds(0, 210, 380, 40);
        left.add(appName);

        JLabel appName2 = new JLabel("Management System", SwingConstants.CENTER);
        appName2.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        appName2.setForeground(new Color(150, 190, 240));
        appName2.setBounds(0, 252, 380, 30);
        left.add(appName2);

        JLabel version = new JLabel("v2.0", SwingConstants.CENTER);
        version.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        version.setForeground(new Color(90, 130, 180));
        version.setBounds(0, 290, 380, 25);
        left.add(version);

        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(new Color(255, 255, 255, 20));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

                g2.setColor(new Color(255, 255, 255, 30));
                g2.setStroke(new BasicStroke(1));
                g2.drawRoundRect(
                        0, 0, getWidth() - 1, getHeight() - 1, 20, 20
                );
            }
        };

        card.setLayout(null);
        card.setOpaque(false);
        card.setBounds(430, 60, 380, 380);
        bg.add(card);

        JLabel heading = new JLabel("Welcome Back");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 24));
        heading.setForeground(Color.WHITE);
        heading.setBounds(30, 28, 320, 35);
        card.add(heading);

        JLabel subHeading = new JLabel("Sign in to continue");
        subHeading.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subHeading.setForeground(new Color(150, 190, 240));
        subHeading.setBounds(30, 62, 320, 25);
        card.add(subHeading);

        JLabel lblUser = new JLabel("Username");
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblUser.setForeground(new Color(150, 190, 240));
        lblUser.setBounds(30, 105, 320, 20);
        card.add(lblUser);

        tfUsername = new JTextField();
        styleField(tfUsername);
        tfUsername.setBounds(30, 128, 320, 42);
        card.add(tfUsername);

        JLabel lblPass = new JLabel("Password");
        lblPass.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblPass.setForeground(new Color(150, 190, 240));
        lblPass.setBounds(30, 182, 320, 20);
        card.add(lblPass);

        tfPassword = new JPasswordField();
        styleField(tfPassword);
        tfPassword.setBounds(30, 205, 320, 42);
        card.add(tfPassword);

        cbShowPass = new JCheckBox("Show password");
        cbShowPass.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        cbShowPass.setForeground(new Color(150, 190, 240));
        cbShowPass.setOpaque(false);
        cbShowPass.setBounds(30, 255, 200, 22);
        cbShowPass.addActionListener(e ->
                tfPassword.setEchoChar(
                        cbShowPass.isSelected() ? (char) 0 : '●'
                )
        );
        card.add(cbShowPass);

        btnLogin = new JButton("LOGIN") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                if (getModel().isPressed()) {
                    g2.setColor(new Color(30, 90, 200));
                } else if (getModel().isRollover()) {
                    g2.setColor(new Color(66, 155, 255));
                } else {
                    g2.setColor(new Color(66, 135, 245));
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 14));

                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(
                        getText(),
                        (getWidth() - fm.stringWidth(getText())) / 2,
                        (getHeight() + fm.getAscent() - fm.getDescent()) / 2
                );
            }
        };

        btnLogin.setBounds(30, 290, 320, 44);
        btnLogin.setBorderPainted(false);
        btnLogin.setContentAreaFilled(false);
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnLogin.addActionListener(this);
        card.add(btnLogin);

        btnExit = new JButton("Exit");
        btnExit.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btnExit.setForeground(new Color(120, 160, 210));
        btnExit.setBorderPainted(false);
        btnExit.setContentAreaFilled(false);
        btnExit.setFocusPainted(false);
        btnExit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnExit.setBounds(155, 345, 70, 22);
        btnExit.addActionListener(this);
        card.add(btnExit);

        KeyAdapter enter = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    btnLogin.doClick();
                }
            }
        };

        tfUsername.addKeyListener(enter);
        tfPassword.addKeyListener(enter);

        setVisible(true);
    }

    private void styleField(JTextField tf) {
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tf.setForeground(Color.WHITE);
        tf.setBackground(new Color(40, 70, 120));
        tf.setCaretColor(Color.WHITE);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(70, 110, 160), 1, true
                ),
                BorderFactory.createEmptyBorder(5, 12, 5, 12)
        ));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnExit) {
            System.exit(0);
            return;
        }

        String username = tfUsername.getText().trim();
        String password = new String(tfPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter both Username and Password!",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        conn c = new conn();

        String query =
                "SELECT * FROM login WHERE username = ? AND password = ?";

        try (PreparedStatement ps = c.c.prepareStatement(query)) {
            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    dispose();
                    SwingUtilities.invokeLater(Main_Class::new);
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "Invalid username or password!",
                            "Login Failed",
                            JOptionPane.ERROR_MESSAGE
                    );
                    tfPassword.setText("");
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Database error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        } finally {
            c.close();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Login::new);
    }
}