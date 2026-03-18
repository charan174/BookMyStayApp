import java.util.*;

/**
 * UseCase6RoomAllocationService.java
 * Focus: Preventing Double-Booking using Set and Atomic Updates (Version 6.0)
 */

// --- 1. Models ---
class ReservationV6 {
    String guestName;
    String roomType;
    public ReservationV6(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

// --- 2. Inventory and Allocation Manager ---
class BookingServiceV6 {
    private Map<String, Integer> inventory = new HashMap<>();
    private Map<String, Set<String>> allocatedRooms = new HashMap<>();
    private int idCounter = 101; // Simple counter to generate unique Room IDs

    public void setupInventory(String type, int count) {
        inventory.put(type, count);
        allocatedRooms.put(type, new HashSet<>()); // Initialize empty Set for each type
    }

    /**
     * Processes the Queue and performs Atomic Allocation
     */
    public void processRequests(Queue<ReservationV6> queue) {
        System.out.println("\n--- Processing Booking Queue ---");

        while (!queue.isEmpty()) {
            ReservationV6 request = queue.poll(); // Dequeue (FIFO)
            int available = inventory.getOrDefault(request.roomType, 0);

            if (available > 0) {
                // Generate a Unique ID (e.g., SINGLE-101)
                String roomId = request.roomType.toUpperCase() + "-" + idCounter++;

                // Set ensures uniqueness - if add() returns false, it's a duplicate
                if (allocatedRooms.get(request.roomType).add(roomId)) {
                    // Update Inventory immediately (Atomic-like operation)
                    inventory.put(request.roomType, available - 1);

                    System.out.println("[CONFIRMED] " + request.guestName + " assigned to " + roomId);
                }
            } else {
                System.out.println("[FAILED] " + request.guestName + ": No " + request.roomType + " rooms available.");
            }
        }
    }

    public void showFinalStatus() {
        System.out.println("\n--- Final System State ---");
        inventory.forEach((type, count) -> {
            System.out.println(type + " - Remaining: " + count + " | Occupied IDs: " + allocatedRooms.get(type));
        });
    }
}

// --- 3. Main Application Class ---
public class UseCase6RoomAllocationService {
    public static void main(String[] args) {
        System.out.println("***********************************************");
        System.out.println("   Book My Stay - Room Allocation Service (v6.0) ");
        System.out.println("***********************************************");

        // 1. Setup Service and Inventory
        BookingServiceV6 service = new BookingServiceV6();
        service.setupInventory("Single", 2); // Only 2 rooms available
        service.setupInventory("Suite", 1);  // Only 1 suite available

        // 2. Create a Queue of Requests (Use Case 5 logic)
        Queue<ReservationV6> requestQueue = new LinkedList<>();
        requestQueue.add(new ReservationV6("Alice", "Single"));
        requestQueue.add(new ReservationV6("Bob", "Suite"));
        requestQueue.add(new ReservationV6("Charlie", "Single"));
        requestQueue.add(new ReservationV6("Diana", "Single")); // This should fail (Inventory empty)

        // 3. Process the requests
        service.processRequests(requestQueue);

        // 4. Final Audit
        service.showFinalStatus();

        System.out.println("\n***********************************************");
        System.out.println("Allocation Complete. Double-booking prevented via Set.");
    }
}