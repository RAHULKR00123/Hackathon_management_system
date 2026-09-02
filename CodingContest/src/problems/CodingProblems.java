// package problems;
// public class CodingProblems{
//     private String qStatement;
//     private int points;
//     private int QCode;

//     String getQStatement() {
//         return this.qStatement;
//     }
//     int getPoints() {
//         return this.points;
//     }
//     void setQStatement(String qStatement) {
//         this.qStatement = qStatement;
//     }
//     void setPoints(int points) {
//         this.points = points;
//     }

//     int getQCode() {
//         return this.QCode;
//     }
//     void setQCode(int QCode) {
//         this.QCode = QCode;
//     }

//     CodingProblems(String qStatement,int points,int QCode){
//         setQStatement(qStatement);
//         setPoints(points);
//         setQCode(QCode);

//     }

//     @Override
//     public String toString() {
//         return("Question : " + this.qStatement + "\nPoint : " + this.points + "\nQues Code : " + this.QCode);
//     }
// }
package problems;
public class CodingProblems{
    private String qStatement;
    private int points;
    private int QCode;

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

    int getQCode() {
        return this.QCode;
    }
    void setQCode(int QCode) {
        this.QCode = QCode;
    }

    CodingProblems(String qStatement,int points,int QCode){
        setQStatement(qStatement);
        setPoints(points);
        setQCode(QCode);

    }

    @Override
    public String toString() {
        return("Question : " + this.qStatement + "\nPoint : " + this.points + "\nQues Code : " + this.QCode);
    }
}