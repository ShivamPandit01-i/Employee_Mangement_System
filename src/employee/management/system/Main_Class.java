package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Main_Class extends JFrame {

    Main_Class() {
        setTitle("EMS — Dashboard");
        setSize(900, 580);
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
                        0, 0, new Color(13, 27, 55),
                        getWidth(), getHeight(), new Color(22, 45, 80)
                );

                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        bg.setLayout(null);
        bg.setBounds(0, 0, 900, 580);
        add(bg);

        // Header
        JPanel header = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;
                g2.setColor(new Color(255, 255, 255, 12));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        header.setLayout(null);
        header.setOpaque(false);
        header.setBounds(0, 0, 900, 70);
        bg.add(header);

        JLabel appIcon = new JLabel("👥");
        appIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        appIcon.setBounds(24, 16, 45, 42);
        header.add(appIcon);

        JLabel appTitle = new JLabel("Employee Management System");
        appTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        appTitle.setForeground(Color.WHITE);
        appTitle.setBounds(70, 18, 400, 34);
        header.add(appTitle);

        // Employee count
        String countText = "-- employees";
        conn c = new conn();

        try {
            if (c.c != null) {
                try (ResultSet rs = c.s.executeQuery(
                        "SELECT COUNT(*) FROM employee"
                )) {
                    if (rs.next()) {
                        countText = rs.getInt(1) + " employees";
                    }
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            c.close();
        }

        JLabel countBadge = new JLabel(countText);
        countBadge.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        countBadge.setForeground(new Color(100, 170, 255));
        countBadge.setHorizontalAlignment(SwingConstants.RIGHT);
        countBadge.setBounds(550, 24, 160, 25);
        header.add(countBadge);

        // Logout button
        JButton btnLogout = makeTextBtn("Logout");
        btnLogout.setBounds(730, 20, 80, 32);
        header.add(btnLogout);

        btnLogout.addActionListener(e -> {
            dispose();
            new Login();
        });

        // Exit button
        JButton btnExit = makeTextBtn("Exit");
        btnExit.setBounds(820, 20, 60, 32);
        header.add(btnExit);

        btnExit.addActionListener(e -> System.exit(0));

        // Welcome label
        JLabel welcome = new JLabel("What would you like to do?");
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        welcome.setForeground(new Color(130, 170, 220));
        welcome.setBounds(40, 90, 400, 30);
        bg.add(welcome);

        // Dashboard cards
        makeCard(
                bg,
                "➕",
                "Add Employee",
                "Register a new employee",
                new Color(52, 152, 219),
                40, 140,
                () -> {
                    dispose();
                    new AddEmployee();
                }
        );

        makeCard(
                bg,
                "👁",
                "View Employees",
                "Browse all employee records",
                new Color(46, 204, 113),
                480, 140,
                () -> {
                    dispose();
                    new ViewEmployee();
                }
        );

        makeCard(
                bg,
                "✏",
                "Update Employee",
                "Edit employee information",
                new Color(230, 126, 34),
                40, 330,
                () -> {
                    dispose();
                    new UpdateEmployee();
                }
        );

        makeCard(
                bg,
                "🗑",
                "Remove Employee",
                "Delete an employee record",
                new Color(231, 76, 60),
                480, 330,
                () -> {
                    dispose();
                    new RemoveEmployee();
                }
        );

        setVisible(true);
    }

    private void makeCard(
            JPanel parent,
            String icon,
            String title,
            String sub,
            Color accent,
            int x,
            int y,
            Runnable action) {

        JPanel card = new JPanel() {

            private boolean hover = false;

            {
                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        hover = true;
                        repaint();
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        hover = false;
                        repaint();
                    }

                    @Override
                    public void mouseClicked(MouseEvent e) {
                        if (SwingUtilities.isLeftMouseButton(e)) {
                            action.run();
                        }
                    }
                });

                setCursor(Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                ));
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(
                        hover
                                ? new Color(255, 255, 255, 28)
                                : new Color(255, 255, 255, 16)
                );

                g2.fillRoundRect(
                        0, 0, getWidth(), getHeight(), 16, 16
                );

                g2.setColor(accent.darker());
                g2.setStroke(new BasicStroke(hover ? 2f : 1f));

                g2.drawRoundRect(
                        0, 0,
                        getWidth() - 1,
                        getHeight() - 1,
                        16, 16
                );

                g2.setColor(accent);
                g2.fillRoundRect(
                        0, 0, getWidth(), 5, 4, 4
                );
            }
        };

        card.setLayout(null);
        card.setOpaque(false);
        card.setBounds(x, y, 380, 160);
        parent.add(card);

        JLabel ico = new JLabel(icon, SwingConstants.CENTER);
        ico.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 40));
        ico.setBounds(20, 25, 60, 55);
        card.add(ico);

        JLabel lTitle = new JLabel(title);
        lTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lTitle.setForeground(Color.WHITE);
        lTitle.setBounds(90, 35, 270, 28);
        card.add(lTitle);

        JLabel lSub = new JLabel(sub);
        lSub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lSub.setForeground(new Color(160, 200, 240));
        lSub.setBounds(90, 65, 270, 22);
        card.add(lSub);

        JLabel arrow = new JLabel("→");
        arrow.setFont(new Font("Segoe UI", Font.BOLD, 18));
        arrow.setForeground(accent);
        arrow.setBounds(330, 110, 30, 30);
        card.add(arrow);

        // Make the card's child components clickable too
        MouseAdapter cardClick = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (SwingUtilities.isLeftMouseButton(e)) {
                    action.run();
                }
            }
        };

        ico.addMouseListener(cardClick);
        lTitle.addMouseListener(cardClick);
        lSub.addMouseListener(cardClick);
        arrow.addMouseListener(cardClick);
    }

    private JButton makeTextBtn(String text) {
        JButton btn = new JButton(text);

        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setForeground(new Color(150, 190, 240));
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(
                Cursor.HAND_CURSOR
        ));

        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main_Class::new);
    }
}