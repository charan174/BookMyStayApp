import java.io.*;
import java.util.*;

/**
 * UseCase12DataPersistenceRecovery
 * Focus: Serialization, Deserialization, and File-based Persistence (v12.0)
 * * This version ensures that the hotel's inventory and booking history
 * survive after the application is closed.
 * * @author [Your Name]
 * @version 12.0
 */

// --- 1. Persistent Data Model ---
// Classes must implement Serializable to be saved to a file
class HotelStateV12 implements Serializable {
    private static final long serialVersionUID = 1L;
    Map<String, Integer> inventory;
    List<String> bookingHistory;

    public HotelStateV12(Map<String, Integer> inventory, List<String> history) {
        this.inventory = inventory;
        this.bookingHistory = history;
    }
}

// --- 2. Persistence Service ---
class PersistenceServiceV12 {
    private static final String FILE_NAME = "hotel_data.ser";

    /**
     * Saves the current memory state to a physical file.
     */
    public void saveState(Map<String, Integer> inventory, List<String> history) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            HotelStateV12 state = new HotelStateV12(inventory, history);
            oos.writeObject(state);
            System.out.println("[Persistence] System state saved to " + FILE_NAME);
        } catch (IOException e) {
            System.err.println("Error saving state: " + e.getMessage());
        }
    }

    /**
     * Loads the state from the file back into memory.
     */
    public HotelStateV12 loadState() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("[Persistence] No previous data found. Starting fresh.");
            return null;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            System.out.println("[Persistence] Restoring state from " + FILE_NAME + "...");
            return (HotelStateV12) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading state: " + e.getMessage());
            return null;
        }
    }
}

// --- 3. Main Application Entry ---
public class UseCase12DataPersistenceRecovery {

    public static void main(String[] args) {
        System.out.println("***********************************************");
        System.out.println("   Book My Stay - Data Persistence (v12.0)     ");
        System.out.println("***********************************************");

        PersistenceServiceV12 persistence = new PersistenceServiceV12();

        // --- STEP 1: Recovery Phase ---
        Map<String, Integer> currentInventory;
        List<String> currentHistory;

        HotelStateV12 savedData = persistence.loadState();

        if (savedData != null) {
            currentInventory = savedData.inventory;
            currentHistory = savedData.bookingHistory;
        } else {
            // Default initialization if no file exists
            currentInventory = new HashMap<>();
            currentInventory.put("Single", 10);
            currentHistory = new ArrayList<>();
        }

        // --- STEP 2: Operation Phase ---
        System.out.println("\n--- Current System State ---");
        System.out.println("Inventory: " + currentInventory);
        System.out.println("History: " + currentHistory);

        // Simulate a new booking
        System.out.println("\n[Action] Processing a new booking for 'Guest-99'...");
        currentInventory.put("Single", currentInventory.get("Single") - 1);
        currentHistory.add("Guest-99: Single Room");

        // --- STEP 3: Shutdown/Save Phase ---
        persistence.saveState(currentInventory, currentHistory);

        System.out.println("\n***********************************************");
        System.out.println("System Shutdown. Run the program again to see the recovered data!");
    }
}