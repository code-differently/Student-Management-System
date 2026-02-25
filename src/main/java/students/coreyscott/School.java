package students.coreyscott;


import java.util.ArrayList;
import java.util.List;

public class School {

    private List<Student> students;
    private List<Instructor> instructors;

    public School() {
        students = new ArrayList<>();
        instructors = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
    }

    public void printDirectory() {
        System.out.println("=== Students ===");
        for (Student student : students) {
            System.out.println(student.getSummary());
        }

        System.out.println("\n=== Instructors ===");
        for (Instructor instructor : instructors) {
            System.out.println(instructor.getSummary());
        }
    }
}