package students.fredainsworth;

public abstract class Person {
    protected String id;
    protected String firstName;
    protected String lastName;
    //protected String email;

    Person(String firstName, String lastName){
        this.firstName=firstName;
        this.lastName=lastName;
    }

        public void getSummary(){
            System.out.println("Name: "+ this.firstName+" "+this.lastName);
            //System.out.println("[email]"+this.email);
        }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
  /*  public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }*/

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
}

