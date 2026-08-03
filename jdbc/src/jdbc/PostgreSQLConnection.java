package jdbc;

import java.sql.*;

public class PostgreSQLConnection {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/hrdb";
        String username = "hr";
        String password = "hr";

        try {

            // Load PostgreSQL JDBC Driver
            Class.forName("org.postgresql.Driver");

            // Establish Connection
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Connection Established Successfully");

            // Close Connection
            con.close();

        } catch (Exception e) {
            System.out.println("Connection could not be established");
            System.out.println("Exception: " + e.getMessage());
        }
    }
}