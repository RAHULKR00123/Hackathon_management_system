package problems;
public class CodingProblems{
    private String qStatement;
    private int points;

    String getQStatement() {
        return this.qStatement;
    }
    int getPoints() {
        return this.points;
    }
    void setQStatement(String qStatement) {
        this.qStatement = qStatement;
    }
    void setPoints(int points) {
        this.points = points;
    }

    CodingProblems(String qStatement,int points){
        setQStatement( qStatement);
        setPoints( points);

    }
}