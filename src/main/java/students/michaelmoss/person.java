package students.michaelmoss;

public abstract class person {

private int id;
private String firstName;
private String lastName;
private String email;

    private int getId() {
        return id;
    }
    public int setId(int id) {
        this.id = id;
        return id;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;

    }
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Common helper (useful for summaries in subclasses)
    public String getFullName() {
        return firstName + " " + lastName;
    }

    // Required by assignment
    public abstract String getSummary();
}
