import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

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

    /**
     * Saves all entered grades to a file chosen by the user.
     */
     public void saveGrades(String fileName) {
        try {
            PrintWriter pw = new PrintWriter(fileName);

            for (int i = 0; i < grades.size(); i++) {
                Grade grade = grades.get(i);

                pw.println(grade.getName() 
                    + "|" + grade.getScore() 
                    + "|" + grade.getWeight());
            }

            pw.close();
            IO.println("Grades saved successfully!");
        } catch (IOException e) {
            IO.println("Error saving grades. Check the filename.");
        }
     }

     /**
     * Loads previously saved grades from a file chosen by the user.
     */
     public void loadGrades(String fileName) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            grades.clear();
            String line;

            while ((line = br.readLine()) != null) {
                String[] input = line.split("\\|");
                String name = input[0];
                double score = Double.parseDouble(input[1]);
                double weight = Double.parseDouble(input[2]);
                
                Grade grade = new Grade(name, score, weight);
                grades.add(grade);
            }

            br.close();
            IO.println("Grades loaded successfully!");

        } catch (IOException e) {
            IO.println("Error loading grades. Check the filename");
        }
     }
}


