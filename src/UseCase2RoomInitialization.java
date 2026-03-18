/**
 * UseCase2RoomInitialization.java
 * Focus: Domain Modeling and Inheritance (Version 2.0)
 */

// We add 'V2' to avoid duplicate class errors in IntelliJ
abstract class RoomV2 {
    private String type;
    private double price;

    public RoomV2(String type, double price) {
        this.type = type;
        this.price = price;
    }

    public void display() {
        System.out.println("Type: " + type + " | Price: $" + price);
    }
}

class SingleRoomV2 extends RoomV2 { public SingleRoomV2() { super("Single", 100.0); } }
class DoubleRoomV2 extends RoomV2 { public DoubleRoomV2() { super("Double", 180.0); } }

public class UseCase2RoomInitialization {
    public static void main(String[] args) {
        System.out.println("=== Use Case 2: Manual Inventory ===");

        // Creating objects
        RoomV2 s = new SingleRoomV2();
        RoomV2 d = new DoubleRoomV2();

        // Manual availability variables (The "Old" Way)
        int singleCount = 5;
        int doubleCount = 3;

        s.display();
        System.out.println("Available: " + singleCount);
        d.display();
        System.out.println("Available: " + doubleCount);
    }
}