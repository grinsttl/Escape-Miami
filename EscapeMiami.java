//Camille Meacham
//This is where I think the implementation of the game should go

import java.util.Scanner;

public class EscapeMiami {

     public static void main(String[] args){
        boolean game = true;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = scanner.nextLine();


        start(name);

        
        System.out.println("Type in what you would like to do! For a list of commands type \"help\"");
        while(game)  { //How do we know the game is over
        String command = scanner.nextLine();
        commandReader(command);
        System.out.println("What next?\n");
     }
     scanner.close();
     // Transition to game over or winning
        
    }
    
   


    public static void start(String name) {
        String message = "Welcome " + name + " The ghost of Peabody haunts your hall, but you are starving!" +
        "Bagel and Deli sounds pretty good to you." +
        "To get your lunch, you need to escape the" +
        "hall and restore the power. You also have to make it to Uptown, all while hoping the ghost won't catch you." +
        "Good Luck!";
        System.out.println(message);


    }
    //This reads the player input and determines whether it is valid or not. In a future
    //iteration, a valid input needs to be implemented
    public static void commandReader(String command) {
    
        

        //Command converted to a lower case string and gets rid of leading/trailing white space
        command = command.toLowerCase().trim();
        if (!command.equals("left") && !command.equals("right") &&!command.equals("listen") && !command.equals("search") &&
        (command.equals("use")) &&!command.equals("help")){
        
        System.out.println("This command is not in the command list!");

        if(command.equals("help")) {
            help();
        }
        if(command.equals("left")) {
            
        }
        if(command.equals("right")) {
            
        }
        if(command.equals("foward")) {
            
        }
        if(command.equals("back")) {
            
        }
        if(command.equals("search")) {
            
        }
        if(command.equals("help")) {

        }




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


        }


}
