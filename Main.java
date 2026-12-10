import java.io.IOException;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static StudentManager manager = new StudentManager();


    public static void main(String[] args) {

        // Load saved records
        try {
            manager.loadFromFile();
            System.out.println("Student records loaded.");
        } catch (IOException e) {
            System.out.println("Error loading records: " + e.getMessage());
        }


        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Save Records");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                choice = -1;
                continue;
            }


            try {

                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        manager.displayStudents();
                        break;

                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        updateStudent();
                        break;

                    case 5:
                        deleteStudent();
                        break;

                    case 6:
                        manager.saveToFile();
                        break;

                    case 0:
                        manager.saveToFile();
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());

            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }

        } while (choice != 0);

        sc.close();
    }


    // Add student
    public static void addStudent() {

        System.out.println("\n--- Add Student ---");

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Student Course: ");
        String course = sc.nextLine();

        manager.addStudent(id, name, age, course);
    }


    // Search student
    public static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Student student = manager.findStudent(id);

        if (student != null) {
            System.out.println("Student Found:");
            System.out.println(student);
        } else {
            System.out.println("Student not found!");
        }
    }


    // Update student
    public static void updateStudent() {

        System.out.print("Enter Student ID to update: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Course: ");
        String course = sc.nextLine();

        if (manager.updateStudent(id, name, age, course)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }


    // Delete student
    public static void deleteStudent() {

        System.out.print("Enter Student ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        if (manager.deleteStudent(id)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
}