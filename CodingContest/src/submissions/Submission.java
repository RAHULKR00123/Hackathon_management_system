package submissions;

public class Submission{

    private String solution;

    //constructor for submisssion
    Submission(String solution){
        setSolution(solution);
    }



    void setSolution(String solution){
        this.solution = solution;
    }
    String getSolution(){
        return this.solution;
    }

    //this is using abstraction to hide the solution from others
}