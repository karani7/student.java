
import java.util.ArrayList;
import java.util.Scanner;

public class GradeManager {
    public static void main(String[] args) {
        ArrayList<Double> marks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        String choice;

        System.out.println("--- Student Grade Management System ---");

        // 1. Data Entry Loop
        do {
            System.out.print("Enter student mark: ");
            double mark = scanner.nextDouble();
            marks.add(mark);

            System.out.print("Add another student? (yes/no): ");
            choice = scanner.next();
        } while (choice.equalsIgnoreCase("yes"));

        // 2. Calculation Logic
        if (marks.isEmpty()) {
            System.out.println("No grades were entered.");
        } else {
            double sum = 0;
            for (double m : marks) {
                sum += m;
            }

            double average = sum / marks.size();

            // 3. Output Results
            System.out.println("\n--- Results ---");
            System.out.println("Total Students: " + marks.size());
            System.out.printf("Class Average: %.2f\n", average);
        }

        scanner.close();
    }
}