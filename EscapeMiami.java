//Camille Meacham
//This is where I think the implementation of the game should go

public class EscapeMiami {

     public static void main(String[] args){
        
    }
    
   

// Cool features to implement could be to ask for the users name at the beginning
    public static void start() {
        //String user = "Player";
        String message = "Welcome! The ghost of Peabody haunts your hall, but you are starving!" +
        "Bagel and Deli sounds pretty good to you." +
        "To get your lunch, you need to escape the" +
        "hall and restore the power. You also have to make it to Uptown, all while hoping the ghost won't catch you." +
        "Good Luck!";
        System.out.println(message);


    }
    //This reads the player input and determines whether it is valid or not. In a future
    //iteration, a valid input needs to be implemented
    public static void commandReader(String command) {
        //List of commands: move north, move south, move east, move west, listen, search, grab, use, etc...
        //
        if (!command.equals("move north") && !command.equals("move south") && !command.equals("move east") && 
        !command.equals("move west") && !command.equals("listen") && !command.equals("search") && !command.equals("grab")&&
        (command.equals("use"))){
        
        System.out.println("This command is not in the command list!");



        }
    }


}
