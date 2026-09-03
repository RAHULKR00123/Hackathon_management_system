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
        problems.add(new CodingProblems(""))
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
