package submissions;

public class Submission{

    private String solution;
    Submission(String solution){
        setSolution(solution);
    }

    void setSolution(String solution){
        this.solution = solution;
    }
    String getSolution(){
        return this.solution;
    }
}