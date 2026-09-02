package Logins;

import java.util.Map;

public class Login{

    public void dologin(String email , String password){
        for (Map.Entry<Integer, User> entry : Register.abc.entrySet()) {
        if(entry.getValue().getemail() == email && entry.getValue().getpassword() == password){
            System.out.println("Login sucessful");
        }
        else{
            System.out.println("Either wrong password or name");
        }
    }
    }
}