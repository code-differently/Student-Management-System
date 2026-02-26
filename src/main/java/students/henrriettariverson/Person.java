import java.util.ArrayList;

public abstract class Person {
    String personID;
    String firstName;
    String lastName;
    String email;


    public Person(String personID, String firstName, String lastName, String email){
        this.personID = personID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getPersonID(){
        return personID;
    }
    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public String getEmail(){
        return email;
    }

    public void getSummary(){
        System.out.print("[" + personID + "]| " + firstName + " " + lastName + " | ");
    }



}
