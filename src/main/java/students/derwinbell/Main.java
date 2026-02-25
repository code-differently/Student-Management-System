package students.derwinbell;

import java.util.ArrayList;

public class Main {


    public static void main(String[] args) {

        Instructor instructor = new Instructor("Instructor", "Dr", "Smith", "js@gmail.com", "Computer Science");
        Student s1 = new Student("Student", "Derwin", "Bell", "djbell@gmail.com", 2, 2.9);
        Student s2 = new Student("Student", "James", "Bell", "jbell@gmail.com", 4, 3.9);

        ArrayList<Person> people = new ArrayList<>();

        Person s3 = new Student("Student", "Dill", "Kris", "jbell@gmail.com", 1, 3.0);

        Person instructor2 = new Instructor("Instructor", "Ms", "Law", "js@gmail.com", "Law");

        people.add(instructor2);
        people.add(s3);

        for(Person p: people){
           System.out.println();
      }

        instructor.addStudents(s1);
         instructor.addStudents(s2);

         instructor.studentList();

         s1.getSummary();

         s2.getSummary();

         instructor.getSummary();


    }


}
