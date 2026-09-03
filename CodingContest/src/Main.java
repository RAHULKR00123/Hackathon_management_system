import participants.ParticipantManager;
import problems.ProblemManager;
import submissions.SubmissionManager;
import Logins.*;

import java.util.*;

public class Main {

    public static void main(String[] args) {

      

        Scanner sc = new Scanner(System.in);
        ParticipantManager participantManager = new ParticipantManager();
        ProblemManager ProblemManager = new ProblemManager();
        SubmissionManager SubmissionManager = new SubmissionManager();
        Login loginManager = new Login();
        Register registerManager = new Register();
        registerManager.jugad2();
        ProblemManager.jugad();

        int choice;

        userLogin(registerManager, loginManager, sc);

        // //Login funt
        // int id;
        // String password;
        // //Login 
        // System.out.printf("Enter Login Id and password");
        // id = sc.nextInt();
        // sc.nextLine();
        // password = sc.nextLine()//---------------
        // Register registers = new Register();
        // registers.registerUsers("shubh","1234567","a@1");
        // registers.registerUsers("ul","12345678","b@1");
        // registers.getinfo();
        // new Login().dologin("a@1","1234567");
        // registers.viewParticipants1();
        // registers.searchParticipant1();


        //{
        do {
            System.out.println("\n===== CODING CONTEST SYSTEM =====");
            System.out.println("1. Participant Management");
            System.out.println("2. Coding Problems");
            System.out.println("3. Submissions");
            System.out.println("4. Leaderboard");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    participantMenu(registerManager, sc);
                    break;
                    
                case 2:
                    codingProblemsection(ProblemManager,sc);
                    break;

                case 3:
                    submission(SubmissionManager, sc);;
                    break;

                case 4:
                    System.out.println("Leaderboard section coming soon...");
                    break;

                case 5:
                    System.out.println("Exiting Coding Contest System...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice!=5);

        sc.close();
    //}
    }


    public static void userLogin(Register registerManager, Login loginManager , Scanner sc){
        int choice;

        do {
            System.out.println("\n----- PARTICIPANT MANAGEMENT -----");
            System.out.println("1. Register Participant");
            System.out.println("2. Login Participants");
            System.out.println("3. Exit Program");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    registerManager.registerUsers(sc);
                    break;

                case 2:
                    if(loginManager.dologin(sc)){
                        return;
                    }
                    break;


                case 3:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);
    }


    // Participant Menu
    public static void participantMenu(Register participantManager,Scanner sc) {

        int choice;

        do {
            System.out.println("\n----- PARTICIPANT MANAGEMENT -----");
            // System.out.println("1. Register Participant");
            System.out.println("1. View Participants");
            System.out.println("2. Search Participant");
            System.out.println("3. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    participantManager.viewParticipants1();
                    break;

                case 2:
                    participantManager.searchParticipant1();
                    break;

                case 3:
                    System.out.println("Returning to Main Menu...");
                    break;


                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);
    }

    //----------------------

    public static void codingProblemsection(ProblemManager ProblemManager,Scanner sc) {

        int choice = 0;
        do {
        
            try{
            
            System.out.println("\n----- CODING PROBLEMS MANAGEMENT -----");
            System.out.println("1. Add Problem");
            System.out.println("2. View Problems");
            System.out.println("3. Search Problem");
            System.out.println("4. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    ProblemManager.addQuestion();
                    break;

                case 2:
                    ProblemManager.viewProblems();
                    break;

                case 3:
                    ProblemManager.searchProblems();
                    break;
                case 4:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
            }
        catch(Exception e){
            System.out.println(e.getMessage());
            sc.nextLine();
            // codingProblemsection(ProblemManager,sc);   calling the function in the catch causing an abnormal behaviour
        }
        // System.out.println("fuk");
        } while (choice != 4);
    }
    public static void submission(SubmissionManager SubmissionManager,Scanner sc) {

        int choice = 0;
        do {
        
            try{
            
            System.out.println("\n----- CODING PROBLEMS MANAGEMENT -----");
            System.out.println("1. Add Problem");
            System.out.println("2. Back to Main Menu");
            

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {

                case 1:
                    SubmissionManager.addSolution();
                    break;

                case 2:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
            }
        catch(Exception e){
            System.out.println(e.getMessage());
            sc.nextLine();
            // codingProblemsection(ProblemManager,sc);   calling the function in the catch causing an abnormal behaviour
        }
        // System.out.println("fuk");
        } while (choice != 2);
        


        
    }
}