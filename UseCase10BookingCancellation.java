/**
 * UseCase10BookingCancellation
 * 
 * This class demonstrates safe cancellation of bookings using
 * Stack (LIFO) for rollback and restoring inventory consistently.
 * 
 * @author Yashaswi
 * @version 10.1
 */

import java.util.*;

// Reservation class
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

    public String getRoomType() {
        return roomType;
    }

    public String getGuestName() {
        return guestName;
    }
}

// Inventory Service
class RoomInventory {
    private Map<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 0);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 0);
    }

    public void incrementAvailability(String roomType) {
        inventory.put(roomType, inventory.getOrDefault(roomType, 0) + 1);
    }

    public void displayInventory() {
        System.out.println("\n--- Current Inventory ---");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

// Cancellation Service
class CancellationService {

    // Stack for rollback (released room IDs)
    private Stack<String> rollbackStack;

    // Map to track active reservations
    private Map<String, Reservation> activeReservations;

    private RoomInventory inventory;

    public CancellationService(RoomInventory inventory) {
        this.inventory = inventory;
        rollbackStack = new Stack<>();
        activeReservations = new HashMap<>();
    }

    // Add confirmed reservation (simulate previous use case)
    public void addReservation(Reservation r) {
        activeReservations.put(r.getReservationId(), r);
    }

    // Cancel booking
    public void cancelReservation(String reservationId) {

        System.out.println("\nProcessing cancellation for ID: " + reservationId);

        // Validate existence
        if (!activeReservations.containsKey(reservationId)) {
            System.out.println("Cancellation Failed: Reservation does not exist.");
            return;
        }

        // Retrieve reservation
        Reservation r = activeReservations.get(reservationId);

        // Push to rollback stack
        rollbackStack.push(reservationId);

        // Restore inventory
        inventory.incrementAvailability(r.getRoomType());

        // Remove from active reservations
        activeReservations.remove(reservationId);

        // Confirmation
        System.out.println("Cancellation Successful for " + r.getGuestName());
        System.out.println("Room ID Released: " + reservationId);
    }

    // Display rollback history
    public void displayRollbackStack() {
        System.out.println("\n--- Rollback Stack (LIFO) ---");
        if (rollbackStack.isEmpty()) {
            System.out.println("No cancellations performed.");
            return;
        }
        System.out.println(rollbackStack);
    }
}

// Main Class
public class UseCase10BookingCancellation {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App (Version 10.1) =====");

        // Initialize services
        RoomInventory inventory = new RoomInventory();
        CancellationService service = new CancellationService(inventory);

        // Simulate confirmed bookings
        service.addReservation(new Reservation("SingleRoom-1", "Alice", "Single Room"));
        service.addReservation(new Reservation("DoubleRoom-2", "Bob", "Double Room"));

        // Perform cancellations
        service.cancelReservation("SingleRoom-1"); // valid
        service.cancelReservation("SuiteRoom-3");  // invalid

        // Display results
        service.displayRollbackStack();
        inventory.displayInventory();

        System.out.println("\nApplication terminated.");
    }
}