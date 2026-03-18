import java.util.HashMap;
import java.util.Map;

/**
 * UseCase3InventorySetup.java
 * Focus: Centralized State Management using HashMap (Version 3.0)
 */

// We add 'V3' to avoid duplicate class errors in IntelliJ
abstract class RoomV3 {
    private String type;
    public RoomV3(String type) { this.type = type; }
    public String getType() { return type; }
}

class SingleRoomV3 extends RoomV3 { public SingleRoomV3() { super("Single"); } }
class DoubleRoomV3 extends RoomV3 { public DoubleRoomV3() { super("Double"); } }

class RoomInventoryV3 {
    private Map<String, Integer> inventory = new HashMap<>();

    public void addRooms(String type, int count) {
        inventory.put(type, count);
    }

    public void showInventory() {
        System.out.println("\n--- Current Inventory (HashMap) ---");
        inventory.forEach((type, count) ->
                System.out.println("Room: " + type + " | Left: " + count));
    }
}

public class UseCase3InventorySetup {
    public static void main(String[] args) {
        System.out.println("=== Use Case 3: Centralized Inventory ===");

        RoomInventoryV3 hotelStore = new RoomInventoryV3();

        // Registering rooms into the HashMap
        hotelStore.addRooms("Single", 10);
        hotelStore.addRooms("Double", 8);

        hotelStore.showInventory();
    }
}