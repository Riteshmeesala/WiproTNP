package jdbc;

import java.sql.*;

public class UpdateFee {

    Connection con;

    public UpdateFee() {

        try {

            Class.forName("org.postgresql.Driver");

            con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/hrdb",
                    "hr",
                    "hr");

            System.out.println("Connection Established Successfully");

        }

        catch(Exception e) {

            e.printStackTrace();

        }

    }

    public void updateFee(int rollno,double fee) {

        try {

            String sql="UPDATE student SET fee=? WHERE rollno=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setDouble(1,fee);

            ps.setInt(2,rollno);

            int i=ps.executeUpdate();

            if(i>0)

                System.out.println("Fee Updated Successfully");

            else

                System.out.println("Student Record Not Found");

        }

        catch(Exception e) {

            System.out.println(e);

        }

    }

}