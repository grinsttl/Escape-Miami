import java.util.ArrayList;
import java.util.Random;

// Req 10 - Ghost Choice Tracking
// Req 12 - Ghost Chase Outside
// Keeps track of how many wrong choices the player has made.
public class Ghost {

    public static final int MAX_WRONG = 3;

    private int wrongChoices;
    private String hintDirection;
    private boolean outside;
    private Random rand;

    public Ghost() {
        wrongChoices = 0;
        hintDirection = "";
        outside = false;
        rand = new Random();
    }

    // pick a new direction for the ghost each time the player enters a new spot
    // "back" is skipped when there are other choices so the hint points at a real decision
    public void newRound(ArrayList<String> exits) {
        ArrayList<String> choices = new ArrayList<>();
        for (String e : exits) {
            if (!e.equals("back")) {
                choices.add(e);
            }
        }
        if (choices.size() == 0) {
            choices = exits;
        }

        if (choices.size() == 0) {
            hintDirection = "";
        } else {
            int index = rand.nextInt(choices.size());
            hintDirection = choices.get(index);
        }
    }

    // Req 12 - call this with gameMap.isOutside() each turn so the ghost follows the player out
    public void setOutside(boolean outside) {
        this.outside = outside;
    }

    public boolean isOutside() {
        return outside;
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
        hintDirection = "";
        outside = false;
    }
}
