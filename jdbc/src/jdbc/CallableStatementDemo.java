package jdbc;

import java.sql.*;

public class CallableStatementDemo {

    public static void main(String args[]) {

        try {

            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/hrdb",
                    "hr",
                    "hr");

            System.out.println("Connection Established Successfully");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT empno FROM emp");

            System.out.println("----------------------------------------");
            System.out.println("EmpNo\tEName\tNet Salary");
            System.out.println("----------------------------------------");

            while(rs.next()) {

                int empno = rs.getInt("empno");

                PreparedStatement ps =
                        con.prepareStatement(
                                "SELECT * FROM getnetsalary(?)");

                ps.setInt(1, empno);

                ResultSet rs2 = ps.executeQuery();

                if(rs2.next()) {

                    System.out.println(
                            empno + "\t" +
                            rs2.getString("ename") + "\t" +
                            rs2.getDouble("netsalary"));
                }

                rs2.close();
                ps.close();
            }

            rs.close();
            st.close();
            con.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }

    }

}