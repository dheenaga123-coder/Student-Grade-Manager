// src/StudentGradesApp.java
import java.util.Scanner;

public class StudentGradesApp {
    private static Scanner scanner = new Scanner(System.in);
    private static GradeManager gm = new GradeManager();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> handleAdd();
                case 2 -> gm.displaySummary();
                case 3 -> handleUpdate();
                case 4 -> handleRemove();
                case 5 -> handleStatsOnly();
                case 0 -> {
                    System.out.println("Exiting. Thank you!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println("=== Student Grades Manager ===");
        System.out.println("1. Add student");
        System.out.println("2. Display all and summary");
        System.out.println("3. Update student");
        System.out.println("4. Remove student");
        System.out.println("5. Show stats (avg/high/low)");
        System.out.println("0. Exit");
    }

    private static void handleAdd() {
        System.out.print("Student name: ");
        String name = scanner.nextLine().trim();
        double mark = readDouble("Mark (0-100): ");
        Student s = gm.addStudent(name, mark);
        System.out.println("Added: " + s);
    }

    private static void handleUpdate() {
        int id = readInt("Enter student ID to update: ");
        System.out.print("New name: ");
        String name = scanner.nextLine().trim();
        double mark = readDouble("New mark (0-100): ");
        boolean ok = gm.updateStudent(id, name, mark);
        System.out.println(ok ? "Updated successfully." : "Student ID not found.");
    }

    private static void handleRemove() {
        int id = readInt("Enter student ID to remove: ");
        boolean ok = gm.removeStudent(id);
        System.out.println(ok ? "Removed successfully." : "Student ID not found.");
    }

    private static void handleStatsOnly() {
        if (gm.getAllStudents().isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        System.out.printf("Average: %.2f%n", gm.getAverage());
        gm.getHighest().ifPresent(s -> System.out.printf("Highest: %s (%.2f)%n", s.getName(), s.getMark()));
        gm.getLowest().ifPresent(s -> System.out.printf("Lowest: %s (%.2f)%n", s.getName(), s.getMark()));
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = scanner.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Try again.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String line = scanner.nextLine().trim();
                double v = Double.parseDouble(line);
                if (v < 0 || v > 100) {
                    System.out.println("Enter mark between 0 and 100.");
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }
}
