package Logins;

import java.util.*;

import participants.Participant;

public class Register {
    static int count = 1;
    // static int id = register.count;
    static Map<Integer, User> abc = new TreeMap<>();
    Scanner sc = new Scanner(System.in);

    public void registerUsers(String name,String password,String email) {

        for (Map.Entry<Integer, User> entry : Register.abc.entrySet()) {
            if(entry.getValue().getemail().equalsIgnoreCase(email)){
                System.out.println("Email already registered");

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
            if(entry.getValue().getemail().equals(emailID)){
                System.out.println("ID : " + entry.getKey());
                entry.getValue().displayable_info();
                return;

            }
        
        }

        System.out.println("Participant not found.");
    }
}