
    import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> grades = new ArrayList<>(); // Using ArrayList to store data 

        System.out.println("=== Student Grade Tracker ===");
        System.out.println("Enter student grades (out of 100).");
        System.out.println("Type '-1' when you are done entering all grades.\n");

        // Input loop
        while (true) {
            System.out.print("Enter grade: ");
            double grade = scanner.nextDouble();

            if (grade == -1) {
                break; // Exit loop if user enters -1
            } else if (grade < 0 || grade > 100) {
                System.out.println("Invalid input! Please enter a grade between 0 and 100.");
            } else {
                grades.add(grade); // Store the grade
            }
        }

        // Calculate and Display Summary Report [cite: 27]
        if (grades.isEmpty()) {
            System.out.println("\nNo grades were entered.");
        } else {
            double sum = 0;
            double highest = grades.get(0);
            double lowest = grades.get(0);

            // Loop through the ArrayList to find highest, lowest, and sum 
            for (double g : grades) {
                sum += g;
                if (g > highest) {
                    highest = g;
                }
                if (g < lowest) {
                    lowest = g;
                }
            }

            double average = sum / grades.size(); // Calculate average 

            // Print the final summary [cite: 27]
            System.out.println("\n--- Summary Report ---");
            System.out.println("Total Students entered: " + grades.size());
            System.out.printf("Average Score: %.2f\n", average);
            System.out.println("Highest Score: " + highest);
            System.out.println("Lowest Score: " + lowest);
            System.out.println("----------------------");
        }

        scanner.close();
    }
}
    

