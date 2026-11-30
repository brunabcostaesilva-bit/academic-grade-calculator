
import java.io.File;
import java.io.PrintWriter;

/**
 * Simple tests for GradeCalculator. Run this file and look for PASS/FAIL.
 *
 * @author Bruna Baltazar Costa e Silva
 * @version November 29, 2026
 */
public class GradeCalculatorTests {

    private static int passed = 0;
    private static int failed = 0;

    /**
     * Compares an expected number with the actual one and prints PASS or FAIL.
     */
    private static void check(String testName, double expected, double actual) {
        if (Math.abs(expected - actual) < 0.001) {
            IO.println("PASS: " + testName);
            passed++;
        } else {
            IO.println("FAIL: " + testName + " (expected " + expected
                + ", got " + actual + ")");
            failed++;
        }
    }

    /**
     * Writes text into a file, used to create files for the load tests.
     */
    private static void writeFile(String fileName, String text) throws Exception {
        PrintWriter pw = new PrintWriter(fileName);
        pw.print(text);
        pw.close();
    }

    public static void main(String[] args) throws Exception {

        // Test 1: average with no grades
        GradeCalculator calc1 = new GradeCalculator();
        check("average with no grades", 0, calc1.calculateAverage());

        // Test 2: weighted average
        GradeCalculator calc2 = new GradeCalculator();
        calc2.addGrade(new Grade("Exam 1", 90, 50));
        calc2.addGrade(new Grade("Exam 2", 80, 50));
        check("weighted average", 85, calc2.calculateAverage());

        // Test 3: total weight (also checks that addGrade works)
        GradeCalculator calc3 = new GradeCalculator();
        calc3.addGrade(new Grade("Homework", 100, 20));
        calc3.addGrade(new Grade("Quiz", 70, 30));
        check("total weight", 50, calc3.calculateTotalWeight());

        // Test 4: required grade to reach 90 (50% of the course is left)
        GradeCalculator calc4 = new GradeCalculator();
        calc4.addGrade(new Grade("Exam 1", 80, 50));
        check("required grade for 90", 100, calc4.calculateRequiredGrade(90));

        // Test 5: required grade to reach 85
        check("required grade for 85", 90, calc4.calculateRequiredGrade(85));

        // Test 6: no weight left in the course
        GradeCalculator calc5 = new GradeCalculator();
        calc5.addGrade(new Grade("Exam 1", 80, 60));
        calc5.addGrade(new Grade("Exam 2", 90, 40));
        check("required grade with no weight left", -1,
            calc5.calculateRequiredGrade(90));

        // Test 7: save and then load keeps the grades
        String goodFile = "test-grades.txt";
        GradeCalculator original = new GradeCalculator();
        original.addGrade(new Grade("Exam 1", 90, 50));
        original.addGrade(new Grade("Exam 2", 80, 30));
        original.saveGrades(goodFile);

        GradeCalculator loaded = new GradeCalculator();
        loaded.loadGrades(goodFile);
        check("load keeps average", original.calculateAverage(),
            loaded.calculateAverage());
        check("load keeps total weight", original.calculateTotalWeight(),
            loaded.calculateTotalWeight());

        // Test 8: invalid file does not erase existing grades
        String badFile = "test-bad.txt";
        writeFile(badFile, "abc|xyz\n");
        GradeCalculator calc6 = new GradeCalculator();
        calc6.addGrade(new Grade("Exam 1", 90, 40));
        calc6.loadGrades(badFile);
        check("invalid file keeps existing grades", 40,
            calc6.calculateTotalWeight());

        // Test 9: file with total weight over 100 is rejected
        String heavyFile = "test-heavy.txt";
        writeFile(heavyFile, "Exam 1|90|70\nExam 2|80|50\n");
        GradeCalculator calc7 = new GradeCalculator();
        calc7.loadGrades(heavyFile);
        check("weight over 100 is rejected", 0, calc7.calculateTotalWeight());

        // Delete the files created by the tests
        new File(goodFile).delete();
        new File(badFile).delete();
        new File(heavyFile).delete();

        IO.println("-------------------------");
        IO.println("Passed: " + passed + "   Failed: " + failed);
    }
}

