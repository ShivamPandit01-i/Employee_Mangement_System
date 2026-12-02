package employee.management.system;

import java.sql.*;

public class conn {

    public Connection c;
    public Statement s;

    public conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/employeemanagement"
                    + "?useSSL=false&serverTimezone=UTC"
                    + "&allowPublicKeyRetrieval=true";

            c = DriverManager.getConnection(
                    url,
                    "root",
                    "sql@003"
            );

            s = c.createStatement();

            System.out.println("MySQL connected successfully!");

        } catch (Exception e) {
            c = null;
            s = null;

            System.out.println("MySQL connection failed:");
            e.printStackTrace();
        }
    }

    public void close() {
        try {
            if (s != null) {
                s.close();
            }

            if (c != null) {
                c.close();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}