package problems;

import java.util.*;

public class ProblemManager{
    
    List <CodingProblems> problems = new LinkedList<>();

    void addQuestion(){
        System.out.print("Enter question statement : ");
        Scanner sc1 = new Scanner(System.in);
        String questions = sc1.nextLine();
        sc1.close();
        System.out.print("Enter question statement : ");
        Scanner sc2 = new Scanner(System.in);
        int points = sc2.nextInt();
        sc2.nextLine();
        sc2.close();
        problems.add(new CodingProblems(questions, points));
    }
}
