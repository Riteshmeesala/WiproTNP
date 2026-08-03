package miniproject;


import java.util.ArrayList;
import java.sql.*;

public class UserDAO {

    public String getUserType(String userID) {

        String type = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT usertype FROM users WHERE userid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, userID);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                type = rs.getString("usertype");

            }
            else {

                type = "User Not Found";

            }

            rs.close();
            ps.close();
            con.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }

        return type;

    }
  /*  public String getIncorrectAttempts(String userID) {

        String result = "";

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT incorrectattempts FROM users WHERE userid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, userID);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                int attempts = rs.getInt("incorrectattempts");

                if(attempts == 0)
                    result = "No Incorrect Attempt";
                else if(attempts == 1)
                    result = "One Time";
                else
                    result = "Incorrect Attempt Exceeded";

            } else {

                result = "User Not Found";

            }

            rs.close();
            ps.close();
            con.close();

        } catch(Exception e) {

            e.printStackTrace();

        }

        return result;
    }*/
    
   /* public void changeUserType(String userID) {

        try {

            Connection con = DBConnection.getConnection();

            // Get current user type
            String sql = "SELECT usertype FROM users WHERE userid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, userID);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                String type = rs.getString("usertype");

                String newType;

                if(type.equalsIgnoreCase("Admin"))

                    newType = "Employee";

                else

                    newType = "Admin";

                // Update user type
                String updateSql =
                        "UPDATE users SET usertype=? WHERE userid=?";

                PreparedStatement ps1 =
                        con.prepareStatement(updateSql);

                ps1.setString(1, newType);
                ps1.setString(2, userID);

                int i = ps1.executeUpdate();

                if(i > 0)

                    System.out.println("User Type Changed Successfully");

                ps1.close();

            }

            else {

                System.out.println("User Not Found");

            }

            rs.close();
            ps.close();
            con.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }

    }*/
    
    
    /*public String getLockStatus(String userID) {

        String status = "";

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT lockstatus FROM users WHERE userid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, userID);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                int lock = rs.getInt("lockstatus");

                if(lock == 1)

                    status = "Locked";

                else

                    status = "Unlocked";

            }

            else {

                status = "User Not Found";

            }

            rs.close();
            ps.close();
            con.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }

        return status;

    }*/
    
    
   /* public void changeName(String userID, String newName) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE users SET name=? WHERE userid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, newName);
            ps.setString(2, userID);

            int i = ps.executeUpdate();

            if(i > 0)

                System.out.println("Name Updated Successfully");

            else

                System.out.println("User Not Found");

            ps.close();
            con.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }

    }*/
    
    
  /*  public void changePassword(String userID, String password) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE users SET password=? WHERE userid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, password);
            ps.setString(2, userID);

            int i = ps.executeUpdate();

            if(i > 0)

                System.out.println("Password Updated Successfully");

            else

                System.out.println("User Not Found");

            ps.close();
            con.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }

    }*/
   /* public void addUser_1(UserBean bean) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO users VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, bean.getUserid());
            ps.setString(2, bean.getPassword());
            ps.setString(3, bean.getName());
            ps.setInt(4, bean.getIncorrectattempts());
            ps.setInt(5, bean.getLockstatus());
            ps.setString(6, bean.getUsertype());

            int i = ps.executeUpdate();

            if(i > 0)

                System.out.println("User Added Successfully");

            else

                System.out.println("User Not Added");

            ps.close();
            con.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }

    }*/
    
   /* public String addUser_2(UserBean bean) {

        String result = "Fail";

        try {

            Connection con = DBConnection.getConnection();

            if(bean.getLockstatus() == 0) {

                String sql = "INSERT INTO users VALUES(?,?,?,?,?,?)";

                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, bean.getUserid());
                ps.setString(2, bean.getPassword());
                ps.setString(3, bean.getName());
                ps.setInt(4, bean.getIncorrectattempts());
                ps.setInt(5, bean.getLockstatus());
                ps.setString(6, bean.getUsertype());

                int i = ps.executeUpdate();

                if(i > 0)

                    result = "Success";

                ps.close();

            }

            con.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }

        return result;

    }*/
    
   

   /* public ArrayList<UserBean> getUsers(String userType) {

        ArrayList<UserBean> list = new ArrayList<UserBean>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE usertype=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, userType);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                UserBean bean = new UserBean();

                bean.setUserid(rs.getString("userid"));
                bean.setPassword(rs.getString("password"));
                bean.setName(rs.getString("name"));
                bean.setIncorrectattempts(rs.getInt("incorrectattempts"));
                bean.setLockstatus(rs.getInt("lockstatus"));
                bean.setUsertype(rs.getString("usertype"));

                list.add(bean);

            }

            rs.close();
            ps.close();
            con.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }

        return list;

    } */
   /* public void storeAllRecords() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println("User ID : " + rs.getString("userid"));
                System.out.println("Password : " + rs.getString("password"));
                System.out.println("Name : " + rs.getString("name"));
                System.out.println("Incorrect Attempts : " + rs.getInt("incorrectattempts"));
                System.out.println("Lock Status : " + rs.getInt("lockstatus"));
                System.out.println("User Type : " + rs.getString("usertype"));
                System.out.println("--------------------------------");

            }

            rs.close();
            ps.close();
            con.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }

    }*/
    
    public ArrayList<String> getNames() {

        ArrayList<String> list = new ArrayList<String>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT name FROM users";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                list.add(rs.getString("name"));

            }

            rs.close();
            ps.close();
            con.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }

        return list;

    }

}