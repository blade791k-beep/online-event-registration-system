package event;

public class Admin extends Person {
    private String adminId;

    public Admin(String adminId, String name, String email, String phone) {
        super(name, email, phone);
        this.adminId = adminId;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Admin ID: " + adminId);
    }
}