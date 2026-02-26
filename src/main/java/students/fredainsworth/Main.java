package students.fredainsworth;

public class Main {
    public static void main(String[] args) {
        Instructor Freddy = new Instructor("Freddy", "Darby", "Math");
        Student arnold = new Student("Football", "Head", 5, 3.3);
        Student ralph = new Student("Ralph", "Wiggum", 10, 1.7);
        Student matilda = new Student("Matilda", "Wormwood", 6, 4.2);

        Freddy.studentList.add(arnold);
        Freddy.studentList.add(ralph);
        Freddy.studentList.add(matilda);

        Freddy.getSummary();
    }
}
