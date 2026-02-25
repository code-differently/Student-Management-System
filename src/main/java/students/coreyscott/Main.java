package students.coreyscott;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Student jordan = new Student(1, "Jordan", "Smith",
                "jordan@email.com", 2, 3.8);

        Student marcus = new Student(2, "Marcus", "Brown",
                "marcus@email.com", 1, 2.9);

        Instructor rivera = new Instructor(3, "Dr.", "Rivera",
                "rivera@email.com", "Computer Science");

        rivera.addStudent(jordan);
        rivera.addStudent(marcus);

        rivera.printRoster();

        System.out.println();

        List<Person> people = new ArrayList<>();
        people.add(jordan);
        people.add(marcus);
        people.add(rivera);

        for (Person person : people) {
            System.out.println(person.getSummary());
        }
        System.out.println("\n===== SCHOOL DIRECTORY =====");

        School school = new School();

        school.addStudent(jordan);
        school.addStudent(marcus);
        school.addInstructor(rivera);

        school.printDirectory();


    }

}

