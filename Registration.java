package event;

public class Registration extends Event {
    protected String registrationId;
    protected Participant participant;
    protected String status;

    // Dummy constructor for inheritance - EventManager will use this
    public Registration() {
        super("NONE", "NONE", EventType.TECHNICAL, 0);
    }

    public Registration(String regId, Event event, Participant p) {
        super(event.eventId, event.eventName, event.type, event.maxSeats);
        this.registrationId = regId;
        this.participant = p;
        this.status = "CONFIRMED";
        this.availableSeats = event.availableSeats;
    }

    public void displayRegistration() {
        System.out.println("Reg ID: " + registrationId + " | Event: " + eventName + " | Student: " + participant.getName() + " | Status: " + status);
    }

    public Participant getParticipant() { return participant; }
    public String getRegistrationId() { return registrationId; }
}