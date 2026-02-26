package students.fredainsworth;

public class Main {
    public static void main(String[] args) {
        Instructor Freddy = new Instructor("Freddy", "Darby", "Math");
        Student wilfred = new Student("Ralph", "Wiggum", 10, 3.2);
        Student matilda = new Student("Matilda", "Wormwood", 6, 4.2);

        Freddy.studentlist.add(Freddy);
        Freddy.studentlist.add(wilfred);
        Freddy.studentlist.add(matilda);

        for (int i = 0; i < Freddy.studentlist.size(); i++) {
            System.out.println(Freddy.studentlist.get(i).getFirstName()+" "+Freddy.studentlist.get(i).getLastName());


        }
    }
}
