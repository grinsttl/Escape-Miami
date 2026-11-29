import java.util.Scanner;

// Req 11 - Ghost Catches Player (lose screen)
public class GameOverScreen {

    // returns true if the player wants to restart, false if they want to quit
    public static boolean show(Scanner in) {
        System.out.println();
        System.out.println("The Ghost of Peabody wraps around you. Everything goes cold.");
        System.out.println("GAME OVER");
        System.out.println("Type 'restart' to try again or 'quit' to exit.");

        while (in.hasNextLine()) {
            System.out.print("> ");
            String answer = in.nextLine().trim().toLowerCase();
            if (answer.equals("restart")) {
                return true;
            } else if (answer.equals("quit")) {
                return false;
            } else {
                System.out.println("Please type 'restart' or 'quit'.");
            }
        }
        return false;
    }

    // added: lose screen with a custom message (hit by car, onion, etc.)
    public static boolean show(Scanner in, String message) {
        System.out.println();
        System.out.println(message);
        System.out.println("GAME OVER");
        return askRestart(in);
    }

    // added: Req 21 win screen
    public static boolean showWin(Scanner in, String message) {
        System.out.println();
        System.out.println(message);
        System.out.println("*** YOU WIN! You escaped Peabody and got your lunch! ***");
        return askRestart(in);
    }

    private static boolean askRestart(Scanner in) {
        System.out.println("Type 'restart' to try again or 'quit' to exit.");
        while (in.hasNextLine()) {
            System.out.print("> ");
            String answer = in.nextLine().trim().toLowerCase();
            if (answer.equals("restart")) {
                return true;
            } else if (answer.equals("quit")) {
                return false;
            } else {
                System.out.println("Please type 'restart' or 'quit'.");
            }
        }
        return false;
    }
}
