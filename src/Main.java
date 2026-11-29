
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
        while (choice != 4) {
            IO.println();
            IO.println("1. Add a grade");
            IO.println("2. View all grades");
            IO.println("3. Calculate current average");
            IO.println("4. Exit");
            IO.println();
            IO.println("Choose an option:");
            
            // Handle invalid numerical input.
            try { 
                
                choice = Integer.parseInt(IO.readln());

                if (choice == 1) {
                    IO.println("Enter assignment name:");
                    String name = IO.readln();

                    if (name.trim().isEmpty()) {
                        IO.println("Assignment name cannot be empty");
                        continue;
                    }

                    IO.println("Enter grade (0-100):");
                    double score = Double.parseDouble(IO.readln());
                    
                    // Validate the grade before adding it.
                    if (score < 0 || score > 100) {
                        IO.println("Grade must be between 0 and 100");
                        continue;
                    }

                    IO.println("Enter assignment weight:");
                    double weight = Double.parseDouble(IO.readln());
                    
                    // Validate the assignment weight.
                    if (weight <= 0 || weight > 100) {
                        IO.println("Weight must be greater than 0 and at most 100");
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