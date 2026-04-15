/**
 * UseCase7AddOnServiceSelection
 * 
 * This class demonstrates how add-on services can be attached
 * to reservations without modifying core booking logic.
 * 
 * @author Yashaswi
 * @version 7.1
 */

import java.util.*;

// Add-On Service class
class AddOnService {
    private String serviceName;
    private double cost;

    public AddOnService(String serviceName, double cost) {
        this.serviceName = serviceName;
        this.cost = cost;
    }

    public String getServiceName() {
        return serviceName;
    }

    public double getCost() {
        return cost;
    }
}

// Add-On Service Manager
class AddOnServiceManager {

    // Map: Reservation ID -> List of Services
    private Map<String, List<AddOnService>> serviceMap;

    public AddOnServiceManager() {
        serviceMap = new HashMap<>();
    }

    // Add service to a reservation
    public void addService(String reservationId, AddOnService service) {
        serviceMap.putIfAbsent(reservationId, new ArrayList<>());
        serviceMap.get(reservationId).add(service);

        System.out.println("Added service '" + service.getServiceName() +
                "' to Reservation ID: " + reservationId);
    }

    // Calculate total cost of services for a reservation
    public double calculateTotalServiceCost(String reservationId) {
        double total = 0;

        List<AddOnService> services = serviceMap.get(reservationId);
        if (services != null) {
            for (AddOnService s : services) {
                total += s.getCost();
            }
        }

        return total;
    }

    // Display services for a reservation
    public void displayServices(String reservationId) {
        System.out.println("\n--- Services for Reservation ID: " + reservationId + " ---");

        List<AddOnService> services = serviceMap.get(reservationId);

        if (services == null || services.isEmpty()) {
            System.out.println("No services selected.");
            return;
        }

        for (AddOnService s : services) {
            System.out.println(s.getServiceName() + " : ₹" + s.getCost());
        }

        System.out.println("Total Add-On Cost: ₹" + calculateTotalServiceCost(reservationId));
    }
}

// Main Class
public class UseCase7AddOnServiceSelection {

    public static void main(String[] args) {

        System.out.println("===== Book My Stay App (Version 7.1) =====");

        // Assume reservation IDs from previous use case
        String reservation1 = "SingleRoom-1";
        String reservation2 = "SuiteRoom-2";

        // Initialize service manager
        AddOnServiceManager manager = new AddOnServiceManager();

        // Add services to reservations
        manager.addService(reservation1, new AddOnService("Breakfast", 500));
        manager.addService(reservation1, new AddOnService("Airport Pickup", 1000));

        manager.addService(reservation2, new AddOnService("Spa Access", 1500));
        manager.addService(reservation2, new AddOnService("Extra Bed", 800));

        // Display services and total cost
        manager.displayServices(reservation1);
        manager.displayServices(reservation2);

        System.out.println("\nCore booking and inventory remain unchanged.");
        System.out.println("Application terminated.");
    }
}