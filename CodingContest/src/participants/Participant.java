package participants;

public class Participant {

    private String registrationId;
    private String name;
    private int score;
    private String password;

    Participant(String registrationId, String name) {
        this.registrationId = registrationId;
        this.name = name;
        this.score = 0;
    }

    public String getRegistrationId() {
        return registrationId;
    }

    public String getName() {
        return name;
    }


    public int getScore() {
        return score;
    }

 
    public void setScore(int score) {
        this.score = score;
    }

    public void addScore(int points) {
        this.score += points;
    }
    public void setPassword(String password){
        this.password = password;
    }
    public String getPassword(){
        return this.password;
    }
    @Override
    public String toString() {
        return "Registration ID: " + registrationId +
               "\nName: " + name +
               "\nScore: " + score +
               "\n------------------------";
    }
}