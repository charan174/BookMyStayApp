import java.util.*;

/**
 * UseCase10BookingCancellation
 * Focus: LIFO Rollback using Stack (v10.0)
 */

class CancellationServiceV10 {
    private Map<String, Integer> inventory = new HashMap<>();
    private Set<String> activeBookings = new HashSet<>();
    private Stack<String> cancellationHistory = new Stack<>();

    public void setup(String type, int count) {
        inventory.put(type, count);
    }

    public void confirmBooking(String resId) {
        activeBookings.add(resId);
        System.out.println("[System] Booking " + resId + " confirmed.");
    }

    public void processCancellation(String resId, String roomType) {
        System.out.println("\n--- Cancelling: " + resId + " ---");

        if (!activeBookings.contains(resId)) {
            System.err.println("ERROR: Reservation " + resId + " does not exist.");
            return;
        }

        // LIFO Rollback using Stack
        cancellationHistory.push(resId);

        // Restore Inventory
        int current = inventory.getOrDefault(roomType, 0);
        inventory.put(roomType, current + 1);

        // Remove from Active State
        activeBookings.remove(resId);

        System.out.println("[SUCCESS] Rollback complete. Room released to inventory.");
        System.out.println("Last cancelled (Stack Top): " + cancellationHistory.peek());
    }
}

public class UseCase10BookingCancellation {
    public static void main(String[] args) {
        System.out.println("=== Use Case 10: Inventory Rollback ===");
        CancellationServiceV10 service = new CancellationServiceV10();

        service.setup("Single", 5);
        service.confirmBooking("RES-101");
        service.confirmBooking("RES-102");

        service.processCancellation("RES-102", "Single");
        service.processCancellation("FAKE-999", "Single");
    }
}