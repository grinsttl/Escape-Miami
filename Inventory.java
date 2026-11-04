import java.util.ArrayList;

// Item Inventory
// Allows the player to collect, store, and view items found during the game.
public class Inventory {
    
    // Stores items collected by the player
    private ArrayList<String> items;

    public Inventory() {
        items = new ArrayList<>();
    }

    // adds an item to the player's inventory
    public void pickupItem(String item) {
        items.add(item);
        System.out.println(item + " added to inventory");
    }

    // Displays every item currently in the players inventory
    public void showInventory() {

        if(items.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        System.out.println("Inventory:");

        for(String item : items) {
            System.out.println("- " + item);
        }
    }

    // checks if the player has a specific item
    public boolean hasItem(String item) {
        return items.contains(item);
    }

}
