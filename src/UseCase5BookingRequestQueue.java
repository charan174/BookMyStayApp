import java.util.LinkedList;
import java.util.Queue;

/**
 * UseCase5BookingRequestQueue.java
 * Focus: FIFO Request Handling and Fairness (Version 5.0)
 * * This version introduces a Queue to hold booking requests in the order
 * they arrive before any inventory is actually changed.
 */

// --- 1. Reservation Model ---
class ReservationV5 {
    private String guestName;
    private String roomType;

    public ReservationV5(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    @Override
    public String toString() {
        return "Guest: " + guestName + " | Requested: " + roomType;
    }
}

// --- 2. Booking Request Manager ---
class BookingQueueV5 {
    // We use LinkedList because it implements the Queue interface in Java
    private Queue<ReservationV5> requestQueue = new LinkedList<>();

    /**
     * Adds a new booking request to the end of the line.
     */
    public void enqueueRequest(ReservationV5 request) {
        requestQueue.add(request);
        System.out.println("[Queue] Added request for: " + request);
    }

    /**
     * Displays all requests currently waiting in the queue.
     */
    public void showQueue() {
        System.out.println("\n--- Current Booking Queue (Waiting List) ---");
        if (requestQueue.isEmpty()) {
            System.out.println("No pending requests.");
        } else {
            int position = 1;
            for (ReservationV5 res : requestQueue) {
                System.out.println(position + ". " + res);
                position++;
            }
        }
    }

    public boolean hasRequests() {
        return !requestQueue.isEmpty();
    }
}

// --- 3. Main Application Class ---
public class UseCase5BookingRequestQueue {
    public static void main(String[] args) {
        System.out.println("***********************************************");
        System.out.println("    Book My Stay - Booking Queue System (v5.0) ");
        System.out.println("***********************************************");

        // Initialize the Queue Manager
        BookingQueueV5 hotelQueue = new BookingQueueV5();

        // Simulate guests arriving at different times
        System.out.println("Receiving incoming requests...");
        hotelQueue.enqueueRequest(new ReservationV5("Alice", "Single"));
        hotelQueue.enqueueRequest(new ReservationV5("Bob", "Suite"));
        hotelQueue.enqueueRequest(new ReservationV5("Charlie", "Double"));
        hotelQueue.enqueueRequest(new ReservationV5("Diana", "Single"));

        // Show the order of requests
        hotelQueue.showQueue();

        System.out.println("\n[Note] No rooms have been deducted from inventory yet.");
        System.out.println("Requests are simply waiting for processing.");

        System.out.println("\n***********************************************");
        System.out.println("End of Use Case 5: FIFO Ordering Implemented.");
    }
}