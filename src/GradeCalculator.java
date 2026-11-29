import java.util.ArrayList;

/** 
 * Manages student grades and calculates averages.
 * 
 * @author Bruna Baltazar Costa e Silva
 * @version November 29, 2026
 */

public class GradeCalculator {
    
    private ArrayList<Grade> grades;

    /**
     * Creates an empty grade calculator.
     */
    public GradeCalculator() {
        grades = new ArrayList<Grade>();
    }

    /**
     * Adds a grade to the calculator.
     */
    public void addGrade(Grade grade) {
        grades.add(grade);
    }

    /**
     * Displays all grades.
     */
    public void displayGrades() {
        if (grades.size() == 0) {
            IO.println("No grades have been added yet.");
        } else {
            for (int i = 0; i < grades.size(); i++) {
                Grade grade = grades.get(i);

                IO.println("Name: " + grade.getName());
                IO.println("Score: " + grade.getScore());
                IO.println("Weight: " + grade.getWeight() + "%");
                IO.println("-------------------------");
            }
        }
    }

    /**
     * Calculates the weighted average of entered grades.
     *
     * @return current weighted average
     */
    public double calculateAverage() {
        double totalPoints = 0;
        double totalWeight = 0;

        for (int i = 0; i < grades.size(); i++) {
            Grade grade = grades.get(i);

            totalPoints += grade.getScore() * grade.getWeight();
            totalWeight += grade.getWeight();
        }

        if (totalWeight == 0) {
            return 0;
        }

        return totalPoints / totalWeight;
    }

    /**
     * Determines the score needed on remaining assessments to reach a target
     * final course grade.
     *
     * @return required score, or -1 if no course weight remains
     */
    public double calculateRequiredGrade(double targetGrade) {
        double totalPoints = 0;
        double totalWeight = 0;

        for (int i = 0; i < grades.size(); i++) {
            Grade grade = grades.get(i);

            totalPoints += grade.getScore() * grade.getWeight();
            totalWeight += grade.getWeight();
        }

        double remainingWeight = 100 - totalWeight;

        if (remainingWeight <= 0) {
            return -1; 
        }

        return (targetGrade * 100 - totalPoints) / remainingWeight;
    }

    /**
     * Calculates the combined weight of all grades entered so far.
     * This helps ensure that assignment weights do not exceed 100%.
     *
     * @return total weight of all entered grades
     */
    public double calculateTotalWeight() {
        double totalWeight = 0;

        for (int i = 0; i < grades.size(); i++) {
            totalWeight += grades.get(i).getWeight();
        }

        return totalWeight;
     }
}


