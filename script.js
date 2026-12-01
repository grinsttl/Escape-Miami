
/*
    Hides homepage
    Shows game screen
*/

function showGame(){

    document.getElementById("home")
        .style.display = "none";

    document.getElementById("game")
        .style.display = "block";
}

/*
    Prints text to output box

    Equivalent to Java's
    System.out.println()
*/

function print(message){

    document.getElementById("output")
        .innerHTML +=
        "<p>" + message + "</p>";
}

/*
    Starts story after player
    enters name
*/

function beginAdventure(){

    let name =
        document.getElementById("playerName")
        .value;

    let message =
        "Welcome " + name +
        ". The ghost of Peabody haunts your hall, but you are starving! " +
        "Bagel and Deli sounds pretty good to you. " +
        "To get your lunch, you need to escape the hall and restore the power. " +
        "You also have to make it to Uptown while avoiding the ghost. " +
        "Good Luck!";

    print(message);

    print(
        'Type "help" for a list of commands.'
    );
}

/*
    Reads player command
*/

function processCommand(){

    let command =
        document.getElementById("commandInput")
        .value
        .toLowerCase()
        .trim();

    commandReader(command);

    print("What next?");

    document.getElementById("commandInput")
        .value = "";
}

/*
    Browser version of
    commandReader()
*/

function commandReader(command){

    if(
        command !== "left" &&
        command !== "right" &&
        command !== "forward" &&
        command !== "back" &&
        command !== "listen" &&
        command !== "search" &&
        command !== "use" &&
        command !== "help"
    ){

        print(
            "This command is not in the command list!"
        );

        return;
    }

    if(command === "help"){
        help();
    }

    if(command === "left"){
        print("You moved left.");
    }

    if(command === "right"){
        print("You moved right.");
    }

    if(command === "forward"){
        print("You moved forward.");
    }

    if(command === "back"){
        print("You moved back.");
    }

    if(command === "search"){
        print("You searched the room.");
    }

    if(command === "listen"){
        print("You listen carefully...");
    }

    if(command === "use"){
        print("You check your inventory.");
    }
}

/*
    Displays help menu
*/

function help(){

    print("Valid Commands:");

    print("Left: Move left");

    print("Right: Move right");

    print("Forward: Move forward");

    print("Back: Move back");

    print("Listen: Listen to see if the ghost is nearby");

    print("Search: Check a room for useful items");

    print("Use: Use an item");

    print("Help: Display command list");
}
