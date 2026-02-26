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
        super.getSummary();
        System.out.println("Grade level: "+ getGradeLevel()+"| GPA"+getGpa());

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
    public boolean isOnHonorRoll(){
        boolean hr;
        if (gpa>3.0){
            hr=true;
        }else hr=false;
        return hr;
    }

}
