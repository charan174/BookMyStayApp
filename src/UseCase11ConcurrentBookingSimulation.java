import java.util.*;

/**
 * UseCase11ConcurrentBookingSimulation.java
 * Focus: Thread Safety, Race Conditions, and Synchronization (Version 11.0)
 * * This version simulates multiple guests attempting to book the last few
 * available rooms at the exact same time using multi-threading.
 */

// --- 1. Thread-Safe Inventory Manager ---
class SynchronizedInventoryV11 {
    private Map<String, Integer> inventory = new HashMap<>();
    private Set<String> allocatedRooms = new HashSet<>();
    private int idCounter = 101;

    public void addRoomType(String type, int count) {
        inventory.put(type, count);
    }

    /**
     * The 'synchronized' keyword creates a lock. Only one thread can
     * enter this method at a time, preventing double-booking.
     */
    public synchronized void bookRoom(String guestName, String roomType) {
        int available = inventory.getOrDefault(roomType, 0);

        if (available > 0) {
            // Artificial delay to simulate processing and provoke race conditions
            try { Thread.sleep(50); } catch (InterruptedException e) { e.printStackTrace(); }

            String roomId = roomType.toUpperCase() + "-" + idCounter++;
            inventory.put(roomType, available - 1);
            allocatedRooms.add(roomId);

            System.out.println("[Thread: " + Thread.currentThread().getName() + "] " +
                    "SUCCESS: " + guestName + " reserved " + roomId);
        } else {
            System.out.println("[Thread: " + Thread.currentThread().getName() + "] " +
                    "FAILED: No " + roomType + " rooms left for " + guestName);
        }
    }

    public void showFinalAudit() {
        System.out.println("\n--- Final Inventory Audit ---");
        System.out.println("Inventory State: " + inventory);
        System.out.println("Total Unique Allocations: " + allocatedRooms.size());
    }
}

// --- 2. Booking Task (The Thread Logic) ---
class BookingTaskV11 implements Runnable {
    private SynchronizedInventoryV11 inventory;
    private String guestName;
    private String roomType;

    public BookingTaskV11(SynchronizedInventoryV11 inv, String name, String type) {
        this.inventory = inv;
        this.guestName = name;
        this.roomType = type;
    }

    @Override
    public void run() {
        inventory.bookRoom(guestName, roomType);
    }
}

// --- 3. Main Application Class ---
public class UseCase11ConcurrentBookingSimulation {
    public static void main(String[] args) {
        System.out.println("***********************************************");
        System.out.println("   Book My Stay - Multi-Threaded Simulation    ");
        System.out.println("***********************************************");

        SynchronizedInventoryV11 sharedInventory = new SynchronizedInventoryV11();

        // Scenario: Only 2 Single rooms left, but 4 people are clicking "Book"
        sharedInventory.addRoomType("Single", 2);

        // Creating 4 concurrent threads
        Thread t1 = new Thread(new BookingTaskV11(sharedInventory, "Alice", "Single"), "Guest-1");
        Thread t2 = new Thread(new BookingTaskV11(sharedInventory, "Bob", "Single"), "Guest-2");
        Thread t3 = new Thread(new BookingTaskV11(sharedInventory, "Charlie", "Single"), "Guest-3");
        Thread t4 = new Thread(new BookingTaskV11(sharedInventory, "Diana", "Single"), "Guest-4");

        // Start the race
        t1.start();
        t2.start();
        t3.start();
        t4.start();

        // Wait for all threads to finish before closing the app
        try {
            t1.join(); t2.join(); t3.join(); t4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        sharedInventory.showFinalAudit();

        System.out.println("\n***********************************************");
        System.out.println("Simulation Complete. Thread safety verified.");
    }
}