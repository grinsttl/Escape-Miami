import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.HashMap;
import java.util.LinkedHashMap;

// The map for the whole game.
// Layout:  dorm -> Peabody (3rd, 2nd, 1st, basement) -> outside -> crosswalk -> uptown -> Bagel and Deli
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
        buildPeabody();
        buildOutside();
        buildUptown();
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
        addExit("door", "forward", "peabody halls 3rd floor");
    }

    // Peabody: 3rd floor, 2nd floor, 1st floor and the basement, all connected by the stairwell.
    // Each floor has a hallway with a common room on the right and a bathroom on the left.
    private void buildPeabody() {
        addRoom("peabody halls 3rd floor", "You are in Peabody Halls 3rd floor. The ghost of Peabody is loose.");
        addRoom("3rd floor common room", "You are in the 3rd floor common room. you can hardly see anything in the dark.");
        addRoom("3rd floor bathroom", "You are in the 3rd floor bathroom. You are backed in a corner I hope the ghost doesn't find you.");
        addRoom("stairwell", "You are in the stairwell. you can go to any other floor from here.");
        addRoom("2nd floor hallway", "You are in the 2nd floor hallway. The ghost is still loose.");
        addRoom("2nd floor common room", "You are in the 2nd floor. The darkness is overwhelming. You can hardly see anything.");
        addRoom("2nd floor bathroom", "You are in the 2nd floor bathroom. what are you doing here? The ghost is still loose.");
        addRoom("1st floor hallway", "You are in the 1st floor hallway. I can see the common room and the exit from here.");
        addRoom("1st floor common room", "You are in the 1st floor common room. The exit looks promising.");
        addRoom("1st floor bathroom", "You are in the 1st floor bathroom. what a messy place. The ghost must have done this.");
        addRoom("Basement hallway", "You are in the basement hallway. I can see the power room from here.");
        addRoom("Basement power room", "You are in the basement power room. maybe turning on the power will help you see better.");

        // 3rd floor
        addExit("peabody halls 3rd floor", "right", "3rd floor common room");
        addExit("peabody halls 3rd floor", "left", "3rd floor bathroom");
        addExit("peabody halls 3rd floor", "back", "door");           // back into the dorm

        addExit("3rd floor common room", "left", "peabody halls 3rd floor");
        addExit("3rd floor common room", "right", "stairwell");

        addExit("3rd floor bathroom", "right", "peabody halls 3rd floor");

        // stairwell connects every floor
        addExit("stairwell", "3rd", "3rd floor common room");
        addExit("stairwell", "2nd", "2nd floor hallway");
        addExit("stairwell", "1st", "1st floor hallway");
        addExit("stairwell", "basement", "Basement hallway");

        // 2nd floor
        addExit("2nd floor hallway", "right", "2nd floor common room");
        addExit("2nd floor hallway", "left", "2nd floor bathroom");
        addExit("2nd floor hallway", "back", "stairwell");

        addExit("2nd floor common room", "left", "2nd floor hallway");

        addExit("2nd floor bathroom", "right", "2nd floor hallway");

        // 1st floor
        addExit("1st floor hallway", "right", "1st floor common room");
        addExit("1st floor hallway", "left", "1st floor bathroom");
        addExit("1st floor hallway", "back", "stairwell");

        addExit("1st floor common room", "left", "1st floor hallway");
        addExit("1st floor common room", "forward", "outside peabody");   // the exit (Req 13)

        addExit("1st floor bathroom", "right", "1st floor hallway");

        // basement
        addExit("Basement hallway", "forward", "Basement power room");
        addExit("Basement hallway", "back", "stairwell");

        addExit("Basement power room", "back", "Basement hallway");
    }

    // Outside: still dark, but a little easier to see (Req 13). The ghost keeps chasing (Req 12).
    // outside peabody -> campus lawn -> campus path -> crosswalk, with a bench off the lawn
    private void buildOutside() {
        addRoom("outside peabody", "You burst out of Peabody into the cold night air. It is dark, but you can make out the lawn ahead. The ghost drifts out of the doors behind you.");
        addRoom("campus lawn", "You are on the campus lawn. The grass is wet and the streetlights are dim. The ghost is still chasing you.");
        addRoom("campus bench", "You are at a bench under a flickering lamp. Something might be hiding underneath it.");
        addRoom("campus path", "You are on the campus path. Uptown is straight ahead, and you can hear cars in the distance.");
        addRoom("crosswalk", "You are at the crosswalk. Headlights race past in the dark. You need to pick a safe moment to cross.");

        addExit("outside peabody", "back", "1st floor common room");
        addExit("outside peabody", "forward", "campus lawn");

        addExit("campus lawn", "back", "outside peabody");
        addExit("campus lawn", "left", "campus bench");
        addExit("campus lawn", "forward", "campus path");

        addExit("campus bench", "right", "campus lawn");

        addExit("campus path", "back", "campus lawn");
        addExit("campus path", "forward", "crosswalk");

        // crossing is handled in the game loop (Req 17); a safe crossing just uses "forward"
        addExit("crosswalk", "back", "campus path");
        addExit("crosswalk", "forward", "uptown west");
    }

    // Uptown: a main street with a dead-end alley, and the Bagel and Deli in the middle.
    private void buildUptown() {
        addRoom("uptown west", "You made it across. You are at the west end of the uptown street. The shops are all dark.");
        addRoom("uptown alley", "You are in a narrow alley behind the shops. It is full of trash cans and shadows.");
        addRoom("uptown center", "You are in the middle of the uptown street. The Bagel and Deli sign glows faintly ahead.");
        addRoom("uptown east", "You are at the east end of the uptown street. The ghost's cold presence is close.");
        addRoom("bagel and deli", "You are inside the Bagel and Deli. The employees have been captured, so you will have to make your own bagel.");
        addRoom("deli counter", "You are behind the deli counter. Bagels, toppings and a cash register are all within reach.");

        addExit("uptown west", "back", "crosswalk");
        addExit("uptown west", "right", "uptown center");
        addExit("uptown west", "left", "uptown alley");

        addExit("uptown alley", "right", "uptown west");

        addExit("uptown center", "left", "uptown west");
        addExit("uptown center", "right", "uptown east");
        addExit("uptown center", "forward", "bagel and deli");

        addExit("uptown east", "left", "uptown center");

        addExit("bagel and deli", "back", "uptown center");
        addExit("bagel and deli", "forward", "deli counter");

        addExit("deli counter", "back", "bagel and deli");
    }


    // ---- helpers so the ghost can move around the map like the player ----

    public ArrayList<String> allRoomNames() {
        return new ArrayList<>(rooms.keySet());
    }

    public ArrayList<String> exitsOf(String room) {
        return new ArrayList<>(rooms.get(room).exits.keySet());
    }

    public String destination(String room, String direction) {
        return rooms.get(room).exits.get(direction);
    }

    // shortest list of directions from one room to another (BFS), never entering a blocked room.
    // returns an empty list if from == to, or null if there is no way there.
    public List<String> pathDirections(String from, String to, List<String> blocked) {
        if (from.equals(to)) {
            return new ArrayList<>();
        }
        ArrayDeque<String> queue = new ArrayDeque<>();
        java.util.HashMap<String, String> cameFrom = new java.util.HashMap<>();
        java.util.HashMap<String, String> viaDir = new java.util.HashMap<>();
        Set<String> seen = new HashSet<>();
        queue.add(from);
        seen.add(from);
        while (!queue.isEmpty()) {
            String cur = queue.poll();
            for (java.util.Map.Entry<String, String> e : rooms.get(cur).exits.entrySet()) {
                String next = e.getValue();
                if (seen.contains(next) || blocked.contains(next)) {
                    continue;
                }
                seen.add(next);
                cameFrom.put(next, cur);
                viaDir.put(next, e.getKey());
                if (next.equals(to)) {
                    ArrayList<String> path = new ArrayList<>();
                    for (String r = to; !r.equals(from); r = cameFrom.get(r)) {
                        path.add(viaDir.get(r));
                    }
                    Collections.reverse(path);
                    return path;
                }
                queue.add(next);
            }
        }
        return null;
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

    // Req 8 / 18 - the room description plus which ways the player can go
    public String getFullDescription() {
        return getDescription() + "\nYou can go: " + String.join(", ", getExits()) + ".";
    }

    // Req 12 / 13 - true once the player has left Peabody (outside, crosswalk, uptown, deli)
    public boolean isOutside() {
        switch (currentRoom) {
            case "outside peabody":
            case "campus lawn":
            case "campus bench":
            case "campus path":
            case "crosswalk":
            case "uptown west":
            case "uptown alley":
            case "uptown center":
            case "uptown east":
            case "bagel and deli":
            case "deli counter":
                return true;
            default:
                return false;
        }
    }

    // Req 17 - the game loop can check this before allowing the move across
    public boolean isAtCrosswalk() {
        return currentRoom.equals("crosswalk");
    }

    // Req 9 - the game loop can check this to offer the restore power action
    public boolean isAtPowerRoom() {
        return currentRoom.equals("Basement power room");
    }

    // Req 19 / 20 - the game loop can check these for the deli scenes
    public boolean isAtDeli() {
        return currentRoom.equals("bagel and deli");
    }

    public boolean isAtDeliCounter() {
        return currentRoom.equals("deli counter");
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
