package jdbc;

import java.sql.*;
import java.time.LocalDate;

public class DeleteStudent {

    Connection con;

    public DeleteStudent() {

        try {

            Class.forName("org.postgresql.Driver");

            con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/hrdb",
                    "hr",
                    "hr");

            System.out.println("Connection Successful");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    public void deleteStudent(int rollno) {

        try {

            // Read student details
            String select = "SELECT * FROM student WHERE rollno=?";

            PreparedStatement ps1 = con.prepareStatement(select);

            ps1.setInt(1, rollno);

            ResultSet rs = ps1.executeQuery();

            if(rs.next()) {

                // Store in StudentLog
                String insertLog =
                        "INSERT INTO studentlog VALUES(?,?,?,?)";

                PreparedStatement ps2 =
                        con.prepareStatement(insertLog);

                ps2.setInt(1, rs.getInt("rollno"));
                ps2.setString(2, rs.getString("studentname"));
                ps2.setString(3, rs.getString("standard"));
                ps2.setDate(4,
                        Date.valueOf(LocalDate.now()));

                ps2.executeUpdate();

                // Delete Student
                String delete =
                        "DELETE FROM student WHERE rollno=?";

                PreparedStatement ps3 =
                        con.prepareStatement(delete);

                ps3.setInt(1, rollno);

                int i = ps3.executeUpdate();

                if(i>0)

                    System.out.println("Student Deleted Successfully");

            }

            else {

                System.out.println("Student Not Found");

            }

        }

        catch(Exception e) {

            System.out.println(e);

        }

    }

}

