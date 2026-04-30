package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RemoveEmployee extends JFrame implements ActionListener {

    private JComboBox<String> cbEmpId;
    private JLabel            lblName, lblPhone, lblEmail, lblDesig;
    private JButton           btnDelete, btnBack;

    RemoveEmployee() {
        setTitle("EMS — Remove Employee");
        setSize(700, 420);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel bg = buildBg(700, 420);
        add(bg);

        JLabel heading = new JLabel("Remove Employee");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(Color.WHITE);
        heading.setBounds(30, 18, 400, 35);
        bg.add(heading);

        JLabel warn = new JLabel("⚠  This action cannot be undone");
        warn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        warn.setForeground(new Color(230, 120, 80));
        warn.setBounds(30, 52, 400, 22);
        bg.add(warn);

        JSeparator sep = new JSeparator();
        sep.setBounds(20, 82, 650, 1);
        sep.setForeground(new Color(60, 90, 140));
        bg.add(sep);

        JLabel lblId = new JLabel("Select Employee ID");
        lblId.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblId.setForeground(new Color(150, 190, 240));
        lblId.setBounds(30, 100, 200, 36);
        bg.add(lblId);

        cbEmpId = new JComboBox<>();
        cbEmpId.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cbEmpId.setBackground(new Color(25, 50, 90));
        cbEmpId.setForeground(Color.WHITE);
        cbEmpId.setBounds(230, 100, 200, 36);
        bg.add(cbEmpId);
        loadEmpIds();
        cbEmpId.addActionListener(e -> loadDetails((String) cbEmpId.getSelectedItem()));

        lblName  = addInfoRow(bg, "Name",        30, 155);
        lblPhone = addInfoRow(bg, "Phone",        30, 200);
        lblEmail = addInfoRow(bg, "Email",        30, 245);
        lblDesig = addInfoRow(bg, "Designation",  30, 290);

        if (cbEmpId.getItemCount() > 0)
            loadDetails((String) cbEmpId.getSelectedItem());

        btnDelete = makeBtn("Delete Employee", new Color(200, 60, 50));
        btnDelete.setBounds(130, 340, 190, 44);
        btnDelete.addActionListener(this);
        bg.add(btnDelete);

        btnBack = makeBtn("← Cancel", new Color(80, 100, 130));
        btnBack.setBounds(340, 340, 130, 44);
        btnBack.addActionListener(this);
        bg.add(btnBack);

        setVisible(true);
    }

    private void loadEmpIds() {
        conn c = new conn();
        try {
            ResultSet rs = c.statement.executeQuery("SELECT empId FROM employee ORDER BY empId");
            while (rs.next()) cbEmpId.addItem(rs.getString("empId"));
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            c.close();
        }
    }

    private void loadDetails(String id) {
        if (id == null || id.isEmpty()) return;
        conn c = new conn();
        try {
            PreparedStatement ps = c.connection.prepareStatement(
                    "SELECT name, phone, email, designation FROM employee WHERE empId = ?");
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                lblName .setText(rs.getString("name"));
                lblPhone.setText(rs.getString("phone"));
                lblEmail.setText(rs.getString("email"));
                lblDesig.setText(rs.getString("designation"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            c.close();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBack) { dispose(); new Main_Class(); return; }

        String id = (String) cbEmpId.getSelectedItem();
        if (id == null || id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select an employee!", "No selection", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete employee " + id + " (" + lblName.getText() + ")?\nThis cannot be undone!",
                "Confirm Delete", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;

        conn c = new conn();
        try {
            PreparedStatement ps = c.connection.prepareStatement(
                    "DELETE FROM employee WHERE empId = ?");
            ps.setString(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Employee deleted successfully!", "Done", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            new Main_Class();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Delete failed: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            c.close();
        }
    }

    private JLabel addInfoRow(JPanel bg, String label, int x, int y) {
        JLabel key = new JLabel(label + ":");
        key.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        key.setForeground(new Color(130, 170, 210));
        key.setBounds(x, y, 150, 30);
        bg.add(key);

        JLabel val = new JLabel("—");
        val.setFont(new Font("Segoe UI", Font.BOLD, 13));
        val.setForeground(Color.WHITE);
        val.setBounds(x + 170, y, 350, 30);
        bg.add(val);
        return val;
    }

    private JPanel buildBg(int w, int h) {
        JPanel p = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, new Color(13,27,55), w, h, new Color(22,45,80)));
                g2.fillRect(0, 0, w, h);
            }
        };
        p.setLayout(null);
        p.setBounds(0, 0, w, h);
        return p;
    }

    private JButton makeBtn(String text, Color color) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isPressed() ? color.darker()
                        : getModel().isRollover() ? color.brighter() : color);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 13));
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(getText(),
                        (getWidth()-fm.stringWidth(getText()))/2,
                        (getHeight()+fm.getAscent()-fm.getDescent())/2);
            }
        };
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RemoveEmployee::new);
    }
}