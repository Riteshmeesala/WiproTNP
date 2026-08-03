package jdbc;


import java.sql.*;

public class EmpSalDetails {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/hrdb";
        String username = "hr";
        String password = "hr";  
 
        try {

            
            Class.forName("org.postgresql.Driver");

           
            Connection con = DriverManager.getConnection(url, username, password);

           
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT ename, job, sal, comm FROM emp WHERE sal > 1000 AND sal < 2000"
            );

            System.out.println("ENAME\tJOB\t\tSAL\tCOMM");

            while (rs.next()) {

                String ename = rs.getString("ename");
                String job = rs.getString("job");
                double sal = rs.getDouble("sal");
                double comm = rs.getDouble("comm");

                System.out.println(ename + "\t" + job + "\t" + sal + "\t" + comm);
            }

            rs.close();
            st.close();
            con.close();

            System.out.println("\nConnection Closed Successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}