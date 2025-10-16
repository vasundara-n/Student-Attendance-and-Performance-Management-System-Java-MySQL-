import java.util.ArrayList;
import java.util.Scanner;

public class StudentManager {
    private ArrayList<Student> students;
    private Attendance attendance;
    private Performance performance;
    private Scanner sc;

    public StudentManager() {
        students = new ArrayList<>();
        attendance = new Attendance();
        performance = new Performance();
        sc = new Scanner(System.in);
    }

    // Add a new student
    public void addStudent() {
        System.out.print("Enter student ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        System.out.print("Enter student age: ");
        int age = sc.nextInt();

        students.add(new Student(id, name, age));
        System.out.println("Student added successfully!");
    }

    // Record attendance
    public void recordAttendance() {
        System.out.print("Enter student ID to mark attendance: ");
        int id = sc.nextInt();
        if (findStudent(id) != null) {
            attendance.markAttendance(id);
            System.out.println("Attendance marked!");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Enter marks
    public void enterMarks() {
        System.out.print("Enter student ID to add marks: ");
        int id = sc.nextInt();
        if (findStudent(id) != null) {
            System.out.print("Enter marks (0-100): ");
            int marks = sc.nextInt();
            performance.addMarks(id, marks);
            System.out.println("Marks added!");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Generate report for a student
    public void generateReport() {
        System.out.print("Enter student ID for report: ");
        int id = sc.nextInt();
        Student s = findStudent(id);
        if (s != null) {
            s.display();
            System.out.println("Attendance: " + attendance.getAttendance(id) + " days");
            System.out.println("Marks: " + performance.getMarks(id));
            System.out.println("Grade: " + performance.getGrade(id));
        } else {
            System.out.println("Student not found.");
        }
    }

    // View all students
    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        for (Student s : students) {
            s.display();
            System.out.println("Attendance: " + attendance.getAttendance(s.getId()) +
                               ", Marks: " + performance.getMarks(s.getId()) +
                               ", Grade: " + performance.getGrade(s.getId()));
        }
    }

    // Helper: find student by ID
    private Student findStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) return s;
        }
        return null;
    }
}
