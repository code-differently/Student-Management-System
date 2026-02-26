import java.util.ArrayList;

public class Instructor extends Person {
    String department;

    public Instructor(String personID, String firstName, String lastName, String email, String department){
        super(personID, firstName, lastName, email);
        this.department = department;
    }

    @Override
    public void getSummary(){
        super.getSummary();
        System.out.println(" Department: " + department);
    }

    public String createAnnoucement(){
        return "You are now enrolled in a class that falls underneath the " + department + " department!";
    }

    public void listPersons(ArrayList <Student> students){
        for (Student student: students ){
            System.out.println(student.firstName + " " + student.lastName + "| Grade Level: " + student.gradeLevel + "| GPA: " + student.gpa);
        }
    }

}
