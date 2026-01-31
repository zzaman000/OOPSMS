import java.time.*;
import java.util.*;



public class Student {

    private int id;
    private String name;
    private LocalDate dOB;

    private Set<String> enrolledCourseIds = new LinkedHashSet<>();

    public Student(int id, String name, LocalDate dOB){
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be a positive integer.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (dOB == null) {
            throw new IllegalArgumentException("Date of birth cannot be null.");
        }
        this.id = id;
        this.name = name;
        this.dOB = dOB;
    }

    public int getID(){
        return id;
    }

    public String getName(){
        return name;
    }

    public LocalDate getdOB(){
        return dOB;
    }

    public Set<String> getEnrolledCourseIds(){
        return Collections.unmodifiableSet(enrolledCourseIds);
    }

    public void setId(int id){
        if(id <= 0) throw new IllegalArgumentException("ID must be a positive integer.");
        this.id = id;
    }

    public void setName(String name){
        if(name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty.");
        this.name = name.trim();
    }

    public void setdOB(LocalDate dOB) {
        if (dOB == null) {
            throw new IllegalArgumentException("Date of birth cannot be null.");
        }
        this.dOB = dOB;
    }

    public boolean enrollInCourse(String courseID){
        if (courseID == null || courseID.trim().isEmpty()) return false;
        return enrolledCourseIds.add(courseID.trim());
    }

    public boolean withdrawFromCourse(String courseID){
        if (courseID == null || courseID.trim().isEmpty()) return false;
        return enrolledCourseIds.remove(courseID.trim());
    }

    @Override
    public String toString() {
        return "Student ID: " + id +
                ", Name: " + name +
                ", Date of Birth: " + dOB;
    }
}
