package event;

public class Person {
    protected String name;
    protected String email;
    protected String phone;

    public Person(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public void displayDetails() {
        System.out.println("Name: " + name + " | Email: " + email + " | Phone: " + phone);}
        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        public String getPhone() {
            return phone; 
}
}