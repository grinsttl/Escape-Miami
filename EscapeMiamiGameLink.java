//Camille Meacham
//This is where I think the implementation of the game should go

import java.util.Scanner;

public class EscapeMiamiGameLink {

     public static void main(String[] args){
        boolean game = true;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escape Miami v1.0");
        System.out.println("Enter your name");

        String name = scanner.nextLine();

        start(name);

        System.out.println("Type in what you would like to do! For a list of commands type \"help\"");

        while(game) { //How do we know the game is over
            String command = scanner.nextLine();
            commandReader(command);
            System.out.println("What next?\n");
        }

        // Transition to game over or winning
    }

    public static void start(String name) {
        String message =
        "Welcome " + name + " The ghost of Peabody haunts your hall, but you are starving!" +
        " Bagel and Deli sounds pretty good to you." +
        " To get your lunch, you need to escape the" +
        " hall and restore the power. You also have to make it to Uptown, all while hoping the ghost won't catch you." +
        " Good Luck!";

        System.out.println(message);
    }

    //This reads the player input and determines whether it is valid or not. In a future
    //iteration, a valid input needs to be implemented
    public static void commandReader(String command) {

        //Command converted to a lower case string and gets rid of leading/trailing white space
        command = command.toLowerCase().trim();

        if (!command.equals("left") &&
            !command.equals("right") &&
            !command.equals("listen") &&
            !command.equals("search") &&
            !command.equals("use") &&
            !command.equals("help") &&
            !command.equals("forward") &&
            !command.equals("back") &&
            !command.equals("quit")) {

            System.out.println("This command is not in the command list!");
            return;
        }

        if(command.equals("help")) {
            help();
        }

        if(command.equals("left")) {

        }

        if(command.equals("right")) {

        }

        if(command.equals("forward")) {

        }

        if(command.equals("back")) {

        }

        if(command.equals("search")) {

        }

        if(command.equals("use")) {

        }

        if(command.equals("quit")) {
            System.out.println("Thanks for playing Escape Miami!");
            System.exit(0);
        }
    }

     public static void help() {
            System.out.println("Valid Commands:");
            System.out.println("Left: Move left");
            System.out.println("Right: Move right");
            System.out.println("Forward: Move forward");
            System.out.println("Back: Move back");
            System.out.println("Listen: Listen to see if the ghost is nearby");
            System.out.println("Search: Check a room for items that could be useful to you");
            System.out.println("Help: Displays a list of valid commands");
            System.out.println("Use: See if one of the items in your inventory can be of use");
            System.out.println("Quit: Exit the game");
        }

    public void crosswalk() {
        System.out.println("You are in Uptown now. You need to cross the street. Do you wait until all the cars have crossed? Or do you risk it and cross now. Choose forward to cross, and back to wait.");

        Scanner scanner = new Scanner(System.in);
        String command = scanner.nextLine();

        if (!command.toLowerCase().equals("back") &&
            !command.toLowerCase().equals("forward")) {

            System.out.println("Invalid command");
        }
        else {

            if (command.equalsIgnoreCase("back")){
                System.out.println("You wait a moment for all the cars to pass you! You wouldn't want to get ran over! Then you safely cross the street and make it to Bagel and Deli");
                this.bagelAndDeli();
            }
            else {
                System.out.println("You try to cross quickly, but you are hit by a big truck and are gravely injured. Turns out the ghost wasn't the only danger!");
                // gameOver(); //Will we have a game over method that presents a message
                             // and/or resets everything
            }
        }
    }

    public void bagelAndDeli() {
        System.out.println("Finally, You made it to Bagel and Deli! However, there are no employees around. You worked too hard to get here, so you decide to just make a sandwich yourself. Your morals make it so you should give the shop the money before the supplies. You reach into your pocket to see if you have $10");

        if (this.has10dollars()) {

            System.out.println("You have enough money to make the bagel!");
            System.out.println("You can put any 3 toppings you want, but remember, you're allergic to onion!");

            System.out.println("Please choose your first topping: ");

            Scanner scanner = new Scanner(System.in);

            String topping1 = scanner.nextLine();

            System.out.println("Please choose your second topping: ");
            String topping2 = scanner.nextLine();

            System.out.println("Please choose your third topping: ");
            String topping3 = scanner.nextLine();

            if (topping1.equalsIgnoreCase("onion") ||
                topping2.equalsIgnoreCase("onion") ||
                topping3.equalsIgnoreCase("onion")) {

                System.out.println("You take one bite of the bagel, but then you realize you put onion on it. You die immediately. GAME OVER!");
                //GAME OVER SCREEN
            }
            else {
                System.out.println("You eat your bagel with " +
                                   topping1 + ", " +
                                   topping2 + ", and " +
                                   topping3 + ". It's delicious");

                System.out.println("You win the game!");
                //Game over screen
            }
        }
        else {
            System.out.println("You don't have enough money! Back to Uptown it is");
            //go back to uptown
        }
    }

    public boolean has10dollars() {
        return true;
    }
}
