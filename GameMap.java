import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

// The map for the whole game. Right now it only has the dorm room.
// Later iterations: add the hallway, outside, and uptown rooms in the same way.
public class GameMap {

    // one spot on the map
    private static class Room {
        String description;
        LinkedHashMap<String, String> exits = new LinkedHashMap<>(); // direction -> room name

        Room(String description) {
            this.description = description;
        }
    }

    private HashMap<String, Room> rooms;
    private String startRoom;
    private String currentRoom;

    public GameMap() {
        rooms = new HashMap<>();
        buildDorm();
        startRoom = "bed";
        currentRoom = startRoom;
    }

    private void addRoom(String name, String description) {
        rooms.put(name, new Room(description));
    }

    private void addExit(String from, String direction, String to) {
        rooms.get(from).exits.put(direction, to);
    }

    // the dorm is a loop of 4 spots: bed -> desk -> door -> closet -> bed
    private void buildDorm() {
        addRoom("bed", "You are by your bed. The sheets are cold and it is too dark to see much.");
        addRoom("desk", "You bump into your desk. A dead lamp sits on top of it.");
        addRoom("closet", "You are in front of the closet. It smells like old laundry.");
        addRoom("door", "You are at the dorm door. The hallway is on the other side.");

        addExit("bed", "right", "desk");
        addExit("bed", "forward", "closet");

        addExit("desk", "left", "bed");
        addExit("desk", "forward", "door");

        addExit("closet", "back", "bed");
        addExit("closet", "right", "door");

        addExit("door", "back", "desk");
        addExit("door", "left", "closet");
    }

    public String getCurrentRoom() {
        return currentRoom;
    }

    public String getDescription() {
        return rooms.get(currentRoom).description;
    }

    // directions the player can go from where they are standing
    public ArrayList<String> getExits() {
        return new ArrayList<>(rooms.get(currentRoom).exits.keySet());
    }

    public boolean canMove(String direction) {
        return rooms.get(currentRoom).exits.containsKey(direction);
    }

    // moves the player if the direction is valid, returns false if not
    public boolean validatemove(String direction) {
        if (!canMove(direction)) {
            return false;
        }
        currentRoom = rooms.get(currentRoom).exits.get(direction);
        return true;
    }

    // used by restart
    public void reset() {
        currentRoom = startRoom;
    }
}
