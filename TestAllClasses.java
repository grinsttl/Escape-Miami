import java.util.ArrayList;
import java.util.Scanner;

/**
 * Lightweight, dependency-free tests for the current project classes.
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
        // Do not call main(): it starts an interactive input loop.
        EscapeMiami.start("Test Player");
        EscapeMiami.help();
        EscapeMiami.commandReader("listen");
        pass("EscapeMiami non-interactive methods run");
    }

    private static void testGameMap() {
        GameMap map = new GameMap();
        equal("bed", map.getCurrentRoom(), "map starts in bed");
        check(!map.isOutside(), "starting room is indoors");
        check(!map.isAtCrosswalk(), "starting room is not the crosswalk");
        check(!map.isAtPowerRoom(), "starting room is not the power room");
        check(!map.isAtDeli() && !map.isAtDeliCounter(), "starting room is not in the deli");
        check(map.getFullDescription().contains("You can go:"), "full description includes exits");
        check(map.getExits().contains("right"), "bed has a right exit");
        check(map.canMove("right"), "bed can move right");
        check(!map.canMove("left"), "bed cannot move left");
        check(!map.validatemove("left"), "invalid move is rejected");
        check(map.validatemove("right"), "valid move is accepted");
        equal("desk", map.getCurrentRoom(), "right from bed leads to desk");
        map.reset();
        equal("bed", map.getCurrentRoom(), "reset returns to bed");

        // Follow the stairwell to the power room.
        move(map, "right", "desk");
        move(map, "forward", "door");
        move(map, "forward", "peabody halls 3rd floor");
        move(map, "right", "3rd floor common room");
        move(map, "right", "stairwell");
        move(map, "basement", "Basement hallway");
        move(map, "forward", "Basement power room");
        check(map.isAtPowerRoom(), "map identifies the basement power room");
        check(!map.isOutside(), "basement is still indoors");

        // Navigate to the deli along the new exterior route.
        map.reset();
        move(map, "right", "desk");
        move(map, "forward", "door");
        move(map, "forward", "peabody halls 3rd floor");
        move(map, "right", "3rd floor common room");
        move(map, "right", "stairwell");
        move(map, "1st", "1st floor hallway");
        move(map, "right", "1st floor common room");
        move(map, "forward", "outside peabody");
        check(map.isOutside(), "map identifies outside Peabody as outdoors");
        move(map, "forward", "campus lawn");
        move(map, "forward", "campus path");
        move(map, "forward", "crosswalk");
        check(map.isAtCrosswalk(), "map identifies the crosswalk");
        move(map, "forward", "uptown west");
        move(map, "right", "uptown center");
        move(map, "forward", "bagel and deli");
        check(map.isAtDeli(), "map identifies the deli");
        move(map, "forward", "deli counter");
        check(map.isAtDeliCounter(), "map identifies the deli counter");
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
        equal("The ghost is still far away.", ghost.closenessMessage(), "initial indoor ghost message");
        check(!ghost.isOutside(), "ghost starts indoors");

        ArrayList<String> exits = new ArrayList<>();
        exits.add("back");
        exits.add("left");
        ghost.newRound(exits);
        equal("left", ghost.getHintDirection(), "ghost avoids back when another exit is available");
        check(ghost.checkChoice("LEFT"), "matching the hint is case-insensitive");
        equal(1, ghost.getWrongChoices(), "wrong choice count increments");
        equal("The ghost is getting closer...", ghost.closenessMessage(), "indoor message at one mistake");
        check(!ghost.checkChoice("back"), "non-matching choice does not count as a mistake");
        ghost.checkChoice("left");
        equal("The ghost is right behind you!", ghost.closenessMessage(), "indoor message at two mistakes");
        ghost.checkChoice("left");
        check(ghost.isCaught(), "ghost catches the player after three matching choices");
        equal("The ghost has you.", ghost.closenessMessage(), "caught ghost message");

        ghost.setOutside(true);
        check(ghost.isOutside(), "ghost can be set to follow outdoors");
        equal("The ghost has you.", ghost.closenessMessage(), "outside caught message");
        ghost.reset();
        equal(0, ghost.getWrongChoices(), "ghost reset clears wrong choices");
        equal("", ghost.getHintDirection(), "ghost reset clears its hint");
        check(!ghost.isOutside(), "ghost reset clears outside state");
        equal("The ghost is still far away.", ghost.closenessMessage(), "reset restores indoor message");

        ghost.setOutside(true);
        equal("The ghost glides out of Peabody and drifts across the lawn after you.",
                ghost.closenessMessage(), "outdoor message at zero mistakes");
        ghost.newRound(new ArrayList<String>());
        equal("", ghost.getHintDirection(), "empty exits produce no hint");
        ArrayList<String> onlyBack = new ArrayList<>();
        onlyBack.add("back");
        ghost.newRound(onlyBack);
        equal("back", ghost.getHintDirection(), "back is used if it is the only exit");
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
        check(!GameOverScreen.show(new Scanner("")), "game-over screen returns false at end of input");
    }

    private static void move(GameMap map, String direction, String expectedRoom) {
        check(map.validatemove(direction), "map moves " + direction + " to " + expectedRoom);
        equal(expectedRoom, map.getCurrentRoom(), "current room is " + expectedRoom);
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
