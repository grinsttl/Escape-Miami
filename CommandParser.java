//Camille Meacham
//(This class used to be EscapeMiami. The game loop now lives in Game.java, the crosswalk
// in Crosswalk.java and the bagel scene in BagelAndDeli.java.)

import java.util.Arrays;
import java.util.List;

public class CommandParser {

    // moves: the 4 directions plus the stairwell floors
    private static final List<String> MOVES =
            Arrays.asList("left", "right", "forward", "back", "3rd", "2nd", "1st", "basement");

    private static final List<String> COMMANDS = Arrays.asList(
            "listen", "search", "help", "look", "inventory", "inv", "i", "cash",
            "restore", "restore power", "power", "make", "make bagel", "bagel", "cross",
            "restart", "quit", "exit");

    // Req 1 - story intro
    public static void start(String name) {
        String message = "Welcome " + name + "! The ghost of Peabody haunts your hall, but you are starving! " + System.lineSeparator() +
        "Bagel and Deli sounds pretty good to you. " + System.lineSeparator() +
        "To get your lunch, you need to escape the " + System.lineSeparator() +
        "hall and restore the power (the breaker is somewhere in the basement). You also have to make it to Uptown " + System.lineSeparator() +
        "with $10 in your pocket, all while hoping the ghost won't catch you. " + System.lineSeparator() +  
        "The power is out and all you have is a tiny spotlight. Good Luck!";
        System.out.println(message);
    }

    //This reads the player input and determines whether it is valid or not.
    //Returns the cleaned-up command if it is valid, "" for a blank line, or null if it is not a command.
    public static String commandReader(String command) {

        //Command converted to a lower case string and gets rid of leading/trailing white space
        command = command.toLowerCase().trim().replaceAll("\\s+", " ");

        if (command.isEmpty()) {
            return "";
        }
        if (command.startsWith("go ")) {
            command = command.substring(3);
        } else if (command.startsWith("move ")) {
            command = command.substring(5);
        }
        if (command.equals("foward")) {   // typo that was in the original code
            command = "forward";
        }

        if (MOVES.contains(command) || COMMANDS.contains(command)
                || command.equals("use") || command.startsWith("use ")) {
            return command;
        }

        System.out.println("This command is not in the command list!");
        return null;
    }

    // Req 3
    public static void help() {
        System.out.println("Valid Commands:");
        System.out.println("Left: Move left");
        System.out.println("Right: Move right");
        System.out.println("Forward: Move forward");
        System.out.println("Back: Move back");
        System.out.println("3rd / 2nd / 1st / Basement: Take the stairs to that floor (in the stairwell)");
        System.out.println("Listen: Listen to see if the ghost is nearby (don't go the way you hear it!)");
        System.out.println("Search: Check a room for items that could be useful to you");
        System.out.println("Inventory: Shows your items and your cash");
        System.out.println("Look: Look around the room again");
        System.out.println("Help: Displays a list of valid commands");
        System.out.println("Use: See if one of the items in your inventory can be of use (use <item>)");
        System.out.println("Restore Power: Turn the power on (in the basement power room)");
        System.out.println("Make Bagel: Make your bagel (behind the deli counter)");
        System.out.println("Restart: Start over");
        System.out.println("Quit: Exit the game");
    }
}
