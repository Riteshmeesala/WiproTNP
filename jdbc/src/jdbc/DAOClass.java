package jdbc;

import java.sql.*;

public class DAOClass {

    Connection con;

    public DAOClass() {

        try {

            Class.forName("org.postgresql.Driver");

            con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/hrdb",
                    "hr",
                    "hr");

            System.out.println("Connection Established Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // INSERT
    public void insert(int rollno, String name, String dob, double fee) {

        try {

            String sql = "INSERT INTO student VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, rollno);
            ps.setString(2, name);
            ps.setDate(3, Date.valueOf(dob));
            ps.setDouble(4, fee);

            int i = ps.executeUpdate();

            if (i > 0)
                System.out.println("Record Inserted Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DELETE
    public void delete(int rollno) {

        try {

            String sql = "DELETE FROM student WHERE rollno=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, rollno);

            int i = ps.executeUpdate();

            if (i > 0)
                System.out.println("Record Deleted Successfully");
            else
                System.out.println("Record Not Found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // MODIFY
    public void modify(int rollno, double fee) {

        try {

            String sql = "UPDATE student SET fee=? WHERE rollno=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, fee);
            ps.setInt(2, rollno);

            int i = ps.executeUpdate();

            if (i > 0)
                System.out.println("Record Updated Successfully");
            else
                System.out.println("Record Not Found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DISPLAY
    public void display(Integer rollno) {

        try {

            PreparedStatement ps;

            if (rollno == null) {

                ps = con.prepareStatement("SELECT * FROM student");

            } else {

                ps = con.prepareStatement("SELECT * FROM student WHERE rollno=?");
                ps.setInt(1, rollno);

            }

            ResultSet rs = ps.executeQuery();

            System.out.println("-----------------------------------------------");
            System.out.printf("%-10s %-15s %-15s %-10s\n",
                    "RollNo", "Name", "DOB", "Fee");
            System.out.println("-----------------------------------------------");

            while (rs.next()) {

                System.out.printf("%-10d %-15s %-15s %-10.2f\n",
                        rs.getInt("rollno"),
                        rs.getString("name"),
                        rs.getDate("dob"),
                        rs.getDouble("fee"));
            }

            System.out.println("-----------------------------------------------");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}