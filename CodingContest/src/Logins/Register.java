package Logins;

import java.util.*;

// import participants.Participant;

public class Register {
    static int count = 4;
    // static int id = register.count;
    static Map<Integer, User> abc = new TreeMap<>();  //stores users

    //Hard coded users
    

    Scanner sc = new Scanner(System.in);
    public void jugad2(){
        Register.abc.put(1 , new User("Abhinav","12345678","Abhinav@gmail.com"));
        Register.abc.put(2 , new User("Satish","12345678","Satish@gmail.com"));
        Register.abc.put(3 , new User("Ayush","12345678","Ayus@gmail.com"));
    }

    public void registerUsers(Scanner sc1) {
        

        System.out.println("----------User Register Menu---------");
        System.out.print("Enter Name : ");
        String name = sc1.nextLine();
        System.out.print("Enter pssword : ");
        String password = sc1.nextLine();
        System.out.print("Enter Email : ");
        String email = sc1.nextLine();

        

        for (Map.Entry<Integer, User> entry : Register.abc.entrySet()) {
            if(entry.getValue().getemail().equalsIgnoreCase(email)){
                System.out.println("Email already registered");

                return;

            }
            
        
        }

        Register.abc.put(Register.count,new User(name,password,email));
        Register.count = Register.count + 1;
        

        System.out.println("Registeration successful");
        // System.out.println(Register.count);
        // System.out.println(register.id);
    }


    public void getinfo(){
        for (Map.Entry<Integer, User> entry : Register.abc.entrySet()) {
        System.out.println(entry.getKey() + " : " + entry.getValue().getname());
    }
    }


    // View all participants
    public void viewParticipants1() {
        if (abc.isEmpty()) {
            System.out.println("No participants registered.");
            return;
        }

        System.out.println("\n----- PARTICIPANT LIST -----");

        for (Map.Entry<Integer, User> entry : Register.abc.entrySet()) {
        System.out.println("ID : " + entry.getKey());
        entry.getValue().displayable_info();
    }
        
    }
    // Search participant using Registration ID
    public void searchParticipant1() {
        System.out.print("Enter Email ID to search: ");
        String emailID = sc.nextLine();

        for (Map.Entry<Integer, User> entry : Register.abc.entrySet()) {
            if(entry.getValue().getemail().equalsIgnoreCase(emailID)){
                System.out.println("ID : " + entry.getKey());
                entry.getValue().displayable_info();
                return;

            }
        
        }

        System.out.println("Participant not found.");
    }
}