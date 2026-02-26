package students.fredainsworth;

import java.util.ArrayList;

public class Instructor extends Person {
    private String department;
    ArrayList<Student> studentList = new ArrayList<>();

    public Instructor(String firstName, String lastName, String department) {
        super(firstName,lastName);
        this.department = department;
    }

    @Override
    public void getSummary() {
        System.out.println("Instructor: "+getFirstName()+" "+getLastName()+ "|"+" Department: "+ getDepartment());
        printRoster();
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setStudentList(ArrayList<Student> studentList) {
        this.studentList = studentList;
    }

    public void createAnnouncement(String message){
        System.out.println(message);
    }

    public void printRoster(){
        System.out.println("====="+getFirstName()+" "+getLastName()+"'s Class Roster"+"=====");
        for (int i = 0; i < Instructor.this.studentList.size(); i++) {
            Instructor.this.studentList.get(i).getSummary();
        }
    }
}
