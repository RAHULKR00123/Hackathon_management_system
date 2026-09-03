package problems;

import java.util.*;

public class ProblemManager{
    
    private final Scanner sc = new Scanner(System.in);

    List <CodingProblems> problems = new LinkedList<>();

    public void addQuestion(){
        System.out.print("Enter question statement : ");
        // Scanner sc1 = new Scanner(System.in);
        String questions = sc.nextLine();

        System.out.print("Enter the Question Code : ");
        int QCode = sc.nextInt();  

        System.out.print("Enter Points for the question : ");
        // Scanner sc2 = new Scanner(System.in);
        int points = sc.nextInt();

        sc.nextLine();

        problems.add(new CodingProblems(questions, points ,QCode));
        // sc1.close();
        // sc2.close();

    }

    public void jugad(){
        problems.add(new CodingProblems("Patients visiting hospitals often spend significant time waiting for consultations, diagnostic tests, and pharmacy services. Traditional token-based systems do not provide accurate waiting-time estimates and make it difficult for hospital staff to manage patient flow. \n Objective :Design the system so that emergency patients can be prioritized without completely disrupting the normal queue.",50,101));
        problems.add(new CodingProblems("Farmers often struggle to identify crop diseases at an early stage. Lack of immediate access to agricultural experts can result in delayed treatment and significant crop losses.\n Objective : Create a platform where farmers can upload a photograph of a crop leaf and receive a probable disease diagnosis along with recommended preventive measures.",50,102));
        problems.add(new CodingProblems("During accidents and other emergencies, contacting the appropriate emergency service and communicating the exact location can take valuable time.\n Objective : Build a platform that enables users to quickly report emergencies and automatically routes the incident to the appropriate response team.",50,103));
        problems.add(new CodingProblems("Problem Statement : ",111,111));
        
    };


    public void viewProblems(){
        for(Object problem : problems){
            System.out.println(problem);
        }
    }

    public void searchProblems(){
        System.out.print("Enter the question code : ");
        int problemStat = sc.nextInt();
        for(CodingProblems problem : problems ){
            if(problem.getQCode() == problemStat){
                System.out.println(problem);
            }
        }
    }

    

}
