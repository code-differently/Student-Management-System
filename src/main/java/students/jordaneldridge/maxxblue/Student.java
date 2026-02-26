package students.jordaneldridge.maxxblue;

public class Student extends Person {
    private int gradeLevel;
    private double gpa;

    public Student(String id, String firstName, String lastName, String email, int gradeLevel, double gpa) {
        super(id, firstName, lastName, email);
        this.gradeLevel = gradeLevel;
        this.gpa = gpa;
    }

    public int getGradeLevel() {
        return gradeLevel;
    }

    public double getGpa() {
        return gpa;
    }

    public boolean isOnHonorRoll() {
        return gpa >= 3.5;
    }

    @Override
    public String getSummary() {
        String honorRoll = isOnHonorRoll() ? "Yes" : "No";
        return "[Student] " + getFullName()
                + " | Grade Level: " + gradeLevel
                + " | GPA: " + gpa
                + " | Honor Roll: " + honorRoll;
    }
}
