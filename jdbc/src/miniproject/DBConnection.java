package miniproject;



import java.sql.*;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("org.postgresql.Driver");

            con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/hrdb",
                    "hr",
                    "hr");

            Statement st = con.createStatement();

            // Create table
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS users(" +
                    "userid VARCHAR(200) PRIMARY KEY," +
                    "password VARCHAR(200)," +
                    "name VARCHAR(200)," +
                    "incorrectattempts INT," +
                    "lockstatus INT," +
                    "usertype VARCHAR(200))");

            // Insert sample records
            st.executeUpdate(
                    "INSERT INTO users(userid,password,name,incorrectattempts,lockstatus,usertype) VALUES" +
                    "('AB1001','AB1001','Hari',0,0,'Admin')," +
                    "('TA1002','TA1002','Prasath',0,0,'Employee')," +
                    "('RS1003','RS1003','Ganesh',0,0,'Employee')" +
                    " ON CONFLICT (userid) DO NOTHING");

        }

        catch(Exception e) {

            e.printStackTrace();

        }

        return con;

    }

}