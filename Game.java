import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

// Runs Escape Miami. Run this class to play:
//   javac *.java
//   java Game
//
// It ties together the map, movement, ghost, command parser, searching, inventory,
// crosswalk, bagel scene and the win/lose screens.
public class Game {

    private enum Outcome { CONTINUE, RESTART, QUIT, WON, CAUGHT, HIT_BY_CAR, ONION }

    private final Scanner in;
    private final Random rand;
    private final GameMap map;
    private final PlayerMovement movement;
    private final Ghost ghost;
    private final GhostTracker tracker;

    private Inventory inventory;
    private SearchSpots searchSpots;
    private boolean powerOn;
    private boolean deliVisited;
    private String playerName = "Player";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        new Game(scanner, new Random()).run();
        scanner.close();
    }

    public Game(Scanner in, Random rand) {
        this.in = in;
        this.rand = rand;
        this.map = new GameMap();
        this.movement = new PlayerMovement(map);
        this.ghost = new Ghost();
        this.tracker = new GhostTracker("left");
        resetState();
    }

    private void resetState() {
        map.reset();
        ghost.reset();
        inventory = new Inventory();
        searchSpots = new SearchSpots(rand);
        powerOn = false;
        deliVisited = false;
    }

    // ---------------------------------------------------------------- main loop

    public void run() {
        System.out.println("Enter your name");
        String name = readLine();
        if (name == null) {
            return;
        }
        if (!name.trim().isEmpty()) {
            playerName = name.trim();
        }

        boolean playAgain = true;
        while (playAgain) {
            resetState();
            start();
            playAgain = playRound();
        }
        System.out.println("Thanks for playing Escape Miami!");
    }

    // Req 1 - story intro, then the player is in the dark dorm room
    private void start() {
        System.out.println();
        CommandParser.start(playerName);
        System.out.println();
        System.out.println("Type in what you would like to do! For a list of commands type \"help\"");
        System.out.println();
        describeRoom();
    }

    // returns true to play again, false to quit
    private boolean playRound() {
        while (true) {
            System.out.print("> ");
            String line = readLine();
            if (line == null) {
                return false;
            }

            Outcome result = handle(line);
            switch (result) {
                case RESTART:
                    System.out.println("Restarting...");
                    return true;
                case QUIT:
                    return false;
                case CAUGHT:
                    return GameOverScreen.show(in);
                case HIT_BY_CAR:
                    return GameOverScreen.show(in, "You try to cross quickly, but you are hit by a big truck and are gravely injured. "
                            + "Turns out the ghost wasn't the only danger!");
                case ONION:
                    return GameOverScreen.show(in, "The onion gets you. The Bagel and Deli has claimed another victim.");
                case WON:
                    return GameOverScreen.showWin(in, "You win the game! The ghost of Peabody is the furthest thing from your mind.");
                default:
                    break;
            }
        }
    }

    private String readLine() {
        return in.hasNextLine() ? in.nextLine() : null;
    }

    // ---------------------------------------------------------------- command handling (Req 2)

    private Outcome handle(String raw) {
        String cmd = CommandParser.commandReader(raw);
        if (cmd == null || cmd.isEmpty()) {
            return Outcome.CONTINUE;
        }

        switch (cmd) {
            case "restart":
                return Outcome.RESTART;                       // Req 22
            case "quit":
            case "exit":
                return Outcome.QUIT;
            case "help":
                help();
                break;
            case "look":
                describeRoom();
                break;
            case "listen":
                listen();
                break;
            case "search":
                searchRoom();
                break;
            case "inventory":
            case "inv":
            case "i":
            case "cash":
                inventory.showInventory();
                break;
            case "restore":
            case "restore power":
            case "power":
                restorePower();
                break;
            case "make":
            case "make bagel":
            case "bagel":
                return makeBagel();
            case "use":
                System.out.println("Use what? Try \"use <item>\" (check your inventory).");
                break;
            case "cross":
                if (map.isAtCrosswalk()) {
                    return move("forward");
                }
                System.out.println("There is no street to cross here.");
                break;
            default:
                if (cmd.startsWith("use ")) {
                    useItem(cmd.substring(4).trim());
                } else {
                    return move(cmd);                         // left/right/forward/back/3rd/2nd/1st/basement
                }
        }
        return Outcome.CONTINUE;
    }

    // Req 3 - your help list plus whatever else works at this spot
    private void help() {
        CommandParser.help();
        System.out.println();
        if (isDark()) {
            System.out.println("Right now: it's dark, so try a direction and feel your way.");
        } else {
            System.out.println("Right now you can move: " + String.join(", ", map.getExits()));
        }
        if (map.isAtPowerRoom()) {
            System.out.println("Here you can: restore power (you need something for the panel).");
        }
        if (map.isAtCrosswalk()) {
            System.out.println("Here you can: go forward to cross the street (pick a safe moment!).");
        }
        if (map.isAtDeliCounter()) {
            System.out.println("Here you can: make bagel (costs " + Inventory.formatCash(BagelAndDeli.COST) + ").");
        }
    }

    // ---------------------------------------------------------------- movement + ghost (Req 4, 10, 12, 13, 17)

    private Outcome move(String dir) {
        if (!map.canMove(dir)) {
            System.out.println("You can't go that way.");
            return Outcome.CONTINUE;
        }

        // the front doors of Peabody are electric, so you can't leave until the power is restored
        if (map.getCurrentRoom().equals("1st floor common room") && dir.equals("forward") && !powerOn) {
            System.out.println("The front doors are electric and they won't budge. You need to restore the power first.");
            return Outcome.CONTINUE;
        }

        // Req 17 - stepping off the curb
        if (map.isAtCrosswalk() && dir.equals("forward")) {
            Crosswalk.Result crossing = Crosswalk.run(in, rand);
            if (crossing == Crosswalk.Result.HIT) return Outcome.HIT_BY_CAR;
            if (crossing == Crosswalk.Result.RESTART) return Outcome.RESTART;
            if (crossing == Crosswalk.Result.QUIT) return Outcome.QUIT;
        }

        boolean wasOutside = ghost.isOutside();

        movement.move(dir);
        ghost.setOutside(map.isOutside());   // Req 12 / 13

        // the ghost moves spot by spot too (or teleports) after every move you make
        String here = map.getCurrentRoom();
        boolean hit = ghost.getRoom().equals(here);          // you walked into the ghost
        if (!hit && !map.isAtDeli() && !map.isAtDeliCounter()) {
            String note = ghost.takeTurn(map, here);
            if (!note.isEmpty()) {
                System.out.println(note);
            }
            hit = ghost.getRoom().equals(here);               // the ghost walked into you
        }

        if (hit) {
            ghost.hit();
            System.out.println("The ghost was right there!");
            System.out.println(ghost.closenessMessage());
            if (ghost.isCaught()) {
                return Outcome.CAUGHT;
            }
            System.out.println("You scramble away and the ghost vanishes into the dark.");
            ghost.teleportAway(map, here);
        } else if (map.isOutside() && !wasOutside) {
            System.out.println(ghost.closenessMessage());
        }

        describeRoom();
        return roomEvents();
    }

    private Outcome roomEvents() {
        if (map.isAtPowerRoom() && !powerOn) {
            System.out.println("You feel a breaker panel on the wall. One fuse slot is empty.");
        }
        if (map.isAtDeli() && !deliVisited) {    // Req 19
            deliVisited = true;
            System.out.println("Finally, you made it to Bagel and Deli! However, there are no employees around.");
            System.out.println("You worked too hard to get here, so you decide to make a sandwich yourself.");
            System.out.println("Your morals say you should pay the shop for your supplies. The deli counter is straight ahead.");
        }
        if (map.isAtDeliCounter()) {
            return makeBagel();
        }
        return Outcome.CONTINUE;
    }

    // ---------------------------------------------------------------- visibility (Req 5, 13, 14)

    // indoors with no power and no flashlight you only see a tiny spotlight
    private boolean isDark() {
        return !powerOn && !inventory.hasItem("flashlight") && !map.isOutside();
    }

    private void describeRoom() {
        if (isDark()) {
            String full = map.getDescription();
            int dot = full.indexOf(". ");
            String firstSentence = (dot > 0) ? full.substring(0, dot + 1) : full;
            System.out.println("Your tiny spotlight barely lights up the area: " + firstSentence);
            System.out.println("The darkness hides the rest.");
            showDirections();
            return;
        }

        System.out.println(map.getDescription());
        if (powerOn || inventory.hasItem("flashlight")) {
            ArrayList<String> spots = searchSpots.unsearchedSpots(map.getCurrentRoom());
            if (!spots.isEmpty()) {
                System.out.println("You could search: " + String.join("; ", spots) + ".");
            }
        }
        showDirections();
    }

    // prints the ways the player can go, one per line, so the choices are easy to see
    private void showDirections() {
        System.out.println();
        if (map.getCurrentRoom().equals("stairwell")) {
            System.out.println("Which floor do you go to? Type one of:");
        } else {
            System.out.println("Which way do you go? Type one of:");
        }
        for (String exit : map.getExits()) {
            System.out.println("   -> " + exit.toUpperCase());
        }
        System.out.println();
    }

    // ---------------------------------------------------------------- listen (Req 6)

    private void listen() {
        List<String> path = map.pathDirections(map.getCurrentRoom(), ghost.getRoom(), new ArrayList<String>());
        if (path == null || path.isEmpty() || path.size() > 5) {
            System.out.println("You hold your breath and listen... nothing nearby. The ghost must be far away.");
            System.out.println(ghost.closenessMessage());
            return;
        }

        String dir = path.get(0);   // the first step you would take to reach the ghost
        if (dir.equals("3rd") || dir.equals("2nd") || dir.equals("1st")) {
            System.out.println("You hold your breath and listen... a cold moaning drifts down from the " + dir + " floor.");
        } else if (dir.equals("basement")) {
            System.out.println("You hold your breath and listen... slow, wet footsteps echo up from the basement.");
        } else {
            tracker.setGhostDirection(dir.equals("back") ? "behind" : dir);
            System.out.println(tracker.listen());
        }
        if (path.size() == 1) {
            System.out.println("It is only one step away!");
        }
        System.out.println(ghost.closenessMessage());
    }

    // ---------------------------------------------------------------- search / items (Req 7, 14, 15, 16)

    private void searchRoom() {
        boolean hadFlashlight = inventory.hasItem("flashlight");
        searchSpots.searchRoom(map.getCurrentRoom(), inventory);
        if (!hadFlashlight && inventory.hasItem("flashlight")) {
            System.out.println("Click! The flashlight works. You can see much better now, and spot things worth searching.");
        }
    }

    private void useItem(String item) {
        if (!inventory.hasItem(item)) {
            System.out.println("You don't have a " + item + ".");
        } else if (item.equals("flashlight")) {
            System.out.println("Your flashlight is already on. It helps you see what you can search.");
        } else if (item.equals("fuse")) {
            restorePower();
        } else {
            System.out.println("You can't use that here.");
        }
    }

    // ---------------------------------------------------------------- restore power (Req 9)

    private void restorePower() {
        if (powerOn) {
            System.out.println("The power is already on.");
        } else if (!map.isAtPowerRoom()) {
            System.out.println("There is nothing to restore here. Find the power room in the basement.");
        } else if (!inventory.hasItem("fuse")) {
            System.out.println("The panel is missing a fuse. You need to find one before the power can come back on. perhaps one of the main rooms of a floor will have one.");
        } else {
            powerOn = true;
            System.out.println("You slot the fuse in and throw the breaker. The whole building hums and the lights flicker on!");
            System.out.println("Doors bang open upstairs. You hear cheering. You saved the rest of the students!");
            System.out.println("The ghost is still out there, but now you can see where you are going.");
        }
    }

    // ---------------------------------------------------------------- bagel (Req 19, 20, 21)

    private Outcome makeBagel() {
        if (!map.isAtDeliCounter()) {
            System.out.println("You need to be behind the deli counter to make a bagel.");
            return Outcome.CONTINUE;
        }
        BagelAndDeli.Result result = BagelAndDeli.run(in, inventory);
        switch (result) {
            case WON:   return Outcome.WON;
            case ONION: return Outcome.ONION;
            case QUIT:  return Outcome.QUIT;
            default:    return Outcome.CONTINUE;
        }
    }
}
