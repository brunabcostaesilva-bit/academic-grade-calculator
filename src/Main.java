
/**
 * Runs the Academic Grade Calculator application.
 *
 * @author Bruna Baltazar Costa e Silva
 * @version November 29, 2026
 */
public class Main {

    public static void main(String[] args) {

        // Create the grade calculator and initialize the menu choice.
        GradeCalculator calculator = new GradeCalculator();
        int choice = 0;

        IO.println("================================");
        IO.println("    ACADEMIC GRADE CALCULATOR");
        IO.println("================================"); 

        // Display the menu until the user chooses to exit.
        while (choice != 7) {
            IO.println();
            IO.println("1. Add a grade");
            IO.println("2. View all grades");
            IO.println("3. Calculate current average");
            IO.println("4. Calculate required exam grade");
            IO.println("5. Save Grades");
            IO.println("6. Load Grades");
            IO.println("7. Exit");
            IO.println();
            IO.println("Choose an option:");
            
            // Convert the menu selection to an integer so invalid input can be handled.
            try { 
                
                choice = Integer.parseInt(IO.readln());

                if (choice == 1) {
                    IO.println("Enter assignment name:");
                    String name = IO.readln().trim();

                    if (name.isEmpty()) {
                        IO.println("Assignment name cannot be empty");
                        continue;
                    }

                    if (name.contains("|")) {
                        IO.println("Assignment name cannot contain |.");
                        continue;
                    }

                    IO.println("Enter grade (0-100):");
                    double score = Double.parseDouble(IO.readln());
                    
                    // Validate the grade before adding it.
                    if (Double.isNaN(score) || Double.isInfinite(score) 
                        || score < 0 || score > 100) {
                        IO.println("Grade must be between 0 and 100");
                        continue;
                    }

                    IO.println("Enter assignment weight:");
                    double weight = Double.parseDouble(IO.readln());
                    
                    // Validate the assignment weight.
                    if (Double.isNaN(weight) || Double.isInfinite(weight) || weight <= 0 || weight > 100) {
                        IO.println("Weight must be greater than 0 and at most 100");
                        continue;
                    }

                    // Prevent adding a grade if its weight would make the total course weight exceed 100%.
                    if (calculator.calculateTotalWeight() + weight > 100) {
                        IO.println("Total assignment weight cannot exceed 100%");
                        continue;
                    }
                    // Create and add the grade to the calculator.
                    Grade grade = new Grade(name, score, weight);
                    calculator.addGrade(grade);

                    IO.println("Grade added successfully!");
                
                } else if (choice == 2) {
                    calculator.displayGrades();
            
                } else if (choice == 3) {
                    IO.println("Current average: " + calculator.calculateAverage());
    
                } else if (choice == 4) {
                    IO.println("Enter your desired final course grade (0-100):");
                    double targetGrade = Double.parseDouble(IO.readln());

                    if (Double.isNaN(targetGrade) || Double.isInfinite(targetGrade) || targetGrade < 0 || targetGrade > 100) {
                        IO.println("Target grade must be between 0 and 100.");
                        continue; 
                    }

                    // Calculate the exam score needed to reach the student's target final grade.
                    double requiredGrade = calculator.calculateRequiredGrade(targetGrade);

                    if (requiredGrade == -1) {
                        IO.println("No remaining course weight");
                    } else if (requiredGrade > 100) {
                        IO.println("Your target grade is not achievable with the remaining assessments.");
                    } else if (requiredGrade <= 0) {
                        IO.println("You have already achieved your target grade.");
                    } else {
                        IO.println("You need " + requiredGrade + "% on the remaining assessments.");
                    }

                
                } else if (choice == 5) {
                    IO.println("Enter filename to save grades (for example, grades.txt):");
                    String fileName = IO.readln().trim();
                    
                    if (fileName.isEmpty()) {
                        IO.println("Filename cannot be empty");
                        continue;
                    }
                    calculator.saveGrades(fileName);

                } else if (choice == 6) {
                    IO.println("Enter filename to load grades (for example, grades.txt):");
                    String fileName = IO.readln().trim();

                    if (fileName.isEmpty()) {
                        IO.println("Filename cannot be empty.");
                        continue;
                    }

                    calculator.loadGrades(fileName);

                } else if (choice == 7) {
                    IO.println("Goodbye!");

                } else {
                    IO.println("Invalid option. Please try again.");
                }

            // Handle inputs that cannot be converted into numbers.
            } catch (NumberFormatException e) {
                IO.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}