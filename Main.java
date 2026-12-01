package event;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EventManager manager = new EventManager();

        // Sample Data
        manager.addEvent(new TechnicalEvent("E101", "Hackathon", 2, "AI/ML"));
        manager.addEvent(new CulturalEvent("E102", "Dance Fest", 50, "Group Dance"));

        while (true) {
            System.out.println("\n--- Online Event Registration ---");
            System.out.println("1. Show Events");
            System.out.println("2. Register Participant");
            System.out.println("3. Cancel Registration");
            System.out.println("4. Show All Registrations");
            System.out.println("5. Exit");
            System.out.print("Choice: ");
            int ch = sc.nextInt(); sc.nextLine();

            try {
                if (ch == 1) manager.showAllEvents();
                else if (ch == 2) {
                    System.out.print("Event ID: "); String eid = sc.nextLine();
                    System.out.print("Name: "); String name = sc.nextLine();
                    System.out.print("Email: "); String email = sc.nextLine();
                    System.out.print("Phone: "); String phone = sc.nextLine();
                    System.out.print("College: "); String college = sc.nextLine();
                    Participant p = new Participant("P" + email, name, email, phone, college);
                    manager.registerParticipant(eid, p);
                }
                else if (ch == 3) {
                    System.out.print("Reg ID to cancel: "); String rid = sc.nextLine();
                    manager.cancelRegistration(rid);
                }
                else if (ch == 4) manager.showAllRegistrations();
                else if (ch == 5) break;
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
        sc.close();
    }
}