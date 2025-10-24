package Event;
import java.util.*;

public class EventMain {
    public static void main(String[] args) {
        Seminar seminar = new Seminar("Tech Innovations 2025", "2025-11-15", "City Convention Center", 5);
        MusicalPerformance concert = new MusicalPerformance(
                "",
                "2025-11-9",
                "New bataan, Cabinuangan",
                Arrays.asList("Ben&Ben", "Maki", "ExB")
        );
        MusicalPerformance concert2 = new MusicalPerformance(
                "lingawlingaw",
                "2025-12-01",
                "Municipal gym",
                Arrays.asList("Smooth Trio", "Ella Vibes")
        );

        seminar.displayDetails();
        concert.displayDetails();
        concert2.displayDetails();

        System.out.println("Checking event conflicts...");
        checkConflict(seminar, concert);
        checkConflict(seminar, concert2);
        checkConflict(concert, concert2);
    }

    
    public static void checkConflict(Event e1, Event e2) {
        if (e1.isConflict(e2)) {
            System.out.println(" Conflict detected between \"" + e1.getEventName() + "\" and \"" + e2.getEventName() + "\" on " + e1.getDate() + " at " + e1.getLocation() + ".");
        } else {
            System.out.println(" No conflict between \"" + e1.getEventName() + "\" and \"" + e2.getEventName() + "\".");
        }
    }
}