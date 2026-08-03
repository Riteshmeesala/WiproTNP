package jdbc;

import java.sql.*;

public class DisplayStudent {

    Connection con;

    public DisplayStudent() {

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

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.printf("%-10d %-15s %-15s %-10.2f\n",
                        rs.getInt("rollno"),
                        rs.getString("name"),
                        rs.getDate("dob"),
                        rs.getDouble("fee"));
            }

            if (!found)
                System.out.println("No Records Found");

            System.out.println("-----------------------------------------------");

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    public static void main(String args[]) {

        DisplayStudent ds = new DisplayStudent();

        if (args.length == 1) {

            ds.display(Integer.parseInt(args[0]));

        } else {

            ds.display(null);

        }
    }
}