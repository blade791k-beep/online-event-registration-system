# Online Event Registration System

A Java-based console application for managing event registrations for cultural and technical events in a college.

## Features
- Register participants for events
- View all registered events
- Search events by name
- Manage Cultural and Technical events
- Admin controls to add / remove events
- Handles duplicate registrations using custom exception

## Project Structure
- `Person.java` - Base class for Admin and Participant
- `Participant.java` - Represents a participant
- `Admin.java` - Admin operations
- `Event.java` - Abstract base class for events
- `CulturalEvent.java` - Cultural event implementation
- `TechnicalEvent.java` - Technical event implementation
- `EventManager.java` - Manages all events
- `Main.java` - Entry point of the application
- `EventType.java` - Enum for event types
- `DuplicateRegistrationException.java` - Custom exception

## How to Run
1. Open the project in Eclipse IDE
2. Run `Main.java`
3. Follow the menu options in console:
   - Register Participant
   - View Events
   - Search Events

## Technologies Used
- Java
- Eclipse IDE
- OOP Concepts: Inheritance, Abstraction, Polymorphism, Exception Handling
