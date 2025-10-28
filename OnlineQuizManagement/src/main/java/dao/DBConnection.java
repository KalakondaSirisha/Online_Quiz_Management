package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    static Connection con;

    public static Connection getConn() {
        try {
            if (con == null || con.isClosed()) {
                // Load MySQL JDBC driver
                Class.forName("com.mysql.cj.jdbc.Driver");

                // Update connection details to your database
                con = DriverManager.getConnection(
                		"jdbc:mysql://localhost:3306/onlinequizmanagement?useSSL=false&allowPublicKeyRetrieval=true",
                        "root",      // your MySQL username
                        "" // your MySQL password (empty string if none)
                );

                System.out.println("✅ MySQL connection established successfully.");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Database connection failed.");
            e.printStackTrace();
        }
        return con;
    }
}