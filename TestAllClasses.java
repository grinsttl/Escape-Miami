import java.util.ArrayList;
import java.util.Scanner;

/**
 * Lightweight, dependency-free smoke tests for the project's classes.
 * Run with: javac *.java && java TestAllClasses
 */
public class TestAllClasses {

    private static int testsRun = 0;

    public static void main(String[] args) {
        testEscapeMiami();
        testGameMap();
        testPlayerMovement();
        testGhost();
        testInventory();
        testSearch();
        testGameOverScreen();

        System.out.println("Passed " + testsRun + " tests.");
    }

    private static void testEscapeMiami() {
        // These methods currently print messages; this verifies they can be called.
        EscapeMiami.start();
        EscapeMiami.commandReader("listen");
        EscapeMiami.main(new String[0]);
        pass("EscapeMiami entry points run");
    }

    private static void testGameMap() {
        GameMap map = new GameMap();
        equal("bed", map.getCurrentRoom(), "map starts in bed");
        equal("You are by your bed. The sheets are cold and it is too dark to see much.",
                map.getDescription(), "starting room description");
        check(map.getExits().contains("right"), "bed has a right exit");
        check(map.canMove("right"), "bed can move right");
        check(!map.canMove("left"), "bed cannot move left");
        check(!map.validatemove("left"), "invalid move is rejected");
        check(map.validatemove("right"), "valid move is accepted");
        equal("desk", map.getCurrentRoom(), "right from bed leads to desk");
        map.reset();
        equal("bed", map.getCurrentRoom(), "reset returns to bed");
    }

    private static void testPlayerMovement() {
        GameMap map = new GameMap();
        PlayerMovement movement = new PlayerMovement(map);
        check(movement.move("RIGHT"), "player movement accepts case-insensitive direction");
        equal("desk", map.getCurrentRoom(), "player movement updates the map");
        check(!movement.move("left"), "player movement rejects invalid direction");
    }

    private static void testGhost() {
        Ghost ghost = new Ghost();
        equal(0, ghost.getWrongChoices(), "ghost starts with no wrong choices");
        check(!ghost.isCaught(), "ghost has not caught player initially");
        equal("The ghost is still far away.", ghost.closenessMessage(), "initial ghost message");

        ArrayList<String> exits = new ArrayList<>();
        exits.add("left");
        exits.add("right");
        ghost.newRound(exits);
        check(exits.contains(ghost.getHintDirection()), "ghost hint is one of the available exits");
        check(ghost.checkChoice(ghost.getHintDirection()), "choosing the hinted direction is detected");
        equal(1, ghost.getWrongChoices(), "wrong choice count increments");
        equal("The ghost is getting closer...", ghost.closenessMessage(), "ghost closeness at one mistake");

        ghost.checkChoice(ghost.getHintDirection());
        check(ghost.isCaught(), "ghost catches the player after three matching choices");
        equal("The ghost has you.", ghost.closenessMessage(), "caught ghost message");
        ghost.reset();
        equal(0, ghost.getWrongChoices(), "ghost reset clears wrong choices");
        equal("", ghost.getHintDirection(), "ghost reset clears its hint");
        ghost.newRound(new ArrayList<String>());
        equal("", ghost.getHintDirection(), "empty exits produce no hint");
    }

    private static void testInventory() {
        Inventory inventory = new Inventory();
        check(!inventory.hasItem("key"), "inventory does not initially contain key");
        inventory.pickupItem("key");
        check(inventory.hasItem("key"), "inventory contains picked-up item");
        check(!inventory.hasItem("lamp"), "inventory does not contain uncollected item");
        inventory.showInventory();
    }

    private static void testSearch() {
        Search search = new Search();
        check(!search.getHasItem(), "search starts without an item");
        check(search.setHasItem(true), "search can be marked as having an item");
        check(search.getHasItem(), "search reports that it has an item");
        check(!search.setHasItem(false), "search can be marked as not having an item");
    }

    private static void testGameOverScreen() {
        check(GameOverScreen.show(new Scanner("restart\n")), "game-over screen accepts restart");
        check(!GameOverScreen.show(new Scanner("quit\n")), "game-over screen accepts quit");
        check(!GameOverScreen.show(new Scanner("unknown\nquit\n")),
                "game-over screen rejects unknown input and then accepts quit");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError("FAILED: " + description);
        }
        pass(description);
    }

    private static void equal(Object expected, Object actual, String description) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError("FAILED: " + description + " (expected " + expected
                    + ", got " + actual + ")");
        }
        pass(description);
    }

    private static void pass(String description) {
        testsRun++;
        System.out.println("PASS: " + description);
    }
}
