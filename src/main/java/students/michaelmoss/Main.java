package students.michaelmoss;

import java.util.ArrayList;
import java.util.List;


public class Main {


        public static void main(String[] args) {

            students s1 = new students();
            s1.setFirstName("Jordan");
            s1.setLastName("Smith");
            s1.setGradeLevel(2);
            s1.setGpa(3.8);

            students s2 = new students();
            s2.setFirstName("Marcus");
            s2.setLastName("Brown");
            s2.setGradeLevel(1);
            s2.setGpa(2.9);

            Instructor instructor = new Instructor();
            instructor.setFirstName("Dr.");
            instructor.setLastName("Rivera");
            instructor.setDepartment("Computer Science");

            instructor.addStudent(s1);
            instructor.addStudent(s2);

            List<person> people = new ArrayList<>();
            people.add(s1);
            people.add(s2);
            people.add(instructor);

            for (person p : people) {
                System.out.println(p.getSummary());
            }

            instructor.printRoster();
        }
    }
