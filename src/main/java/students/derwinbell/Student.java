package students.derwinbell;

public class Student extends Person{

    private int gradeLevel;

    private double gpa;

    public Student(String id, String firstName, String lastName, String email, int gradeLevel, double gpa) {
        super(id, firstName, lastName, email);
        this.gpa = gpa;
        this.gradeLevel = gradeLevel;
    }

    @Override
    public void getSummary(){
        System.out.println("-["+getId() + "] "  + getFirstName() +" " + getLastName() + " | GradeLevel: " + getGradeLevel() + " | GPA: " + getGpa() + " | HonorRoll: " + isOnHonorRoll());
    }

    public boolean isOnHonorRoll(){

        return true;
    }


    public double getGpa() {
        return gpa;
    }

    public int getGradeLevel() {
        return gradeLevel;
    }


}
