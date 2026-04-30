package employee.management.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame {

    Splash() {
        setSize(700, 420);
        setLayout(null);
        setLocationRelativeTo(null);
        setUndecorated(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel bg = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(15, 32, 65),
                        getWidth(), getHeight(), new Color(26, 54, 93));
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bg.setLayout(null);
        bg.setBounds(0, 0, 700, 420);
        add(bg);

        JLabel icon = new JLabel("👥", SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 72));
        icon.setBounds(250, 60, 200, 100);
        bg.add(icon);

        JLabel title = new JLabel("Employee Management", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setBounds(0, 175, 700, 45);
        bg.add(title);

        JLabel sub = new JLabel("System  v2.0", SwingConstants.CENTER);
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        sub.setForeground(new Color(150, 190, 240));
        sub.setBounds(0, 222, 700, 30);
        bg.add(sub);

        JSeparator sep = new JSeparator();
        sep.setBounds(200, 265, 300, 2);
        sep.setForeground(new Color(70, 110, 160));
        bg.add(sep);

        JLabel loading = new JLabel("Loading, please wait...", SwingConstants.CENTER);
        loading.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        loading.setForeground(new Color(120, 160, 210));
        loading.setBounds(0, 280, 700, 25);
        bg.add(loading);

        JProgressBar progress = new JProgressBar(0, 100);
        progress.setBounds(150, 318, 400, 10);
        progress.setStringPainted(false);
        progress.setForeground(new Color(66, 135, 245));
        progress.setBackground(new Color(30, 55, 90));
        progress.setBorderPainted(false);
        bg.add(progress);

        JLabel footer = new JLabel("© 2024  EMS Project", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footer.setForeground(new Color(80, 110, 150));
        footer.setBounds(0, 380, 700, 25);
        bg.add(footer);

        setVisible(true);

        Timer timer = new Timer(40, null);
        timer.addActionListener(e -> {
            int val = progress.getValue();
            if (val < 100) {
                progress.setValue(val + 2);
            } else {
                timer.stop();
                dispose();
                new Login();
            }
        });
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Splash::new);
    }
}