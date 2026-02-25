package students.coreyscott;

public class Student extends Person {

    private int gradeLevel;
    private double gpa;

    public Student(int id, String firstname, String lastname, String email, int gradeLevel, double gpa) {
        super(id, firstname, lastname, email);
        this.gradeLevel = gradeLevel;
        this.gpa = gpa;
    }

    public boolean isOnHonorRoll() {
        return gpa >= 3.5;
    }

    @Override
    public String getSummary() {
        String honorRollStatus = isOnHonorRoll() ? "Yes" : "No";

        return "[Student]: " + getFullName() +
                " | Grade Level: " + gradeLevel +
                " | GPA: " + gpa +
                " | Honor roll: " + honorRollStatus;
    }

    public int getGradeLevel() {
        return gradeLevel;
    }

    public double getGpa() {
        return gpa;


    }
}

