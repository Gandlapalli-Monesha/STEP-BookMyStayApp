/**
 * UseCase3InventorySetup.java
 *
 * Demonstrates centralized room inventory management
 * using HashMap for the Book My Stay Hotel Booking Application.
 *
 * @author Thamaraikannan G
 * @version 3.1
 */

import java.util.HashMap;
import java.util.Map;

/**
 * RoomInventory manages availability of different room types.
 * It encapsulates inventory logic and provides controlled access.
 */
class RoomInventory {
    private Map<String, Integer> inventory;

    // Initialize inventory with room types and counts
    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single Room", 5);
        inventory.put("Double Room", 3);
        inventory.put("Suite Room", 2);
    }

    // Get availability for a specific room type
    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    // Update availability (e.g., after booking or cancellation)
    public void updateAvailability(String roomType, int newCount) {
        if (inventory.containsKey(roomType)) {
            inventory.put(roomType, newCount);
        } else {
            System.out.println("Room type not found in inventory.");
        }
    }

    // Display the entire inventory state
    public void displayInventory() {
        System.out.println("=== Current Room Inventory ===");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " - Available: " + entry.getValue());
        }
    }
}

public class UseCase3InventorySetup {
    public static void main(String[] args) {
        System.out.println("Welcome to Book My Stay!");
        System.out.println("Hotel Booking System v3.1\n");

        // Initialize centralized inventory
        RoomInventory inventory = new RoomInventory();

        // Display initial state
        inventory.displayInventory();

        // Simulate an update (booking a single room)
        System.out.println("\nBooking a Single Room...");
        int currentSingle = inventory.getAvailability("Single Room");
        inventory.updateAvailability("Single Room", currentSingle - 1);

        // Display updated state
        inventory.displayInventory();

        System.out.println("\nApplication terminated.");
    }
}