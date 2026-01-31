import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentManagementSystem {

    private static Map<Integer, Student> students = new HashMap<>();
    private static Map<String, Course> courses = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> addStudent();
                    case "2" -> viewStudents();
                    case "3" -> updateStudent();
                    case "4" -> deleteStudent();

                    case "5" -> addCourse();
                    case "6" -> viewCourses();
                    case "7" -> updateCourse();
                    case "8" -> deleteCourse();

                    case "9" -> enrollStudent();
                    case "10" -> withdrawStudent();

                    case "11" -> viewStudentById();
                    case "12" -> viewCourseById();

                    case "0" -> {
                        System.out.println("Exiting.");
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Student Management System ===");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");

        System.out.println("5. Add Course");
        System.out.println("6. View All Courses");
        System.out.println("7. Update Course");
        System.out.println("8. Delete Course");

        System.out.println("9. Enroll Student in Course");
        System.out.println("10. Withdraw Student from Course");

        System.out.println("11. View Student by ID");
        System.out.println("12. View Course by ID");

        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    /* ================= STUDENT METHODS ================= */

    private static void addStudent() {
        System.out.print("Enter student ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (students.containsKey(id)) {
            System.out.println("Student ID already exists.");
            return;
        }

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter date of birth (YYYY-MM-DD): ");
        LocalDate dob;
        try {
            dob = LocalDate.parse(scanner.nextLine());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format.");
            return;
        }

        students.put(id, new Student(id, name, dob));
        System.out.println("Student added.");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        students.values().forEach(System.out::println);
    }

    private static void viewStudentById() {
        System.out.print("Enter student ID: ");
        int id;

        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid student ID.");
            return;
        }

        Student student = students.get(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println(student);

        if (student.getEnrolledCourseIds().isEmpty()) {
            System.out.println("Enrolled courses: (none)");
            return;
        }

        System.out.println("Enrolled courses:");
        for (String courseId : student.getEnrolledCourseIds()) {
            Course course = courses.get(courseId);
            if (course != null) {
                System.out.println(" - " + course.getTitle());
            } else {
                System.out.println(" - " + courseId + " (course not found)");
            }
        }
    }

    private static void updateStudent() {
        System.out.print("Enter student ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());

        Student student = students.get(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new name: ");
        student.setName(scanner.nextLine());

        System.out.print("Enter new date of birth (YYYY-MM-DD): ");
        try {
            student.setdOB(LocalDate.parse(scanner.nextLine()));
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format.");
            return;
        }

        System.out.println("Student updated.");
    }

    private static void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());

        Student student = students.remove(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        // Remove student from all courses
        for (String courseId : student.getEnrolledCourseIds()) {
            Course course = courses.get(courseId);
            if (course != null) {
                course.withdrawStudent(id);
            }
        }

        System.out.println("Student deleted.");
    }

    /* ================= COURSE METHODS ================= */

    private static void addCourse() {
        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine().trim();

        if (courses.containsKey(courseId)) {
            System.out.println("Course already exists.");
            return;
        }

        System.out.print("Enter course title: ");
        String title = scanner.nextLine();

        courses.put(courseId, new Course(courseId, title));
        System.out.println("Course added.");
    }

    private static void viewCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        courses.values().forEach(System.out::println);
    }

    private static void viewCourseById() {
        System.out.print("Enter course ID: ");
        String id = scanner.nextLine().trim();

        if (id.isEmpty()) {
            System.out.println("Course ID cannot be empty.");
            return;
        }

        Course course = courses.get(id);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        System.out.println(course);

        if (course.getEnrolledStudentIds().isEmpty()) {
            System.out.println("Enrolled students: (none)");
            return;
        }

        System.out.println("Enrolled students:");
        for (Integer studentId : course.getEnrolledStudentIds()) {
            Student student = students.get(studentId);
            if (student != null) {
                System.out.println(" - " + student.getName());
            } else {
                System.out.println(" - " + studentId + " (student not found)");
            }
        }
    }

    private static void updateCourse() {
        System.out.print("Enter course ID to update: ");
        String id = scanner.nextLine().trim();

        Course course = courses.get(id);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        System.out.print("Enter new course title: ");
        course.setTitle(scanner.nextLine());

        System.out.println("Course updated.");
    }

    private static void deleteCourse() {
        System.out.print("Enter course ID to delete: ");
        String id = scanner.nextLine().trim();

        Course course = courses.remove(id);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        // Remove course from all students
        for (Integer studentId : course.getEnrolledStudentIds()) {
            Student student = students.get(studentId);
            if (student != null) {
                student.withdrawFromCourse(id);
            }
        }

        System.out.println("Course deleted.");
    }

    /* ================= ENROLLMENT METHODS ================= */

    private static void enrollStudent() {
        System.out.print("Enter student ID: ");
        int studentId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine().trim();

        Student student = students.get(studentId);
        Course course = courses.get(courseId);

        if (student == null || course == null) {
            System.out.println("Student or course not found.");
            return;
        }

        if (student.enrollInCourse(courseId)) {
            course.enrollStudent(studentId);
            System.out.println("Student enrolled.");
        } else {
            System.out.println("Student already enrolled.");
        }
    }

    private static void withdrawStudent() {
        System.out.print("Enter student ID: ");
        int studentId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter course ID: ");
        String courseId = scanner.nextLine().trim();

        Student student = students.get(studentId);
        Course course = courses.get(courseId);

        if (student == null || course == null) {
            System.out.println("Student or course not found.");
            return;
        }

        student.withdrawFromCourse(courseId);
        course.withdrawStudent(studentId);
        System.out.println("Student withdrawn.");
    }
}
