package submissions;

import java.util.*;
import java.util.LinkedList;
import java.util.Scanner;

public class SubmissionManager{
    
    private LinkedList <Submission> Submissions = new LinkedList<>() ;
    
    public void addSolution(){
        
        System.out.println("Enter sol");
        Scanner sc1 = new Scanner(System.in);
        String solution = sc1.nextLine();
        
        Submissions.add(new Submission(solution));
    } 
}