package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddEmployee extends JFrame implements ActionListener {

    private JTextField tfName, tfFname, tfDob, tfSalary, tfEmail;
    private JTextField tfPhone, tfAddress, tfAadhar, tfEducation, tfDesignation;
    private JButton btnSubmit, btnCancel;

    AddEmployee() {
        setTitle("EMS — Add Employee");
        setSize(820, 520);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel bg = buildBg(820, 520);
        add(bg);

        JLabel heading = new JLabel("Add New Employee");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 22));
        heading.setForeground(Color.WHITE);
        heading.setBounds(30, 20, 400, 35);
        bg.add(heading);

        JLabel sub = new JLabel("Fill in all details below");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        sub.setForeground(new Color(130, 170, 220));
        sub.setBounds(30, 55, 300, 22);
        bg.add(sub);

        JSeparator sep = new JSeparator();
        sep.setBounds(20, 85, 770, 1);
        sep.setForeground(new Color(60, 90, 140));
        bg.add(sep);

        int lx1 = 30, fx1 = 180;
        int lx2 = 430, fx2 = 580;
        int fw = 210, fh = 36;

        tfName = addRow(bg, "Name *", lx1, fx1, 105, fw, fh);
        tfFname = addRow(bg, "Father's Name *", lx2, fx2, 105, fw, fh);
        tfDob = addRow(bg, "DOB (YYYY-MM-DD)", lx1, fx1, 155, fw, fh);
        tfSalary = addRow(bg, "Salary (₹) *", lx2, fx2, 155, fw, fh);
        tfPhone = addRow(bg, "Phone *", lx1, fx1, 205, fw, fh);
        tfEmail = addRow(bg, "Email *", lx2, fx2, 205, fw, fh);
        tfAddress = addRow(bg, "Address", lx1, fx1, 255, fw, fh);
        tfAadhar = addRow(bg, "Aadhar No.", lx2, fx2, 255, fw, fh);
        tfEducation = addRow(bg, "Education", lx1, fx1, 305, fw, fh);
        tfDesignation = addRow(bg, "Designation", lx2, fx2, 305, fw, fh);

        JLabel hint = new JLabel(
                "* Required fields  |  EmpID will be auto-generated"
        );
        hint.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        hint.setForeground(new Color(100, 140, 190));
        hint.setBounds(30, 352, 500, 20);
        bg.add(hint);

        btnSubmit = makeBtn("Add Employee", new Color(52, 152, 219));
        btnSubmit.setBounds(200, 395, 180, 44);
        btnSubmit.addActionListener(this);
        bg.add(btnSubmit);

        btnCancel = makeBtn("Cancel", new Color(100, 100, 120));
        btnCancel.setBounds(400, 395, 120, 44);
        btnCancel.addActionListener(this);
        bg.add(btnCancel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == btnCancel) {
            dispose();
            new Main_Class();
            return;
        }

        String name = tfName.getText().trim();
        String fname = tfFname.getText().trim();
        String salary = tfSalary.getText().trim();
        String email = tfEmail.getText().trim();
        String phone = tfPhone.getText().trim();

        if (name.isEmpty() || fname.isEmpty()
                || salary.isEmpty() || email.isEmpty()
                || phone.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all required (*) fields!",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!salary.matches("\\d+(\\.\\d{1,2})?")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Salary must be a valid number!",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address!",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!phone.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(
                    this,
                    "Phone must be exactly 10 digits!",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        conn c = new conn();

        if (c.c == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Database connection failed. Please check MySQL.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
            c.close();
            return;
        }

        try {
            String empId = generateEmployeeId(c.c);

            String query =
                    "INSERT INTO employee "
                    + "(empId, name, fname, dob, salary, email, phone, "
                    + "address, aadhar, education, designation) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            try (PreparedStatement ps = c.c.prepareStatement(query)) {

                ps.setString(1, empId);
                ps.setString(2, name);
                ps.setString(3, fname);
                ps.setString(4, tfDob.getText().trim());
                ps.setString(5, salary);
                ps.setString(6, email);
                ps.setString(7, phone);
                ps.setString(8, tfAddress.getText().trim());
                ps.setString(9, tfAadhar.getText().trim());
                ps.setString(10, tfEducation.getText().trim());
                ps.setString(11, tfDesignation.getText().trim());

                ps.executeUpdate();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Employee added successfully!\nEmployee ID: " + empId,
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();
            new Main_Class();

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

    private String generateEmployeeId(Connection connection)
            throws SQLException {

        String query =
                "SELECT empId FROM employee "
                + "WHERE empId REGEXP '^EMP[0-9]+$' "
                + "ORDER BY CAST(SUBSTRING(empId, 4) AS UNSIGNED) DESC "
                + "LIMIT 1";

        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            if (rs.next()) {
                String lastId = rs.getString("empId");
                int lastNumber = Integer.parseInt(lastId.substring(3));

                return String.format("EMP%03d", lastNumber + 1);
            }
        }

        return "EMP001";
    }

    private JTextField addRow(
            JPanel bg,
            String label,
            int lx,
            int fx,
            int y,
            int fw,
            int fh) {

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
                BorderFactory.createLineBorder(
                        new Color(70, 110, 160), 1, true
                ),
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
                        0, 0,
                        new Color(13, 27, 55),
                        w, h,
                        new Color(22, 45, 80)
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
                        getModel().isPressed()
                                ? color.darker()
                                : getModel().isRollover()
                                ? color.brighter()
                                : color
                );

                g2.fillRoundRect(
                        0, 0,
                        getWidth(), getHeight(),
                        10, 10
                );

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
        btn.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AddEmployee::new);
    }
}