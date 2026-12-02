package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateEmployee extends JFrame implements ActionListener {

    private JTextField tfSalary, tfAddress, tfPhone, tfEmail, tfEducation, tfDesignation;
    private JLabel lblName, lblFname, lblDob, lblEmpId;
    private JButton btnUpdate, btnBack;
    private String empId;

    UpdateEmployee(String empId) {
        this.empId = empId;
        buildUI();
        loadData(empId);
    }

    UpdateEmployee() {
        String id = JOptionPane.showInputDialog(
                null,
                "Enter Employee ID to update:",
                "Update Employee",
                JOptionPane.QUESTION_MESSAGE
        );

        if (id == null || id.trim().isEmpty()) {
            new Main_Class();
            return;
        }

        this.empId = id.trim();
        buildUI();
        loadData(this.empId);
    }

    private void buildUI() {
        setTitle("EMS — Update Employee");
        setSize(820, 520);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel bg = buildBg(820, 520);
        add(bg);

        JLabel heading = new JLabel("Update Employee Details");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(Color.WHITE);
        heading.setBounds(30, 18, 400, 35);
        bg.add(heading);

        JLabel note = new JLabel("Greyed fields are read-only");
        note.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        note.setForeground(new Color(100, 140, 180));
        note.setBounds(30, 52, 400, 20);
        bg.add(note);

        JSeparator sep = new JSeparator();
        sep.setBounds(20, 80, 770, 1);
        sep.setForeground(new Color(60, 90, 140));
        bg.add(sep);

        int lx1 = 30, fx1 = 200;
        int lx2 = 430, fx2 = 600;
        int fw = 190, fh = 36;

        lblEmpId = addReadRow(bg, "Employee ID", lx1, fx1, 100, fw, fh);
        lblName  = addReadRow(bg, "Name", lx2, fx2, 100, fw, fh);
        lblFname = addReadRow(bg, "Father's Name", lx1, fx1, 150, fw, fh);
        lblDob   = addReadRow(bg, "Date of Birth", lx2, fx2, 150, fw, fh);

        tfSalary      = addEditRow(bg, "Salary (₹)", lx1, fx1, 210, fw, fh);
        tfPhone       = addEditRow(bg, "Phone", lx2, fx2, 210, fw, fh);
        tfEmail       = addEditRow(bg, "Email", lx1, fx1, 260, fw, fh);
        tfAddress     = addEditRow(bg, "Address", lx2, fx2, 260, fw, fh);
        tfEducation   = addEditRow(bg, "Education", lx1, fx1, 310, fw, fh);
        tfDesignation = addEditRow(bg, "Designation", lx2, fx2, 310, fw, fh);

        btnUpdate = makeBtn("Save Changes", new Color(46, 160, 100));
        btnUpdate.setBounds(200, 400, 180, 44);
        btnUpdate.addActionListener(this);
        bg.add(btnUpdate);

        btnBack = makeBtn("← Cancel", new Color(80, 100, 130));
        btnBack.setBounds(400, 400, 130, 44);
        btnBack.addActionListener(this);
        bg.add(btnBack);

        setVisible(true);
    }

    private void loadData(String id) {
        conn c = new conn();

        String query = "SELECT * FROM employee WHERE empId = ?";

        try (PreparedStatement ps = c.c.prepareStatement(query)) {
            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    lblEmpId.setText(rs.getString("empId"));
                    lblName.setText(rs.getString("name"));
                    lblFname.setText(rs.getString("fname"));
                    lblDob.setText(rs.getString("dob"));

                    tfSalary.setText(rs.getString("salary"));
                    tfAddress.setText(rs.getString("address"));
                    tfPhone.setText(rs.getString("phone"));
                    tfEmail.setText(rs.getString("email"));
                    tfEducation.setText(rs.getString("education"));
                    tfDesignation.setText(rs.getString("designation"));
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "Employee ID not found: " + id,
                            "Not Found",
                            JOptionPane.WARNING_MESSAGE
                    );
                    dispose();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load employee details: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        } finally {
            c.close();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBack) {
            dispose();
            new Main_Class();
            return;
        }

        String salary = tfSalary.getText().trim();
        String phone = tfPhone.getText().trim();
        String email = tfEmail.getText().trim();

        if (salary.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Salary, Phone and Email cannot be empty!",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!salary.matches("\\d+(\\.\\d{1,2})?")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Salary must be a valid number!",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!phone.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Phone must be 10 digits!",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid email!",
                    "Validation",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        conn c = new conn();

        String query = "UPDATE employee SET salary=?, address=?, phone=?, email=?, "
                + "education=?, designation=? WHERE empId=?";

        try (PreparedStatement ps = c.c.prepareStatement(query)) {
            ps.setString(1, salary);
            ps.setString(2, tfAddress.getText().trim());
            ps.setString(3, phone);
            ps.setString(4, email);
            ps.setString(5, tfEducation.getText().trim());
            ps.setString(6, tfDesignation.getText().trim());
            ps.setString(7, empId);

            int rowsUpdated = ps.executeUpdate();

            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Employee updated successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );
                dispose();
                new Main_Class();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "No employee record was updated. Please check the Employee ID.",
                        "Update Failed",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Update failed: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        } finally {
            c.close();
        }
    }

    private JLabel addReadRow(
            JPanel bg, String label, int lx, int fx, int y, int fw, int fh) {

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(new Color(150, 190, 240));
        lbl.setBounds(lx, y, 160, fh);
        bg.add(lbl);

        JLabel val = new JLabel("—");
        val.setFont(new Font("Segoe UI", Font.BOLD, 13));
        val.setForeground(new Color(200, 220, 255));
        val.setBounds(fx, y, fw, fh);
        bg.add(val);

        return val;
    }

    private JTextField addEditRow(
            JPanel bg, String label, int lx, int fx, int y, int fw, int fh) {

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(new Color(150, 190, 240));
        lbl.setBounds(lx, y, 160, fh);
        bg.add(lbl);

        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setForeground(Color.WHITE);
        tf.setBackground(new Color(30, 58, 100));
        tf.setCaretColor(Color.WHITE);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 110, 160), 1, true),
                BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
        tf.setBounds(fx, y, fw, fh);
        bg.add(tf);

        return tf;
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

                g2.setPaint(new GradientPaint(
                        0, 0, new Color(13, 27, 55),
                        w, h, new Color(22, 45, 80)
                ));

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

                g2.setColor(
                        getModel().isPressed() ? color.darker()
                        : getModel().isRollover() ? color.brighter()
                        : color
                );

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 13));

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
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UpdateEmployee("EMP001"));
    }
}