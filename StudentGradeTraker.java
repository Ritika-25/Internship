import java.util.*;

class Student {
    private String name;
    private int grade;

    // Constructor
    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }
}

class GradeManager {
    private final ArrayList<Student> studentList = new ArrayList<>();

    // Add a student to the list
    public void addStudent(String name, int grade) {
        studentList.add(new Student(name, grade));
    }

    // Display summary report
    public void displayReport() {
        if (studentList.isEmpty()) {
            System.out.println("No students to display.");
            return;
        }

        int total = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        String topStudent = "", lowStudent = "";

        System.out.println("\n===== Student Summary Report =====");

        for (Student student : studentList) {
            int grade = student.getGrade();
            System.out.println("Name: " + student.getName() + " | Grade: " + grade);

            total += grade;

            if (grade > highest) {
                highest = grade;
                topStudent = student.getName();
            }

            if (grade < lowest) {
                lowest = grade;
                lowStudent = student.getName();
            }
        }

        double average = (double) total / studentList.size();

        System.out.println("----------------------------------");
        System.out.printf("Average Grade: %.2f%n", average);
        System.out.println("Highest Grade: " + highest + " (by " + topStudent + ")");
        System.out.println("Lowest Grade : " + lowest + " (by " + lowStudent + ")");
    }
}

public class StudentGradeTraker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GradeManager manager = new GradeManager();

        System.out.println("===== Welcome to Student Grade Tracker =====");

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add Student");
            System.out.println("2. View Report");
            System.out.println("3. Exit");
            System.out.print("Enter choice (1-3): ");
            
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();

                    int grade;
                    while (true) {
                        System.out.print("Enter grade (0-100): ");
                        try {
                            grade = Integer.parseInt(scanner.nextLine());
                            if (grade >= 0 && grade <= 100) break;
                            else System.out.println("Grade must be between 0 and 100.");
                        } catch (NumberFormatException ex) {
                            System.out.println("Invalid input! Please enter a number.");
                        }
                    }

                    manager.addStudent(name, grade);
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    manager.displayReport();
                    break;

                case 3:
                    System.out.println("Exiting... Goodbye!");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }
}
