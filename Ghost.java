import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Req 10 - Ghost Choice Tracking
// Req 12 - Ghost Chase Outside
// The ghost now lives on the map. After every move the player makes, the ghost
// takes a turn: it usually steps one spot toward the player (just like the player,
// it can only use real exits), sometimes wanders, and sometimes teleports.
// Each time the ghost and the player end up in the same spot that is a "hit".
public class Ghost {

    public static final int MAX_WRONG = 3;

    private static final String START_ROOM = "2nd floor hallway";
    private static final int TELEPORT_CHANCE = 12; // percent per turn
    private static final int CHASE_CHANCE = 70;    // percent per turn (of the non-teleport turns)

    // the ghost can't follow you into the deli
    private static final List<String> BLOCKED = List.of("bagel and deli", "deli counter");

    private int wrongChoices;
    private String room;
    private boolean outside;
    private final Random rand;

    public Ghost() {
        rand = new Random();
        reset();
    }

    public String getRoom() {
        return room;
    }

    // Called once after each player move. Returns a message if the player should
    // notice something (teleport), otherwise "".
    public String takeTurn(GameMap map, String playerRoom) {
        if (rand.nextInt(100) < TELEPORT_CHANCE) {
            teleport(map, playerRoom);
            return "A freezing gust sweeps past you... the ghost just flickered away and reappeared somewhere else!";
        }

        if (rand.nextInt(100) < CHASE_CHANCE) {
            List<String> path = map.pathDirections(room, playerRoom, BLOCKED);
            if (path != null && !path.isEmpty()) {
                room = map.destination(room, path.get(0));
                return "";
            }
        }
        wander(map);
        return "";
    }

    // one random step through a real exit
    private void wander(GameMap map) {
        ArrayList<String> options = new ArrayList<>();
        for (String dir : map.exitsOf(room)) {
            if (!BLOCKED.contains(map.destination(room, dir))) {
                options.add(dir);
            }
        }
        if (!options.isEmpty()) {
            room = map.destination(room, options.get(rand.nextInt(options.size())));
        }
    }

    // jump to any random spot (not the player's, not the deli)
    private void teleport(GameMap map, String playerRoom) {
        ArrayList<String> options = new ArrayList<>();
        for (String r : map.allRoomNames()) {
            if (!BLOCKED.contains(r) && !r.equals(playerRoom) && !r.equals(room)) {
                options.add(r);
            }
        }
        if (!options.isEmpty()) {
            room = options.get(rand.nextInt(options.size()));
        }
    }

    // after a hit the ghost is thrown somewhere else so the player gets a chance to run
    public void teleportAway(GameMap map, String playerRoom) {
        teleport(map, playerRoom);
    }

    // the ghost and the player ended up in the same spot
    public void hit() {
        wrongChoices++;
    }

    // Req 12 - call this with gameMap.isOutside() each turn so the ghost follows the player out
    public void setOutside(boolean outside) {
        this.outside = outside;
    }

    public boolean isOutside() {
        return outside;
    }

    public int getWrongChoices() {
        return wrongChoices;
    }

    public boolean isCaught() {
        return wrongChoices >= MAX_WRONG;
    }

    public String closenessMessage() {
        if (outside) {
            return outsideMessage();
        }
        if (wrongChoices == 0) {
            return "The ghost is still far away.";
        } else if (wrongChoices == 1) {
            return "The ghost is getting closer...";
        } else if (wrongChoices == 2) {
            return "The ghost is right behind you!";
        } else {
            return "The ghost has you.";
        }
    }

    // Req 12 - the ghost chases the player outdoors and on the way uptown
    private String outsideMessage() {
        if (wrongChoices == 0) {
            return "The ghost glides out of Peabody and drifts across the lawn after you.";
        } else if (wrongChoices == 1) {
            return "The ghost is following you down the street. The air gets colder.";
        } else if (wrongChoices == 2) {
            return "The ghost is right behind you, reaching out in the dark!";
        } else {
            return "The ghost has you.";
        }
    }

    public void reset() {
        wrongChoices = 0;
        room = START_ROOM;
        outside = false;
    }
}
