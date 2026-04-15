/**
 * UseCase12DataPersistenceRecovery
 * 
 * This class demonstrates persistence and recovery using
 * serialization and deserialization of system state.
 * 
 * @author Yashaswi
 * @version 12.1
 */

import java.io.*;
import java.util.*;

// Reservation class (Serializable)
class Reservation implements Serializable {
    private static final long serialVersionUID = 1L;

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

    public void display() {
        System.out.println("ID: " + reservationId + ", Guest: " + guestName + ", Room: " + roomType);
    }
}

// Inventory class (Serializable)
class RoomInventory implements Serializable {
    private static final long serialVersionUID = 1L;

    private Map<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    public Map<String, Integer> getInventory() {
        return inventory;
    }

    public void display() {
        System.out.println("\n--- Inventory ---");
        for (Map.Entry<String, Integer> e : inventory.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }
    }
}

// Wrapper class for full system state
class SystemState implements Serializable {
    private static final long serialVersionUID = 1L;

    List<Reservation> bookingHistory;
    RoomInventory inventory;

    public SystemState(List<Reservation> bookingHistory, RoomInventory inventory) {
        this.bookingHistory = bookingHistory;
        this.inventory = inventory;
    }
}

// Persistence Service
class PersistenceService {

    private static final String FILE_NAME = "hotel_state.ser";

    // Save state
    public static void save(SystemState state) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(state);
            System.out.println("\nSystem state saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving state: " + e.getMessage());
        }
    }

    // Load state
    public static SystemState load() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            System.out.println("System state loaded successfully.");
            return (SystemState) ois.readObject();

        } catch (FileNotFoundException e) {
            System.out.println("No previous state found. Starting fresh.");
        } catch (Exception e) {
            System.out.println("Error loading state. Starting with safe defaults.");
        }
        return null;
    }
}

// Main Class
public class UseCase12DataPersistenceRecovery {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App (Version 12.1) =====");

        // Attempt to load previous state
        SystemState state = PersistenceService.load();

        List<Reservation> history;
        RoomInventory inventory;

        if (state != null) {
            history = state.bookingHistory;
            inventory = state.inventory;
        } else {
            // Initialize fresh state
            history = new ArrayList<>();
            inventory = new RoomInventory();

            // Simulate some bookings
            history.add(new Reservation("R1", "Alice", "Single Room"));
            history.add(new Reservation("R2", "Bob", "Double Room"));
        }

        // Display recovered state
        System.out.println("\n--- Booking History ---");
        for (Reservation r : history) {
            r.display();
        }

        inventory.display();

        // Save current state before exit
        PersistenceService.save(new SystemState(history, inventory));

        System.out.println("\nApplication terminated.");
    }
}