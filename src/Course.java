import java.util.*;


public class Course {

    private String courseId;
    private String title;
    private Set<Integer> enrolledStudentIds = new LinkedHashSet<>();

    public Course(String courseId, String title) {
        if (courseId == null || courseId.trim().isEmpty()) {
            throw new IllegalArgumentException("Course ID cannot be empty.");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Course title cannot be empty.");
        }
        this.courseId = courseId.trim();
        this.title = title.trim();
    }

    public String getCourseId() {
        return courseId;
    }

    public String getTitle() {
        return title;
    }

    public Set<Integer> getEnrolledStudentIds() {
        return Collections.unmodifiableSet(enrolledStudentIds);
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Course title cannot be empty.");
        }
        this.title = title.trim();
    }

    public boolean enrollStudent(int studentId) {
        if (studentId <= 0) return false;
        return enrolledStudentIds.add(studentId);
    }

    public boolean withdrawStudent(int studentId) {
        return enrolledStudentIds.remove(studentId);
    }

    @Override
    public String toString() {
        return "Course ID: " + courseId +
                ", Title: " + title;
    }

}
