import java.util.HashMap;
import java.util.Map;

/**
 * UseCase9ErrorHandlingValidation.java
 * Focus: Custom Exceptions, Input Validation, and Guarding System State (v9.0)
 * * This version ensures the system is case-sensitive and handles
 * invalid room types or overselling gracefully.
 */

// --- 1. Custom Exception for Domain-Specific Errors ---
class BookingExceptionV9 extends Exception {
    public BookingExceptionV9(String message) {
        super(message);
    }
}

// --- 2. Validated Inventory Manager ---
class ValidatedInventoryV9 {
    private Map<String, Integer> inventory = new HashMap<>();

    public void addRoomType(String type, int count) {
        inventory.put(type, count);
    }

    /**
     * Validates and updates inventory.
     * Throws an exception if the room type doesn't exist or is sold out.
     */
    public void validateAndReserve(String requestedType) throws BookingExceptionV9 {
        // Requirement: Case-Sensitive Validation
        if (!inventory.containsKey(requestedType)) {
            throw new BookingExceptionV9("ERROR: Room type '" + requestedType + "' does not exist. (Case-sensitive check failed)");
        }

        int available = inventory.get(requestedType);

        if (available <= 0) {
            throw new BookingExceptionV9("ERROR: " + requestedType + " is currently sold out.");
        }

        // Guarding system state: Decrement only if valid
        inventory.put(requestedType, available - 1);
        System.out.println("[Success] Reservation validated for: " + requestedType);
    }
}

// --- 3. Main Application Class ---
public class UseCase9ErrorHandlingValidation {
    public static void main(String[] args) {
        System.out.println("***********************************************");
        System.out.println("   Book My Stay - Error Handling & Validation  ");
        System.out.println("***********************************************");

        ValidatedInventoryV9 hotelStore = new ValidatedInventoryV9();
        hotelStore.addRoomType("Single", 1); // Only 1 single room
        hotelStore.addRoomType("Suite", 5);

        // Test Cases for Validation
        String[] testRequests = {"Single", "single", "Penthouse", "Single"};

        for (String request : testRequests) {
            try {
                System.out.println("\nProcessing request for: " + request);
                hotelStore.validateAndReserve(request);
            } catch (BookingExceptionV9 e) {
                // Graceful Failure: Catch the error and print the message without crashing
                System.err.println(e.getMessage());
            }
        }

        System.out.println("\n***********************************************");
        System.out.println("Validation Test Complete. System remained stable.");
    }
}