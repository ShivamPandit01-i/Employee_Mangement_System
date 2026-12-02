package employee.management.system;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class ViewEmployee extends JFrame implements ActionListener {

    private JTable table;
    private JTextField tfSearch;
    private JButton btnSearch, btnRefresh, btnUpdate, btnBack;

    ViewEmployee() {
        setTitle("WorkSphere — View Employees");
        setSize(980, 620);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel bg = buildBg(980, 620);
        add(bg);

        JLabel heading = new JLabel("All Employees");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(Color.WHITE);
        heading.setBounds(30, 18, 300, 35);
        bg.add(heading);

        tfSearch = new JTextField();
        tfSearch.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tfSearch.setForeground(Color.WHITE);
        tfSearch.setBackground(new Color(30, 58, 100));
        tfSearch.setCaretColor(Color.WHITE);
        tfSearch.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(70, 110, 160), 1, true),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
        tfSearch.setBounds(30, 65, 280, 36);
        bg.add(tfSearch);

        btnSearch = makeBtn("Search", new Color(52, 152, 219));
        btnRefresh = makeBtn("All", new Color(46, 160, 100));
        btnUpdate = makeBtn("✏ Update", new Color(230, 126, 34));
        btnBack = makeBtn("← Back", new Color(80, 100, 130));

        btnSearch.setBounds(320, 65, 100, 36);
        btnRefresh.setBounds(430, 65, 80, 36);
        btnUpdate.setBounds(700, 65, 120, 36);
        btnBack.setBounds(830, 65, 100, 36);

        btnSearch.addActionListener(this);
        btnRefresh.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnBack.addActionListener(this);

        bg.add(btnSearch);
        bg.add(btnRefresh);
        bg.add(btnUpdate);
        bg.add(btnBack);

        table = new JTable();
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(30);
        table.setBackground(new Color(20, 40, 75));
        table.setForeground(Color.WHITE);
        table.setGridColor(new Color(50, 80, 130));
        table.setSelectionBackground(new Color(52, 130, 200));
        table.setSelectionForeground(Color.WHITE);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(new Color(30, 60, 110));
        header.setForeground(new Color(150, 200, 255));

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 118, 940, 460);
        scroll.setBorder(
                BorderFactory.createLineBorder(new Color(50, 80, 140), 1)
        );
        scroll.getViewport().setBackground(new Color(20, 40, 75));
        bg.add(scroll);

        loadAllEmployees();
        setVisible(true);
    }

    private void loadAllEmployees() {
        conn c = new conn();

        try {
            ResultSet rs = c.s.executeQuery(
                    "SELECT * FROM employee"
            );

            displayResultSet(rs);

        } catch (Exception e) {
            e.printStackTrace();

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load employee data!\n\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } finally {
            c.close();
        }
    }

    private void displayResultSet(ResultSet rs) throws SQLException {

        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();

        String[] columnNames = new String[columnCount];

        for (int i = 0; i < columnCount; i++) {
            columnNames[i] = metaData.getColumnName(i + 1);
        }

        DefaultTableModel model =
                new DefaultTableModel(columnNames, 0);

        while (rs.next()) {
            Object[] row = new Object[columnCount];

            for (int i = 0; i < columnCount; i++) {
                row[i] = rs.getObject(i + 1);
            }

            model.addRow(row);
        }

        table.setModel(model);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnRefresh) {

            loadAllEmployees();
            tfSearch.setText("");

        } else if (e.getSource() == btnSearch) {

            String keyword = tfSearch.getText().trim();

            if (keyword.isEmpty()) {
                loadAllEmployees();
                return;
            }

            conn c = new conn();

            try {
                String query =
                        "SELECT * FROM employee " +
                        "WHERE empId = ? OR name LIKE ?";

                PreparedStatement ps =
                        c.c.prepareStatement(query);

                ps.setString(1, keyword);
                ps.setString(2, "%" + keyword + "%");

                ResultSet rs = ps.executeQuery();

                displayResultSet(rs);

            } catch (Exception ex) {
                ex.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        "Search failed!\n\n" + ex.getMessage(),
                        "Search Error",
                        JOptionPane.ERROR_MESSAGE
                );

            } finally {
                c.close();
            }

        } else if (e.getSource() == btnUpdate) {

            int row = table.getSelectedRow();

            if (row < 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please select an employee first!",
                        "No Selection",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            String empId =
                    table.getValueAt(row, 0).toString();

            dispose();

            new UpdateEmployee(empId);

        } else if (e.getSource() == btnBack) {

            dispose();

            new Main_Class();
        }
    }

    private JPanel buildBg(int w, int h) {

        JPanel p = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setPaint(
                        new GradientPaint(
                                0, 0,
                                new Color(13, 27, 55),
                                w, h,
                                new Color(22, 45, 80)
                        )
                );

                g2.fillRect(0, 0, w, h);
            }
        };

        p.setLayout(null);
        p.setBounds(0, 0, w, h);

        return p;
    }

    private JButton makeBtn(String text, Color color) {

        JButton btn = new JButton(text) {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g;

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                if (getModel().isPressed()) {
                    g2.setColor(color.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(color.brighter());
                } else {
                    g2.setColor(color);
                }

                g2.fillRoundRect(
                        0, 0,
                        getWidth(), getHeight(),
                        10, 10
                );

                g2.setColor(Color.WHITE);
                g2.setFont(
                        new Font("Segoe UI", Font.BOLD, 12)
                );

                FontMetrics fm = g2.getFontMetrics();

                g2.drawString(
                        getText(),
                        (getWidth() - fm.stringWidth(getText())) / 2,
                        (getHeight() + fm.getAscent() - fm.getDescent()) / 2
                );
            }
        };

        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ViewEmployee::new);
    }
}