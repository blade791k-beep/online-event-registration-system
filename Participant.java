package event;

public class Participant extends Person {
    private String participantId;
    private String college;

    public Participant(String id, String name, String email, String phone, String college) {
        super(name, email, phone);
        this.participantId = id;
        this.college = college;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Participant ID: " + participantId + " | College: " + college);
    }
}