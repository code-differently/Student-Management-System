
public class Student extends Person {
    int gradeLevel;
    double gpa;

    public Student(String personID, String firstName, String lastName, String email, int gradeLevel, double gpa) {
        super(personID, firstName, lastName, email);
        this.gradeLevel = gradeLevel;
        this.gpa = gpa;
    }

    public int getGradeLevel(){
        return gradeLevel;
    }

    @Override
    public void getSummary(){
        super.getSummary();
        System.out.println("Grade Level: " + gradeLevel + " | " + " GPA: " + gpa + " | " + "Honor Roll: " + isHonorRoll());

    }

    public String isHonorRoll(){
        if(gpa > 3.0){
            return "Yes";
        }
        else{
            return "No";
        }

    }




}

