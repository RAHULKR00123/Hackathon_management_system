package Logins;

public class User{
    private String name;
    private String email;
    private String password;
    private String submission;
    private String attemptedQuest;
    private int score;
    User(String name,String password,String email){
        this.name = name;
        this.password = password;
        this.email = email;
        this.score = 0;
    }
    public String getname(){
        return this.name;
    }
    public String getpassword(){
        return this.password;
    }
    public String getemail(){
        return this.email;
    }


    public void displayable_info(){
        System.out.println("Name : " + this.name);
        // System.out.println("Email : " + this.email);
        
    }

    @Override
    public String toString() {
        return ("" + this.name + this.password + this.score);
    }

}
