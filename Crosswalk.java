import java.util.Random;
import java.util.Scanner;

// Req 17 - Crosswalk Challenge (was crosswalk() in EscapeMiami)
// The player has to pick a safe moment to cross. Back / wait lets more cars pass,
// forward / cross goes now - and gets you hit if the road isn't clear.
public class Crosswalk {

    public enum Result { SAFE, HIT, RESTART, QUIT }

    public static Result run(Scanner in, Random rand) {
        System.out.println("You are in Uptown now. You need to cross the street. Do you wait until all the cars have crossed? Or do you risk it and cross now?");
        System.out.println("Choose forward (or cross) to cross, and back (or wait) to wait.");

        while (true) {
            int roll = rand.nextInt(100);
            boolean clear = roll >= 55;
            if (roll < 30) {
                System.out.println("Cars are streaming past in both directions.");
            } else if (roll < 55) {
                System.out.println("The road looks empty, but headlights are growing fast out of the dark.");
            } else {
                System.out.println("The last car roars past. The road is empty both ways.");
            }

            System.out.print("> ");
            if (!in.hasNextLine()) {
                return Result.QUIT;
            }
            String command = in.nextLine().trim().toLowerCase();

            if (command.equals("forward") || command.equals("cross")) {
                if (!clear) {
                    return Result.HIT;
                }
                System.out.println("You wait for the perfect moment, then safely cross the street!");
                return Result.SAFE;
            } else if (command.equals("back") || command.equals("wait")) {
                System.out.println("You wait a moment for the cars to pass you! You wouldn't want to get ran over!");
            } else if (command.equals("restart")) {
                return Result.RESTART;
            } else if (command.equals("quit")) {
                return Result.QUIT;
            } else {
                System.out.println("Invalid command");
            }
        }
    }
}
