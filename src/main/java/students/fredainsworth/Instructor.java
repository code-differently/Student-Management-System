package students.fredainsworth;

import java.util.ArrayList;

public class Instructor extends Person {
    private String department;
    ArrayList<Person> studentlist = new ArrayList<>();

    public Instructor(String firstName, String lastName, String department) {
        super(firstName,lastName);
        this.department = department;
    }

    @Override
    public void getSummary() {
        super.getSummary();
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public ArrayList<Person> getStudentlist() {
        return studentlist;
    }

    public void setStudentlist(ArrayList<Person> studentlist) {
        this.studentlist = studentlist;
    }

    public void createAnnouncement(String message){

    }

    public void printRoster(){
        System.out.println(studentlist);
    }
}
