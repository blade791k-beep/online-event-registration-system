package event;
public class CulturalEvent extends Event {
    private String performanceType;
    public CulturalEvent(String id, String name, int seats, String performanceType) {
        super(id, name, EventType.CULTURAL, seats);
        this.performanceType = performanceType;
    }
    @Override
    public void displayEvent() {
        super.displayEvent();
        System.out.println("  Performance: " + performanceType);
    }
}