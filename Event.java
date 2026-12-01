package event;

public class Event {
    protected String eventId;
    protected String eventName;
    protected EventType type;
    protected int maxSeats;
    protected int availableSeats;

    public Event(String eventId, String eventName, EventType type, int maxSeats) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.type = type;
        this.maxSeats = maxSeats;
        this.availableSeats = maxSeats;
    }

    public boolean checkAvailability() {
        return availableSeats > 0;
    }

    public void displayEvent() {
        System.out.println(eventId + " | " + eventName + " | " + type + " | Seats Left: " + availableSeats + "/" + maxSeats);
    }

    public String getEventId() { return eventId; }
}