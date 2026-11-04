import java.util.ArrayList;
import java.util.Random;

// Req 10 - Ghost Choice Tracking
// Keeps track of how many wrong choices the player has made.
public class Ghost {

    public static final int MAX_WRONG = 3;

    private int wrongChoices;
    private String hintDirection;
    private Random rand;

    public Ghost() {
        wrongChoices = 0;
        hintDirection = "";
        rand = new Random();
    }

    // pick a new direction for the ghost each time the player enters a new spot
    public void newRound(ArrayList<String> exits) {
        if (exits.size() == 0) {
            hintDirection = "";
        } else {
            int index = rand.nextInt(exits.size());
            hintDirection = exits.get(index);
        }
    }

    // used by the listen command
    public String getHintDirection() {
        return hintDirection;
    }

    // returns true if the player picked the direction the ghost is in
    public boolean checkChoice(String direction) {
        if (direction.equalsIgnoreCase(hintDirection)) {
            wrongChoices++;
            return true;
        }
        return false;
    }

    public int getWrongChoices() {
        return wrongChoices;
    }

    public boolean isCaught() {
        return wrongChoices >= MAX_WRONG;
    }

    public String closenessMessage() {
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

    public void reset() {
        wrongChoices = 0;
        hintDirection = "";
    }
}
