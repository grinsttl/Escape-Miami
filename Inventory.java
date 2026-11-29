import java.util.ArrayList;

// Item Inventory
// Allows the player to collect, store, and view items found during the game.
public class Inventory {
    
    // Stores items collected by the player
    private ArrayList<String> items;

    // Req 16 - cash the player has collected, stored in cents so the math is exact
    private int cents;

    public Inventory() {
        items = new ArrayList<>();
        cents = 0;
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
        } else {
            System.out.println("Inventory:");

            for(String item : items) {
                System.out.println("- " + item);
            }
        }

        System.out.println("Cash: " + formatCash(cents));
    }

    // checks if the player has a specific item
    public boolean hasItem(String item) {
        return items.contains(item);
    }

    // Req 16 - add a cash find
    public void addCash(int amountCents) {
        cents += amountCents;
    }

    // takes the money and returns true if the player can afford it, otherwise returns false
    public boolean spendCash(int amountCents) {
        if (cents < amountCents) {
            return false;
        }
        cents -= amountCents;
        return true;
    }

    public int getCents() {
        return cents;
    }

    // turns cents into a string like $2.50
    public static String formatCash(int amountCents) {
        return String.format("$%d.%02d", amountCents / 100, amountCents % 100);
    }

}
