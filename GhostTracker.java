import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

// Importing everything that is necessary for the code



/**
 * Requirement #6
 * Shows the ghosts based on hints from listen
 */
public class GhostTracker {
	
	// setting variables
    private String ghostDirection;
    private final Random random;
    private final Map<String, List<String>> hintMessages;
    private final List<String> possibleDirections = Arrays.asList("left", "right", "forward", "behind");

    
    
    public GhostTracker(String initialLocation) {
        this.ghostDirection = initialLocation.toLowerCase();
        this.random = new Random();
        this.hintMessages = new HashMap<>();
        initializeHints();
    }
    
    // Having two messages for each direction at least, left and right have 3.

    private void initializeHints() {
        hintMessages.put("left", Arrays.asList(
            "You hold your breath and listen... heavy footsteps echo to your left.",
            "Creaking floorboards suggest something cold is lurking to the left.",
            "A faint, spectral whisper drifts in from the left hallway."
        ));
        hintMessages.put("right", Arrays.asList(
            "Quiet, scraping sounds come from the hallway to your right.",
            "Footsteps echo clearly to your right...",
            "The air grows unnaturally chill to your right."
        ));
        hintMessages.put("forward", Arrays.asList(
            "Soft padding footsteps are audible straight ahead in the dark.",
            "You hear faint, rasping breathing coming from up ahead."
        ));
        hintMessages.put("behind", Arrays.asList( 
            "A sudden breeze stirs behind you, followed by slow floorboard creaks.",
            "Footsteps sound uncomfortably close... right behind you!"
        ));
    }

    // Setting the ghosts message.
    
    public void setGhostDirection(String direction) {
        if (direction != null && !direction.trim().isEmpty()) {
            this.ghostDirection = direction.trim().toLowerCase();
        }
    }
    
    // Getting the ghosts direction.

    public String getGhostDirection() {
        return this.ghostDirection;
    }
    
    /**
     * Randomly changes the ghost's direction to simulate movement during a demonstration.
     */
    public void randomizeGhostDirection() {
        int index = random.nextInt(possibleDirections.size());
        this.ghostDirection = possibleDirections.get(index);
    }
    

    /**
     * Returns a random description of whatever the ghosts location is
     */
    public String listen() {
        List<String> messages = hintMessages.get(ghostDirection);
        if (messages == null || messages.isEmpty()) {
            return "You hear eerie footsteps echoing from the " + ghostDirection + ".";
        }
        int index = random.nextInt(messages.size());
        return messages.get(index);
    }

    /**
     * Helper to help with whatever Camille's command handling process is.
     */
    public String handleCommand(String input) {
        if (input == null) return "Unrecognized command.";
        
        String command = input.trim().toLowerCase();
        if (command.equals("listen")) {
            return listen();
        }
        return "Unrecognized command: '" + input + "'";
    }

    public static void main(String[] args) {
    	GhostTracker ghost = new GhostTracker("left");

        System.out.println("Demo of the current code for Listen");

        // Simulate 5 consecutive turns where the player listens and the ghost shifts randomly
        for (int turn = 1; turn <= 5; turn++) {
            System.out.println("\n--- Turn " + turn + " ---");
            
            // Randomly move the ghost each turn
            ghost.randomizeGhostDirection();
            
            System.out.println("Actual Ghost Location: " + ghost.ghostDirection);
            System.out.println("Player Input: > listen");
            System.out.println("Output: " + ghost.handleCommand("listen"));
        }
    }
}