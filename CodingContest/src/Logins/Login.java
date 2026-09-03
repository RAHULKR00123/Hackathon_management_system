package Logins;

import java.util.*;

public class Login{

    public Boolean dologin(Scanner sc){


        System.out.println("---------Login Menu---------");

        System.out.print("Email : ");
        String email = sc.nextLine();
        System.out.println("Password : ");
        String password = sc.nextLine();

        for (Map.Entry<Integer, User> entry : Register.abc.entrySet()) {
        if(entry.getValue().getemail().equalsIgnoreCase(email) && entry.getValue().getpassword().equalsIgnoreCase(password)){
            System.out.println("Login sucessful");
            return true;
        }
        
    }
    System.out.println("Either wrong password or name");
    return false;
    }
}