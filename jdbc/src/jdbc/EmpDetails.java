package jdbc;



import java.sql.*;

public class EmpDetails {

    public static void main(String[] args) {

        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/hrdb",
                    "hr",
                    "hr");

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM emp");

            System.out.println("EMPNO\tENAME");

            while (rs.next()) {
                System.out.println(rs.getInt("empno") + "\t" + rs.getString("ename"));
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}