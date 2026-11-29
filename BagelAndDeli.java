import java.util.Scanner;

// Req 20 - Pay and Make Bagel (was bagelAndDeli() in EscapeMiami)
public class BagelAndDeli {

    public enum Result { NOT_ENOUGH, WON, ONION, QUIT }

    public static final int COST = 1000; // $10.00 in cents

    public static Result run(Scanner in, Inventory inventory) {
        System.out.println("You reach into your pocket to see if you have $10...");

        if (inventory.getCents() < COST) {
            System.out.println("You only have " + Inventory.formatCash(inventory.getCents()) + ". You don't have enough money! "
                    + "Keep searching for cash, then come back and type \"make bagel\".");
            return Result.NOT_ENOUGH;
        }

        inventory.spendCash(COST);
        System.out.println("You have enough money to make the bagel! You leave " + Inventory.formatCash(COST) + " in the register.");
        System.out.println("You can put any 3 toppings you want, but remember, you're allergic to onion!");

        String bagel = ask(in, "Please choose your bagel (plain, sesame, everything...): ");
        if (bagel == null) return Result.QUIT;
        String spread = ask(in, "Please choose your spread (cream cheese, butter...): ");
        if (spread == null) return Result.QUIT;
        String topping1 = ask(in, "Please choose your first topping: ");
        if (topping1 == null) return Result.QUIT;
        String topping2 = ask(in, "Please choose your second topping: ");
        if (topping2 == null) return Result.QUIT;
        String topping3 = ask(in, "Please choose your third topping: ");
        if (topping3 == null) return Result.QUIT;

        // (fixed: the original only checked topping2 for onion)
        if (topping1.equals("onion") || topping2.equals("onion") || topping3.equals("onion")) {
            System.out.println("You take one bite of the bagel, but then you realize you put onion on it. You die immediately.");
            return Result.ONION;
        }

        System.out.println("You eat your " + bagel + " bagel with " + spread + ", " + topping1 + ", " + topping2
                + " and " + topping3 + ". It's delicious");
        return Result.WON;
    }

    // asks until the player types something; null means quit / end of input
    private static String ask(Scanner in, String prompt) {
        while (true) {
            System.out.println(prompt);
            System.out.print("> ");
            if (!in.hasNextLine()) {
                return null;
            }
            String answer = in.nextLine().trim().toLowerCase();
            if (answer.equals("quit")) {
                return null;
            }
            if (!answer.isEmpty()) {
                return answer;
            }
        }
    }
}
