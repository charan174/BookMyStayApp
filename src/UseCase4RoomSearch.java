import java.util.HashMap;
import java.util.Map;

/**
 * UseCase4RoomSearch.java
 * Focus: Read-Only Access and Search Validation (Version 4.0)
 * * This version ensures that searching for a room does not accidentally
 * modify the inventory state.
 */

// --- 1. Domain Model ---
abstract class RoomV4 {
    private String type;
    private double price;

    public RoomV4(String type, double price) {
        this.type = type;
        this.price = price;
    }

    public String getType() { return type; }
    public double getPrice() { return price; }

    public void displayDetails() {
        System.out.print("Type: " + type + " | Price: $" + price);
    }
}

class SingleRoomV4 extends RoomV4 { public SingleRoomV4() { super("Single", 100.0); } }
class DoubleRoomV4 extends RoomV4 { public DoubleRoomV4() { super("Double", 180.0); } }
class SuiteRoomV4 extends RoomV4 { public SuiteRoomV4() { super("Suite", 350.0); } }

// --- 2. Inventory Manager (State Holder) ---
class RoomInventoryV4 {
    private Map<String, Integer> inventory = new HashMap<>();

    public void addRoomType(String type, int count) {
        inventory.put(type, count);
    }

    public int getCount(String type) {
        return inventory.getOrDefault(type, 0);
    }

    public Map<String, Integer> getAllInventory() {
        // Returning the map for the Search Service to read
        return inventory;
    }
}

// --- 3. Search Service (Read-Only Logic) ---
class SearchServiceV4 {
    /**
     * Performs a search and prints only rooms that are actually available.
     * This method does NOT modify the inventory.
     */
    public void performSearch(RoomInventoryV4 inventory, RoomV4[] roomTypes) {
        System.out.println("\n--- Search Results: Available Rooms Only ---");
        boolean found = false;

        for (RoomV4 room : roomTypes) {
            int availableCount = inventory.getCount(room.getType());

            // Validation: Only show rooms if count > 0
            if (availableCount > 0) {
                room.displayDetails();
                System.out.println(" | Status: " + availableCount + " available");
                found = true;
            }
        }

        if (!found) {
            System.out.println("Sorry, no rooms are currently available.");
        }
    }
}

// --- 4. Main Application Class ---
public class UseCase4RoomSearch {
    public static void main(String[] args) {
        System.out.println("***********************************************");
        System.out.println("    Book My Stay - Room Search Service (v4.0)  ");
        System.out.println("***********************************************");

        // Setup Inventory
        RoomInventoryV4 hotelInventory = new RoomInventoryV4();
        hotelInventory.addRoomType("Single", 5);
        hotelInventory.addRoomType("Double", 0); // This room is "Sold Out"
        hotelInventory.addRoomType("Suite", 2);

        // Define Room Types in the system
        RoomV4[] roomsInSystem = {
                new SingleRoomV4(),
                new DoubleRoomV4(),
                new SuiteRoomV4()
        };

        // Initialize Search Service
        SearchServiceV4 searchService = new SearchServiceV4();

        // Perform Search
        // Notice that the "Double Room" should be filtered out because count is 0
        searchService.performSearch(hotelInventory, roomsInSystem);

        System.out.println("\n***********************************************");
        System.out.println("Search Complete. No system state was modified.");
    }
}