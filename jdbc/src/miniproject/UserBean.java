package miniproject;



public class UserBean {

    private String userid;
    private String password;
    private String name;
    private int incorrectattempts;
    private int lockstatus;
    private String usertype;

    public String getUserid() {
        return userid;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getIncorrectattempts() {
        return incorrectattempts;
    }

    public void setIncorrectattempts(int incorrectattempts) {
        this.incorrectattempts = incorrectattempts;
    }

    public int getLockstatus() {
        return lockstatus;
    }

    public void setLockstatus(int lockstatus) {
        this.lockstatus = lockstatus;
    }

    public String getUsertype() {
        return usertype;
    }

    public void setUsertype(String usertype) {
        this.usertype = usertype;
    }
}