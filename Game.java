import java.util.LinkedList;
import java.util.Stack;

/**
 *  This class is the main class of the "World of Zuul" application. 
 *  "World of Zuul" is a very simple, text based adventure game.  Users 
 *  can walk around some scenery. That's all. It should really be extended 
 *  to make it more interesting!
 * 
 *  To play this game, create an instance of this class and call the "play"
 *  method.
 * 
 *  This main class creates and initialises all the others: it creates all
 *  rooms, creates the parser and starts the game.  It also evaluates and
 *  executes the commands that the parser returns.
 *
 * The class provides the following methods:
 * <ul>
 *   <li>{@link #Game()} - Creates the game and initializes its internal map.</li>
 *   <li>{@link #play()} - Starts the main game loop.</li>
 *   <li>{@link #printWelcome()} - Displays the welcome message.</li>
 *   <li>{@link #createRooms()} - Creates all rooms and their exits.</li>
 *   <li>{@link #processCommand(Command)} - Processes player commands.</li>
 *   <li>{@link #printHelp()} - Prints available commands.</li>
 *   <li>{@link #goRoom(Command)} - Moves the player to another room.</li>
 *   <li>{@link #look(Command)} - Displays the player's surroundings and backpack.</li>
 *   <li>{@link #eat(Command)} - Allows the player to eat an item (cookie).</li>
 *   <li>{@link #back(Command)} - Moves the player back to the previous room.</li>
 *   <li>{@link #stackBack(Command)} - Moves the player back through room history.</li>
 *   <li>{@link #take(Command)} - Allows the player to pick up an item.</li>
 *   <li>{@link #drop(Command)} - Allows the player to drop an item.</li>
 *   <li>{@link #charge(Command)} - Charges a beamer with the current room.</li>
 *   <li>{@link #fire(Command)} - Fires the beamer, teleporting the player to a stored room.</li>
 *   <li>{@link #quit(Command)} - Handles quitting the game.</li>
 * </ul>
 * 
 * @author  Michael Kolling and David J. Barnes
 * @version 2006.03.30
 * 
 * @author Lynn Marshall
 * @version October 21, 2012
 *
 * @author David Mea Andjou
 * @version March 16, 2025
 */

public class Game
{
    private Parser parser;
    private Room currentRoom;
    private Room previousRoom;
    private Stack<Room> roomVisited;
    private LinkedList<Item> playerHands;
    private boolean cookieEaten = false;
    private int countItem = 0;
    private Backpack bag;

        
    /**
     * Create the game and initialise its internal map.
     */
    public Game()
    {
        createRooms();
        parser = new Parser();
        previousRoom = null;
        roomVisited = new Stack<Room>() ;
        playerHands = new LinkedList<Item>();
        bag = new Backpack();

    }

    /**
     * Create all the rooms and link their exits together.
     */
    private void createRooms()
    {
        Room outside, theatre, pub, lab, office;
        TransporterRoom transporterRoom;
        Item cookies = new Item("cookie", 1.0);
        Beamer beamer1 = new Beamer("beamer", 200.0);
        Beamer beamer2 = new Beamer("beamer", 400.0);
        Item mysteryFruit = new Item("MysteryFruit", 200.0);
        Item mysteryFruit1 = new Item("MysteryFruit", 200.0);


        // create the rooms
        outside = new Room("outside the main entrance of the university");
        theatre = new Room("in a lecture theatre");
        pub = new Room("in the campus pub");
        lab = new Room("in a computing lab");
        office = new Room("in the computing admin office");
        transporterRoom = new TransporterRoom("in the transporter room");


        //adding items to some rooms
        outside.addItem("tree", 400.0);
        outside.addItem("banana", 4.0);
        outside.addItem(beamer1);
        outside.addItem(mysteryFruit);
        outside.addItem(cookies);
        theatre.addItem("book", 15.0);
        theatre.addItem(cookies);
        theatre.addItem(beamer2);
        theatre.addItem(mysteryFruit1);
        pub.addItem("phone", 30.0);
        pub.addItem(cookies);
        lab.addItem("water", 10.0);
        office.addItem("backpack", 100.0);
        office.addItem(cookies);

        // initialise room exits
        outside.setExit("east", theatre);
        outside.setExit("south", lab);
        outside.setExit("west", pub);

        theatre.setExit("west", outside);
        theatre.setExit("north", transporterRoom);

        pub.setExit("east", outside);

        lab.setExit("north", outside);
        lab.setExit("east", office);

        office.setExit("west", lab);
        currentRoom = outside;  // start game outside


    }

    /**
     *  Main play routine.  Loops until end of play.
     */
    public void play() 
    {            
        printWelcome();

        // Enter the main command loop.  Here we repeatedly read commands and
        // execute them until the game is over.
                
        boolean finished = false;
        while (! finished) {
            Command command = parser.getCommand();
            finished = processCommand(command);
        }
        System.out.println("Thank you for playing.  Good bye.");
    }

    /**
     * Print out the opening message for the player.
     */
    private void printWelcome()
    {
        System.out.println();
        System.out.println("Welcome to the World of Zuul!");
        System.out.println("World of Zuul is a new, incredibly boring adventure game.");
        System.out.println("Type 'help' if you need help.");
        System.out.println();
        System.out.println(currentRoom.getLongDescription());
    }

    /**
    *  Outputs the detailed description of the current room
     * @param command the command to be processed
    */
    private void look (Command command) {
        if(command.hasSecondWord()) {
            // if there is no second word, we don't know where to go...
            System.out.println("Look what?");
            return;
        }
        if (playerHands.peek() != null) {
            System.out.println("You are holding" + playerHands.peek().getDescription());
        } else {
            System.out.println("You have nothing in your backpack");
        }
        System.out.println(currentRoom.getLongDescription());

    }

    /**
     * Tells the user that he has eaten and he's no longer hungry
     * @param command the command to be processed
     */
    private void eat (Command command) {
        if(command.hasSecondWord()) {
            // if there is no second word, we don't know what to eat...
            System.out.println("Eat what?");
            return;
        }
        String mysteryFruit = "MysteryFruit";
        if (playerHands.peek() != null) {
            if (playerHands.peek().getName().equals(mysteryFruit) ) {
                Item food_to_be_eaten = playerHands.pop();
                bag.IncreaseCapacity(food_to_be_eaten.getWeight());
                System.out.println("You have eaten a " + mysteryFruit);


            }else {
                System.out.println("You have no food");
            }

        }



        String food = "cookie";
        System.out.println(countItem);
        if ((countItem%5 == 0 && cookieEaten == false) ) {
            if (playerHands.peek() != null) {
                if (playerHands.peek().getName().equals(food) ) {
                    Item food_to_be_eaten = playerHands.pop();
                    cookieEaten = true;
                    System.out.println("You have eaten a " + food);


                }else {
                    System.out.println("You have no food");
                }

            }

        } else {
            System.out.println("You are not hungry yet");
        }
    }

    /**
     * Given a command, process (that is: execute) the command.
     * 
     * @param command The command to be processed
     * @return true If the command ends the game, false otherwise
     */
    private boolean processCommand(Command command) 
    {
        boolean wantToQuit = false;

        if(command.isUnknown()) {
            System.out.println("I don't know what you mean...");
            return false;
        }

        String commandWord = command.getCommandWord();
        if (commandWord.equals("help")) {
            printHelp();
        }
        else if (commandWord.equals("go")) {
            goRoom(command);
        }
        else if (commandWord.equals("quit")) {
            wantToQuit = quit(command);
        } else if (commandWord.equals("look")) {
            look(command);
        } else if (commandWord.equals("eat")) {
            eat(command);
        }
        else if (commandWord.equals("back")) {
            back(command);
        }
        else if (commandWord.equals("stackBack")) {
            stackBack(command);
        }
        else if (commandWord.equals("take")) {
            take(command);
        }
        else if (commandWord.equals("drop")) {
            drop(command);
        } else if (commandWord.equals("charge")) {
            charge(command);
        }else if (commandWord.equals("fire")) {
            fire(command);
        }
        else if (commandWord.equals("putInBag")) {
            putInBag(command);
        }
        else if (commandWord.equals("emptyBag")) {
            emptyBag(command);
        }
        else if (commandWord.equals("removeInBag")) {
            removeInBag(command);
        }
        else if (commandWord.equals("pickInBag")) {
            pickInBag(command);
        }
        // else command not recognised.
        return wantToQuit;
    }

    // implementations of user commands:

    /**
     * Print out some help information.
     * Here we print a cryptic message and a list of the 
     * command words.
     */
    private void printHelp() 
    {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("around at the university.");
        System.out.println();
        System.out.println("Your command words are:");
        System.out.println(parser.getCommands());

    }

    /** 
     * Try to go to one direction. If there is an exit, enter the new
     * room, otherwise print an error message.
     * 
     * @param command The command to be processed
     */
    private void goRoom(Command command) 
    {
        String direction = command.getSecondWord();
        if (currentRoom instanceof TransporterRoom) {
            TransporterRoom aTransporterRoom = (TransporterRoom) currentRoom;
            Room nextRoom = aTransporterRoom.getExit(direction);
            previousRoom = currentRoom; // store the previous room
            roomVisited.push(currentRoom); // and add to previous room stack
            currentRoom = nextRoom;
            System.out.println(currentRoom.getLongDescription());
        }
        if(!command.hasSecondWord()) {
            // if there is no second word, we don't know where to go...
            System.out.println("Go where?");
            return;
        }


//        previousRoom = currentRoom;
//        roomVisited.add(currentRoom);
//        // Try to leave current room.
//        Room nextRoom = currentRoom.getExit(direction);
//
//        if (nextRoom == null) {
//            System.out.println("There is no door!");
//        }
//        else {
//            currentRoom = nextRoom;
//            System.out.println(currentRoom.getLongDescription());
//        }
        Room nextRoom = currentRoom.getExit(direction);

        if (nextRoom == null) {
            System.out.println("There is no door!");
        }
        else {
            previousRoom = currentRoom; // store the previous room
            roomVisited.push(currentRoom); // and add to previous room stack
            currentRoom = nextRoom;
            System.out.println(currentRoom.getLongDescription());
        }


    }

    /**
     * Try to go to the previous room. If a room has been visited already,
     * go back to the previous room, otherwise print an error message.
     *
     * @param command The command to be processed
     */
    private void back(Command command)
    {
//        if(command.hasSecondWord()) {
//            // if there is a second word, we ask back what...
//            System.out.println("Back what ?");
//            return;
//        }
//
//
//        // Try to go back to the previous room.
//
//
//        if (previousRoom == null) {
//
//            System.out.println("There are no previous rooms that you visited");
//
//        } else {
//
//            Room nextRoom = previousRoom;
//            previousRoom = currentRoom;
//            currentRoom = nextRoom;
//            System.out.println("You went back");
//            System.out.println(currentRoom.getLongDescription());
//        }

        if(command.hasSecondWord()) {
            System.out.println("back what?");
        }
        else {
            // go back to the previous room, if possible
            if (previousRoom==null) {
                System.out.println("No room to go back to.");
            } else {
                // go back and swap previous and current rooms,
                // and put current room on previous room stack
                Room temp = currentRoom;
                currentRoom = previousRoom;
                previousRoom = temp;
                roomVisited.push(temp);
                // and print description
                System.out.println(currentRoom.getLongDescription());
            }
        }


    }



    /**
     * Try to go to the previous room until the beginning of the game.
     * If a room has been visited already,
     * go back to the previous room, otherwise print an error message.
     *
     * @param command The command to be processed
     */
    private void stackBack(Command command)
    {
//        if(command.hasSecondWord()) {
//            // if there is a second word, we ask back what...
//            System.out.println("stackBack what ?");
//            return;
//        }
//
//
//        // Try to go back to the previous room.
//
//        if (roomVisited.size() == 0) {
//
//            System.out.println("There are no previous rooms that you visited");
//
//        } else {
//
//            Room nextRoom = roomVisited.pop();
//            currentRoom = nextRoom;
//            System.out.println("You went back");
//            System.out.println(currentRoom.getLongDescription());
//        }
        if(command.hasSecondWord()) {
            System.out.println("StackBack what?");
        }
        else {
            // step back one room in our stack of rooms history, if possible
            if (roomVisited.size()==0) {
                System.out.println("No room to go stack back to.");
            } else {
                // current room becomes previous room, and
                // current room is taken from the top of the stack
                previousRoom = currentRoom;
                currentRoom = roomVisited.pop();
                // and print description
                System.out.println("You went back");
                System.out.println(currentRoom.getLongDescription());
            }
        }


    }



    /** 
     * "Quit" was entered. Check the rest of the command to see
     * whether we really quit the game.
     * 
     * @param command The command to be processed
     * @return true, if this command quits the game, false otherwise
     */
    private boolean quit(Command command) 
    {
        if(command.hasSecondWord()) {
            System.out.println("Quit what?");
            return false;
        }
        else {
            return true;  // signal that we want to quit
        }
    }

    /**
     * Allows the player to take an item inside a room
     * if player is holding an item or there's nothing in the room
     * player can't take anything
     * The player can hold an item and traverse different rooms
     *
     * @param command The command to be processed.
     */
    private void take (Command command){
        if(!command.hasSecondWord()) {
            // if there is no second word, we don't know where to go...
            System.out.println("take what");
            return;
        }

        String item_to_be_picked = command.getSecondWord();
        Item item_picked = currentRoom.getItem(item_to_be_picked);


        // base case when we start the game

        if (playerHands.size() != 0){

            System.out.println("you are already holding something");
        }

        if (countItem == 0 && item_to_be_picked.equals("cookie") == false && cookieEaten == false) {
          System.out.println("You are hungry, you need to eat a cookie first");
        }




        if (cookieEaten == true || countItem %5 !=0) {



              if (playerHands.size()  == 0 && item_picked != null && item_to_be_picked.equals("cookie")) {
                  currentRoom.removeItem(item_picked);
                  if(playerHands.add(item_picked)) {
                      if (cookieEaten == true && countItem != 5) {

                          countItem += 1;
                      }
                      System.out.println(countItem);

                      System.out.println("you have picked " + item_picked.getName());

                  }

              } else if (playerHands.size() == 0 && item_picked != null && cookieEaten == true) {
                  currentRoom.removeItem(item_picked);
                  if(playerHands.add(item_picked)) {
                      countItem += 1;
                      System.out.println(countItem);

                      System.out.println("you have picked " + item_picked.getName());

                  }

              }

        } else {
            if (playerHands.size()  == 0 && item_picked != null && item_to_be_picked.equals("cookie")) {
                currentRoom.removeItem(item_picked);
                if (playerHands.add(item_picked)) {
                    System.out.println(countItem);
                    if (countItem%5 == 0){
                        System.out.println("You really need to eat this cookie !!");
                    }

                    System.out.println("you have picked " + item_picked.getName());

                }
            }
        }

        if (countItem%5 == 0 && countItem > 0) {
            cookieEaten = false;
            if (item_to_be_picked.equals("cookie") == false) {
                System.out.println("You are now hungry, you need to eat a cookie before taking another item");
            }

        }




    }

    /**
     * Allows the player to drop an item anyhwere in the game
     * if he has nothing to drop, drop() will print a message
     *
     * @param command The command to be processed.
     */
    private void drop (Command command){
        if(command.hasSecondWord()) {
            System.out.println("drop what?");
        }

        if (playerHands.peek() == null) {

            System.out.println("There's nothing to drop");

        } else {
            Item item_to_be_dropped = playerHands.pop();
            currentRoom.dropItem(item_to_be_dropped);
            System.out.println("You dropped" + item_to_be_dropped.getName());
        }

    }


    /**
     * Charges a beamer with the current room, if the player is holding one.
     *
     * @param command The command to be processed.
     */
    private void charge (Command command) {

        if(command.hasSecondWord()) {
            // if there is no second word, we don't know where to go...
            System.out.println("charge what");
            return;
        }

        Item anItem = playerHands.peek();
        if (anItem instanceof Beamer) {
            Beamer aBeamer = (Beamer) anItem;
            if (aBeamer.isCharged() == false){
                aBeamer.reloadRoom(currentRoom);

            } else {
                System.out.println("The beamer is already reloaded");
            }

        } else {
            System.out.println("You cannot charge this Item");
        }

    }


    /**
     * Fires the beamer, teleporting the player to the stored room if the beamer is charged.
     *
     * @param command The command to be processed.
     */
    private void fire (Command command) {

        if(command.hasSecondWord()) {
            // if there is no second word, we don't know where to go...
            System.out.println("charge what");
            return;
        }
        Item anItem = playerHands.peek();
        if (anItem instanceof Beamer) {
            Beamer aBeamer = (Beamer) anItem;
            if (aBeamer.isCharged() == false){
                System.out.println("You need to reaload the beamer");

            } else {
                Room destination = aBeamer.fireRoom();

                previousRoom = currentRoom; // store the previous room
                roomVisited.push(currentRoom); // and add to previous room stack
                currentRoom = destination;
                System.out.println("\nYou have fired the beamer\n ");
                System.out.println(currentRoom.getLongDescription());

            }

        } else {
            System.out.println("You cannot fire this Item");
        }

    }

    private void putInBag(Command command) {

        if (playerHands.size() == 0) {
            System.out.println("You need to hold something to put in your bag");
        } else {
            Item anItem = playerHands.pop();
            bag.add(anItem);
        }


    }
    private void emptyBag(Command command) {


        if (bag.getNumItem() > 0) {
            //The player needs to have empty hands for this command
            if (playerHands.size() == 0) {
                for (int i = 0; i < bag.getNumItem(); i++) {
                    playerHands.add(bag.empty());
                    if (playerHands.peek() == null) {

                        System.out.println("There's nothing to drop");

                    } else {
                        Item item_to_be_dropped = playerHands.pop();
                        currentRoom.dropItem(item_to_be_dropped);
                        System.out.println("You dropped" + item_to_be_dropped.getName());
                    }

                }
            } else {
                System.out.println("You need to empty your hands before emptying your bag");
            }
        } else if (bag.getNumItem() == 0) {
            System.out.println("Your bag is empty");
        }

        bag.showBag();
    }
    private void removeInBag(Command command) {
        if(!command.hasSecondWord()) {
            // if there is no second word, we don't know where to go...
            System.out.println("removeInBag what");
            return;
        }

        if (bag.getNumItem() > 0) {
            String item_to_be_picked = command.getSecondWord();
            Item item_picked = bag.pick(item_to_be_picked);

            //The player needs to have empty hands for this command
            if (playerHands.size() == 0) {
                playerHands.add(item_picked);
                Item item_to_be_dropped = playerHands.pop();
                currentRoom.dropItem(item_to_be_dropped);
                System.out.println("You dropped" + item_to_be_dropped.getName());
            } else {
                System.out.println("You need to empty your hands before removing from your bag");
            }
        } else if (bag.getNumItem() == 0){
            System.out.println("Your bag is empty");
        }
        bag.showBag();






    }
    private void pickInBag(Command command) {

        if (bag.getNumItem() > 0) {
            String item_to_be_picked = command.getSecondWord();
            Item item_picked = bag.pick(item_to_be_picked);

            //The player needs to have empty hands for this command
            if (playerHands.size() == 0) {
                if(playerHands.add(item_picked)){
                    System.out.println("You are holding" + playerHands.peek().getDescription());
                }else {
                    System.out.println("Item was not picked");
                }
            } else {
                System.out.println("You need to empty your hands before picking from your bag");
            }

        } else if (bag.getNumItem() == 0) {
            System.out.println("Your bag is empty");
        }
        bag.showBag();
    }
}
