package miniproject;

import java.util.ArrayList;

public class MainClass {

    public static void main(String[] args) {

        UserDAO dao = new UserDAO();

       // System.out.println("User Type : " + dao.getUserType("AB1001"));
        
        
        /*System.out.println(dao.getIncorrectAttempts("AB1001"));
        System.out.println(dao.getIncorrectAttempts("TA1002"));
        System.out.println(dao.getIncorrectAttempts("RS1003"));*/
        
       // dao.changeUserType("AB1001");
        


       /* System.out.println("AB1001 : " + dao.getLockStatus("AB1001"));
        System.out.println("TA1002 : " + dao.getLockStatus("TA1002"));
        System.out.println("RS1003 : " + dao.getLockStatus("RS1003"));*/
        //dao.changeName("AB1001", "Manoj");
        
       // dao.changePassword("AB1001", "Admin@123");
        
       

       /* UserBean bean = new UserBean();

        bean.setUserid("AB1004");
        bean.setPassword("AB1004");
        bean.setName("kumar");
        bean.setIncorrectattempts(0);
        bean.setLockstatus(0);
        bean.setUsertype("Employee");

        dao.addUser_1(bean);*/
        
     

      /*  UserBean bean = new UserBean();

        bean.setUserid("AB1005");
        bean.setPassword("AB1005");
        bean.setName("Deepthi");
        bean.setIncorrectattempts(0);
        bean.setLockstatus(0);
        bean.setUsertype("Employee");

        System.out.println(dao.addUser_2(bean));*/
        
        

       /* ArrayList<UserBean> list = dao.getUsers("Employee");

        for(UserBean bean : list) {

            System.out.println("User ID : " + bean.getUserid());
            System.out.println("Name : " + bean.getName());
            System.out.println("Password : " + bean.getPassword());
            System.out.println("Attempts : " + bean.getIncorrectattempts());
            System.out.println("Lock Status : " + bean.getLockstatus());
            System.out.println("User Type : " + bean.getUsertype());
            System.out.println("-----------------------------");

        }*/
        
        //dao.storeAllRecords(); 
        
        ArrayList<String> names = dao.getNames();

        System.out.println("User Names:");

        for(String name : names) {

            System.out.println(name);

        }
        
    }

}