/**
 * UseCase8BookingHistoryReport
 * 
 * This class demonstrates booking history tracking and reporting
 * using List to maintain ordered records of confirmed reservations.
 * 
 * @author Yashaswi
 * @version 8.1
 */

import java.util.*;

// Reservation class (confirmed booking)
class Reservation {
    private String reservationId;
    private String guestName;
    private String roomType;

    public Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void display() {
        System.out.println("Reservation ID: " + reservationId +
                ", Guest: " + guestName +
                ", Room Type: " + roomType);
    }
}

// Booking History (stores confirmed reservations)
class BookingHistory {
    private List<Reservation> history;

    public BookingHistory() {
        history = new ArrayList<>();
    }

    // Add confirmed booking
    public void addReservation(Reservation r) {
        history.add(r);
    }

    // Retrieve all bookings
    public List<Reservation> getAllReservations() {
        return history;
    }

    // Display all bookings
    public void displayHistory() {
        System.out.println("\n--- Booking History ---");

        if (history.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Reservation r : history) {
            r.display();
        }
    }
}

// Reporting Service
class BookingReportService {

    // Generate summary report
    public static void generateSummary(List<Reservation> reservations) {

        System.out.println("\n--- Booking Summary Report ---");

        if (reservations.isEmpty()) {
            System.out.println("No data available.");
            return;
        }

        // Count bookings per room type
        Map<String, Integer> report = new HashMap<>();

        for (Reservation r : reservations) {
            String type = r.getRoomType();
            report.put(type, report.getOrDefault(type, 0) + 1);
        }

        // Display summary
        for (Map.Entry<String, Integer> entry : report.entrySet()) {
            System.out.println(entry.getKey() + " Bookings: " + entry.getValue());
        }

        System.out.println("Total Bookings: " + reservations.size());
    }
}

// Main Class
public class UseCase8BookingHistoryReport {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App (Version 8.1) =====");

        // Initialize booking history
        BookingHistory history = new BookingHistory();

        // Simulate confirmed bookings (from previous use case)
        history.addReservation(new Reservation("SingleRoom-1", "Alice", "Single Room"));
        history.addReservation(new Reservation("DoubleRoom-2", "Bob", "Double Room"));
        history.addReservation(new Reservation("SuiteRoom-3", "Charlie", "Suite Room"));
        history.addReservation(new Reservation("SingleRoom-4", "Diana", "Single Room"));

        // Display booking history
        history.displayHistory();

        // Generate report
        BookingReportService.generateSummary(history.getAllReservations());

        System.out.println("\nReporting completed. No data was modified.");
        System.out.println("Application terminated.");
    }
}