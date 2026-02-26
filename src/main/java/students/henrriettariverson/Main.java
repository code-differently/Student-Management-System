import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> roster = new ArrayList<>();

        Student student1 = new Student("Student", "Jordan", "Smith","jsmith@university.com", 2,3.8);
        student1.getSummary();

        Student student2 = new Student("Student", "Marcus", "Brown", "mbrown@university.com", 1, 2.9);
        student2.getSummary();


        Instructor instructor = new Instructor("Instructor","Dr.", "Rivera","drrivera@university.com","Computer Science");

        System.out.println("\n" + instructor.getFirstName() + " " + instructor.getLastName() + " 's Roster: " );

        roster.add(student1);
        roster.add(student2);


        instructor.listPersons(roster);
        instructor.getSummary();








    }


}
