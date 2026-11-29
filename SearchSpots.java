import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

// Req 7 - Search Room
// Every room can have search spots (under the bed, a plant pot...). Each spot uses
// your Search class: hasItem is true while the spot still holds something.
// A spot holds an item (flashlight, fuse), $0.50 - $5.00 in cash, or nothing.
public class SearchSpots {

    private static class Spot {
        String name;
        String item;     // null if the spot holds cash / nothing
        int cents;
        boolean searched;
        Search search = new Search();
    }

    private static final int MIN_TOTAL_CASH = 1500; // always leave enough cash on the map to afford the bagel

    private final HashMap<String, ArrayList<Spot>> spots = new HashMap<>();
    private final ArrayList<Spot> cashSpots = new ArrayList<>();

    public SearchSpots(Random rand) {
        addCash("bed", "under the bed");
        addCash("desk", "in the desk drawer");
        addCash("closet", "in a coat pocket");
        addCash("door", "in the shoe rack");
        addCash("3rd floor common room", "in the couch cushions");
        addCash("3rd floor bathroom", "in the sink cabinet");
        addCash("2nd floor common room", "in the plant pot");
        addItem("2nd floor common room", "inside the toolbox under the table", "fuse");
        addCash("1st floor common room", "in the vending machine return slot");
        addCash("1st floor bathroom", "behind the paper towel dispenser");
        addCash("Basement hallway", "on the dusty shelf");
        addItem("campus bench", "underneath the bench", "flashlight");
        addCash("campus bench", "in the trash can");
        addCash("uptown west", "in the newspaper box");
        addCash("uptown alley", "between the trash cans");
        addCash("uptown east", "in the phone booth coin return");
        rollCash(rand);
    }

    private Spot newSpot(String room, String name) {
        Spot s = new Spot();
        s.name = name;
        spots.computeIfAbsent(room, k -> new ArrayList<>()).add(s);
        return s;
    }

    private void addCash(String room, String name) {
        cashSpots.add(newSpot(room, name));
    }

    private void addItem(String room, String name, String item) {
        Spot s = newSpot(room, name);
        s.item = item;
        s.search.setHasItem(true);
    }

    // each cash spot is empty or holds $0.50-$5.00 (50 cent steps); re-roll until there is enough to win
    private void rollCash(Random rand) {
        int total;
        do {
            total = 0;
            for (Spot s : cashSpots) {
                s.cents = (rand.nextInt(10) < 3) ? 0 : 50 + 50 * rand.nextInt(10);
                s.search.setHasItem(s.cents > 0);
                total += s.cents;
            }
        } while (total < MIN_TOTAL_CASH);
    }

    public ArrayList<String> unsearchedSpots(String room) {
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Spot> list = spots.get(room);
        if (list != null) {
            for (Spot s : list) {
                if (!s.searched) {
                    names.add(s.name);
                }
            }
        }
        return names;
    }

    // searches every spot in the room
    public void searchRoom(String room, Inventory inventory) {
        ArrayList<Spot> list = spots.get(room);
        if (list == null) {
            System.out.println("You feel around but there is nothing worth searching here.");
            return;
        }

        boolean any = false;
        for (Spot s : list) {
            if (s.searched) {
                continue;
            }
            any = true;
            s.searched = true;
            if (s.search.getHasItem() && s.item != null) {
                System.out.println("You search " + s.name + " and find a " + s.item + "!");
                inventory.pickupItem(s.item);
            } else if (s.search.getHasItem()) {
                System.out.println("You search " + s.name + " and find " + Inventory.formatCash(s.cents) + "!");
                inventory.addCash(s.cents);
            } else {
                System.out.println("You search " + s.name + " but only find dust.");
            }
            s.search.setHasItem(false);
        }

        if (!any) {
            System.out.println("You already searched everything here.");
        } else {
            System.out.println("Cash: " + Inventory.formatCash(inventory.getCents()));
        }
    }
}
