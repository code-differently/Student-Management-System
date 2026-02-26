package students.fredainsworth;

public class Student extends Person {
    private int gradeLevel;
    private double gpa;

    public Student(String firstName, String lastName, int gradeLevel, double gpa) {
        super(firstName, lastName);
        this.gradeLevel = gradeLevel;
        this.gpa = gpa;
    }

    @Override
    public void getSummary() {
        System.out.println("Student: "+this.getFirstName()+" "+this.getLastName()+" | Grade level: "+ getGradeLevel()+"| GPA: "+getGpa()+"| "+ this.honorRoll());
    }
    public int getGradeLevel() {
        return gradeLevel;
    }
    public void setGradeLevel(int gradeLevel) {
        this.gradeLevel = gradeLevel;
    }
    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public String honorRoll(){
        if (gpa>3.0){
            return "Honor Roll: Yes";
        }else
            return "Honor Roll: No";
    }
}
