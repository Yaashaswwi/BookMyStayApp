/**
 * UseCase6RoomAllocationService
 * 
 * This class demonstrates booking confirmation and safe room allocation
 * using Queue, HashMap, and Set to prevent double-booking.
 * 
 * @author Yashaswi
 * @version 6.1
 */

import java.util.*;

// Reservation class
class Reservation {
    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }
}

// Inventory Service
class RoomInventory {
    private Map<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 2);
        inventory.put("Double Room", 1);
        inventory.put("Suite Room", 1);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void decrementAvailability(String roomType) {
        inventory.put(roomType, inventory.get(roomType) - 1);
    }

    public void displayInventory() {
        System.out.println("\n--- Current Inventory ---");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

// Booking Queue
class BookingRequestQueue {
    private Queue<Reservation> queue = new LinkedList<>();

    public void addRequest(Reservation r) {
        queue.offer(r);
    }

    public Reservation getNextRequest() {
        return queue.poll();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

// Booking Service (Allocation Logic)
class BookingService {

    private RoomInventory inventory;

    // Map to track allocated rooms by type
    private Map<String, Set<String>> allocatedRooms;

    // Set to ensure global uniqueness
    private Set<String> allAllocatedRoomIds;

    private int roomCounter = 1;

    public BookingService(RoomInventory inventory) {
        this.inventory = inventory;
        allocatedRooms = new HashMap<>();
        allAllocatedRoomIds = new HashSet<>();
    }

    // Process booking requests
    public void processRequests(BookingRequestQueue queue) {

        while (!queue.isEmpty()) {
            Reservation request = queue.getNextRequest();

            String roomType = request.getRoomType();
            String guest = request.getGuestName();

            System.out.println("\nProcessing request for " + guest);

            // Check availability
            if (inventory.getAvailability(roomType) > 0) {

                // Generate unique room ID
                String roomId;
                do {
                    roomId = roomType.replace(" ", "") + "-" + roomCounter++;
                } while (allAllocatedRoomIds.contains(roomId));

                // Add to global set
                allAllocatedRoomIds.add(roomId);

                // Map room type to allocated rooms
                allocatedRooms.putIfAbsent(roomType, new HashSet<>());
                allocatedRooms.get(roomType).add(roomId);

                // Decrement inventory
                inventory.decrementAvailability(roomType);

                // Confirm reservation
                System.out.println("Booking Confirmed!");
                System.out.println("Guest: " + guest);
                System.out.println("Room Type: " + roomType);
                System.out.println("Allocated Room ID: " + roomId);

            } else {
                System.out.println("Booking Failed for " + guest + " (No rooms available)");
            }
        }
    }

    // Display allocated rooms
    public void displayAllocations() {
        System.out.println("\n--- Allocated Rooms ---");
        for (Map.Entry<String, Set<String>> entry : allocatedRooms.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

// Main Class
public class UseCase6RoomAllocationService {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App (Version 6.1) =====");

        // Initialize services
        RoomInventory inventory = new RoomInventory();
        BookingRequestQueue queue = new BookingRequestQueue();
        BookingService service = new BookingService(inventory);

        // Add booking requests
        queue.addRequest(new Reservation("Alice", "Single Room"));
        queue.addRequest(new Reservation("Bob", "Single Room"));
        queue.addRequest(new Reservation("Charlie", "Single Room")); // should fail
        queue.addRequest(new Reservation("Diana", "Suite Room"));

        // Process queue
        service.processRequests(queue);

        // Display results
        service.displayAllocations();
        inventory.displayInventory();

        System.out.println("\nApplication terminated.");
    }
}