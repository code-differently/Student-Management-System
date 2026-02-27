package students.michaelmoss;


import java.util.ArrayList;
import java.util.List;


    public class Instructor extends person {


            private String department;
            private List<students> assignedStudents = new ArrayList<>();

            public String getDepartment() {
                return department;
            }

            public void setDepartment(String department) {
                this.department = department;
            }

            public void addStudent(students student) {
                assignedStudents.add(student);
            }

            public void printRoster() {
                System.out.println(getFirstName() + " " + getLastName() + "'s Roster:");
                for (students s : assignedStudents) {
                    System.out.println("- " + s.getFullName()
                            + " | Grade Level: " + s.getGradeLevel()
                            + " | GPA: " + s.getGpa());
                }
            }

            public void createAnnouncement(String message) {
                System.out.println("Announcement from " + getFullName() + ": " + message);
            }

            @Override
            public String getSummary() {
                return "[Instructor] " + getFullName()
                        + " | Department: " + department;
            }
        }




