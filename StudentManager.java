import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class StudentManager {

    // ArrayList stores all student records
    private ArrayList<Student> students = new ArrayList<>();

    // HashMap searches students using their ID
    private HashMap<Integer, Student> studentMap = new HashMap<>();

    // HashSet prevents duplicate student IDs
    private HashSet<Integer> studentIds = new HashSet<>();

    private Path file = Paths.get("students.txt");


    // First addStudent method
    public void addStudent(Student student) {

        if (studentIds.contains(student.getId())) {
            throw new IllegalArgumentException(
                "Student ID already exists!"
            );
        }

        students.add(student);
        studentMap.put(student.getId(), student);
        studentIds.add(student.getId());

        System.out.println("Student added successfully!");
    }


    // Second addStudent method (Method Overloading)
    public void addStudent(int id, String name,
                           int age, String course) {

        Student student = new Student(id, name, age, course);

        addStudent(student);
    }


    // Search student using ID
    public Student findStudent(int id) {
        return studentMap.get(id);
    }


    // Display all students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n----- STUDENT DETAILS -----");

        for (Student student : students) {
            System.out.println(student);
        }
    }


    // Update student details
    public boolean updateStudent(int id, String name,
                                 int age, String course) {

        Student student = findStudent(id);

        if (student == null) {
            return false;
        }

        student.setName(name);
        student.setAge(age);
        student.setCourse(course);

        return true;
    }


    // Delete student
    public boolean deleteStudent(int id) {

        Student student = studentMap.remove(id);

        if (student == null) {
            return false;
        }

        students.remove(student);
        studentIds.remove(id);

        return true;
    }


    // Save student records into a text file
    public void saveToFile() throws IOException {

        try (BufferedWriter writer =
             Files.newBufferedWriter(file)) {

            for (Student student : students) {

                writer.write(
                    student.getId() + "|" +
                    student.getName() + "|" +
                    student.getAge() + "|" +
                    student.getCourse()
                );

                writer.newLine();
            }
        }

        System.out.println("Records saved successfully!");
    }


    // Read student records from a text file
    public void loadFromFile() throws IOException {

        if (!Files.exists(file)) {
            return;
        }

        try (BufferedReader reader =
             Files.newBufferedReader(file)) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] data = line.split("\\|", -1);

                    if (data.length != 4) {
                        continue;
                    }

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    String course = data[3];

                    addStudent(
                        new Student(id, name, age, course)
                    );

                } catch (IllegalArgumentException exception) {
                    System.out.println("Skipped invalid record.");
                }
            }
        }
    }
}