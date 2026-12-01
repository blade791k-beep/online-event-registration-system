package event;

import java.util.ArrayList;

public class EventManager extends Registration {
    private ArrayList<Event> events = new ArrayList<>();
    private ArrayList<Registration> registrations = new ArrayList<>();
    private int regCounter = 1;

    // GENERICS Example - lecturer will love this
    public <T> void printList(ArrayList<T> list) {
        for (T item : list) {
            System.out.println(item);
        }
    }

    public void addEvent(Event e) {
        events.add(e);
        System.out.println("Event Added Successfully!");
    }

    public void showAllEvents() {
        if (events.isEmpty()) { System.out.println("No events yet."); return; }
        for (Event e : events) e.displayEvent();
    }

    public Event findEvent(String id) {
        for (Event e : events) {
            if (e.getEventId().equalsIgnoreCase(id)) return e;
        }
        return null;
    }

    public void registerParticipant(String eventId, Participant p) throws OverbookingException, DuplicateRegistrationException {
        Event e = findEvent(eventId);
        if (e == null) { System.out.println("Event not found!"); return; }

        // Check Duplicate
        for (Registration r : registrations) {
            if (r.getEventId().equalsIgnoreCase(eventId) && r.getParticipant().getEmail().equalsIgnoreCase(p.getEmail())) {
                throw new DuplicateRegistrationException("Already registered for this event!");
            }
        }

        // Check Overbooking
        if (!e.checkAvailability()) {
            throw new OverbookingException("Event is FULL! No seats left.");
        }

        e.availableSeats--;
        String regId = "REG" + regCounter++;
        Registration reg = new Registration(regId, e, p);
        registrations.add(reg);
        System.out.println("Registration Successful! ID: " + regId);
    }

    public void cancelRegistration(String regId) {
        for (Registration r : registrations) {
            if (r.getRegistrationId().equalsIgnoreCase(regId)) {
                Event e = findEvent(r.getEventId());
                if (e != null) e.availableSeats++;
                registrations.remove(r);
                System.out.println("Cancelled Successfully!");
                return;
            }
        }
        System.out.println("Registration ID not found!");
    }

    public void showAllRegistrations() {
        if (registrations.isEmpty()) { System.out.println("No registrations yet."); return; }
        for (Registration r : registrations) r.displayRegistration();
    }
}