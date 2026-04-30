package employee.management.system;

import java.awt.Component;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class conn {

    public Connection connection;
    public Statement statement;

    private static final String URL      = "jdbc:mysql://localhost:3306/employeemanagement?useSSL=false&serverTimezone=UTC";
    private static final String USER     = "root";
    private static final String PASSWORD = "Admin@003";

    public conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            statement  = connection.createStatement();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    (Component) null,
                    "Database Connection Failed!\n\nMake sure MySQL is running and\nthe database 'employeemanagement' exists.\n\nError: " + e.getMessage(),
                    "Connection Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void close() {
        try {
            if (statement  != null && !statement.isClosed())  statement.close();
            if (connection != null && !connection.isClosed()) connection.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}