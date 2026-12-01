package event;

public class TechnicalEvent extends Event {
    private String topic;
    public TechnicalEvent(String id, String name, int seats, String topic) {
        super(id, name, EventType.TECHNICAL, seats);
        this.topic = topic;
    }
    @Override
    public void displayEvent() {
        super.displayEvent();
        System.out.println("  Topic: " + topic);
    }
}