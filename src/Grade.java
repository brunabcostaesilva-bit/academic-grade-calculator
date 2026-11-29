/** 
 * Represents an assignment or exam grade.
 * 
 * @author Bruna Baltazar Costa e Silva
 * @version November 29, 2026
 */



public class Grade {

    private String name;
    private double score;
    private double weight;

    public Grade(String name, double score, double weight) {
        this.name = name;
        this.score = score;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public double getWeight() {
        return weight;
    }

}