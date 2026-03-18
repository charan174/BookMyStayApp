import java.util.*;

/**
 * UseCase7AddOnServiceSelection.java
 * Focus: One-to-Many relationships and Composition (Version 7.0)
 * * This version allows adding multiple "Add-On" services to a confirmed
 * reservation without modifying the core booking logic.
 */

// --- 1. Add-On Service Model ---
class AddOnV7 {
    private String serviceName;
    private double price;

    public AddOnV7(String serviceName, double price) {
        this.serviceName = serviceName;
        this.price = price;
    }

    public String getServiceName() { return serviceName; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return serviceName + " ($" + price + ")";
    }
}

// --- 2. Add-On Manager ---
class AddOnManagerV7 {
    // Maps Reservation ID -> List of chosen services
    private Map<String, List<AddOnV7>> guestServices = new HashMap<>();

    /**
     * Attaches a service to a specific reservation ID.
     */
    public void addService(String reservationId, AddOnV7 service) {
        // If the ID isn't in the map yet, create a new ArrayList
        guestServices.computeIfAbsent(reservationId, k -> new ArrayList<>()).add(service);
        System.out.println("[Service] Added " + service.getServiceName() + " to " + reservationId);
    }

    /**
     * Calculates the total cost of all add-ons for a reservation.
     */
    public double calculateTotalAddOnCost(String reservationId) {
        List<AddOnV7> services = guestServices.get(reservationId);
        if (services == null) return 0.0;

        double total = 0;
        for (AddOnV7 s : services) {
            total += s.getPrice();
        }
        return total;
    }

    public void displayGuestServices(String reservationId) {
        List<AddOnV7> services = guestServices.get(reservationId);
        System.out.println("\n--- Services for " + reservationId + " ---");
        if (services != null) {
            services.forEach(System.out::println);
            System.out.println("Total Add-On Bill: $" + calculateTotalAddOnCost(reservationId));
        } else {
            System.out.println("No add-ons selected.");
        }
    }
}

// --- 3. Main Application Class ---
public class UseCase7AddOnServiceSelection {
    public static void main(String[] args) {
        System.out.println("***********************************************");
        System.out.println("    Book My Stay - Add-On Services (v7.0)      ");
        System.out.println("***********************************************");

        // Confirmed Reservation IDs from Use Case 6
        String resId1 = "SUITE-101";
        String resId2 = "SINGLE-102";

        // Define available services
        AddOnV7 breakfast = new AddOnV7("Buffet Breakfast", 25.0);
        AddOnV7 spa = new AddOnV7("Full Body Spa", 80.0);
        AddOnV7 wifi = new AddOnV7("High-Speed WiFi", 10.0);

        // Initialize Manager
        AddOnManagerV7 serviceManager = new AddOnManagerV7();

        // Simulate guest selections
        System.out.println("Processing service selections...");
        serviceManager.addService(resId1, breakfast);
        serviceManager.addService(resId1, spa); // One-to-Many (Multiple services)

        serviceManager.addService(resId2, wifi);

        // Display results
        serviceManager.displayGuestServices(resId1);
        serviceManager.displayGuestServices(resId2);

        System.out.println("\n***********************************************");
        System.out.println("Add-Ons processed. Core booking remains clean.");
    }
}