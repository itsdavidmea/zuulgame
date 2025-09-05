import java.util.ArrayList;
import java.util.Set;
import java.util.HashMap;
import java.util.Iterator;

/**
 * The {@code Room} class represents a location in a text-based adventure game.
 * This class is part of the "World of Zuul" application, a simple text-based
 * adventure game. Each room has a description, can contain multiple items, and
 * has exits leading to other rooms. Exits are represented as a mapping of
 * directions (e.g., "north", "south") to neighboring {@code Room} objects.
 *
 * The class provides the following methods:
 * <ul>
 *   <li>{@link #Room(String)} - Constructs a room with a description.</li>
 *   <li>{@link #setExit(String, Room)} - Defines an exit leading to another room.</li>
 *   <li>{@link #getShortDescription()} - Returns a short description of the room.</li>
 *   <li>{@link #getLongDescription()} - Returns a detailed description of the room, including items and exits.</li>
 *   <li>{@link #addItem(String, Double)} - Adds an item to the room using a description and weight.</li>
 *   <li>{@link #addItem(Item)} - Adds an existing item object to the room.</li>
 *   <li>{@link #getItem(String)} - Retrieves an item from the room based on its name.</li>
 *   <li>{@link #removeItem(Item)} - Removes a specified item from the room.</li>
 *   <li>{@link #dropItem(Item)} - Drops an item into the room, making it available for retrieval.</li>
 *   <li>{@link #getExit(String)} - Returns the room in the specified exit direction.</li>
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

public class Room 
{
    private String description;
    private HashMap<String, Room> exits;        // stores exits of this room.
    private ArrayList<Item> items;
    protected static ArrayList<Room> randomRooms = new ArrayList<Room>();

    /**
     * Create a room described "description". Initially, it has
     * no exits and no items.
     *
     * @param description The room's description.
     */

    /**
     * Creates a room with the given description. Initially, it has no exits and no items.
     * "description" is something like "a kitchen" or "an open court yard".
     * "Items" is an array of items
     * If the room is not a {@code TransporterRoom}, it is added to the list of random rooms.
     *
     * @param description The room's description.
     */
    public Room(String description) 
    {
        this.description = description;
        exits = new HashMap<String, Room>();
        items = new ArrayList<Item>();

        if (!(this instanceof TransporterRoom)) {
            randomRooms.add(this);

        } else {
            System.out.println("room not added");
        }
    }

    /**
     * Define an exit from this room.
     * 
     * @param direction The direction of the exit
     * @param neighbour The room to which the exit leads
     */
    public void setExit(String direction, Room neighbour) 
    {
        exits.put(direction, neighbour);
    }

    /**
     * Returns a short description of the room, i.e. the one that
     * was defined in the constructor
     * 
     * @return The short description of the room
     */
    public String getShortDescription()
    {
        return description;
    }

    /**
     * Return a long description of the room in the form:
     *
     *     You are outside the main entrance of the university, The items in the room are:
     *     A tree that weights 400.0 lb
     *     A banana that weights 4.0 lb
     *     Exits: east south west
     *     
     * @return A long description of this room
     */
    public String getLongDescription()
    {
        String item_description = "";
        for(Item item: items) {
            item_description += item.getDescription() + "\n";
        }
        return "You are " + description + ", The items in the room are:" +  "\n" + item_description + getExitString();
    }

    /**
     * Return a string describing the room's exits, for example
     * "Exits: north west".
     * 
     * @return Details of the room's exits
     */
    private String getExitString()
    {
        String returnString = "Exits:";
        Set<String> keys = exits.keySet();
        for(String exit : keys) {
            returnString += " " + exit;
        }
        return returnString;
    }

    /**
     * Returns a boolean true if item was added to the list of item already in the room object
     * @param item_description The description of the item
     * @param item_weight The weight of the item in pounds
     * @return true if the item was successfully added.
     */
    public boolean addItem(String item_description, Double item_weight) {
        Item new_item = new Item(item_description, item_weight);
        items.add(new_item);
        return true;
    }

    /**
     * Add an item to the room, best to check that it's not null.
     *
     * @param item The item to add to the room
     */
    public void addItem(Item item)
    {
        if (item!=null) { // not required, but good practice
            items.add(item);
        }
    }

    /**
     * Retrieves an item from the room based on its name.
     * If the item is found, it is returned; otherwise, {@code null} is returned.
     *
     * @param name The name of the item to retrieve.
     * @return The {@code Item} object if found; {@code null} otherwise.
     */
    public Item getItem(String name) {

        for(Item item_pointer: items) {
            if (item_pointer.getName().equals(name)) {


                return item_pointer;
            }
        }
        System.out.println("Item not found ");
        return null;


    }

    /**
     * Removes a specified {@code Item} from the room.
     *
     * @param anItem The item to be removed.
     */
    public void removeItem(Item anItem) {

        items.remove(anItem);

    }

    /**
     * Drops an item into the room, making it available for retrieval later.
     *
     * @param item_to_be_dropped The item to drop into the room.
     */
    public void dropItem(Item item_to_be_dropped) {
        if (items.add(item_to_be_dropped)) {
            System.out.println("you have dropped " + item_to_be_dropped.getName());
        } else {
            System.out.println("Item has not been dropped");
        }

    }

    /**
     * Return the room that is reached if we go from this room in direction
     * "direction". If there is no room in that direction, return null.
     * 
     * @param direction The exit's direction
     * @return The room in the given direction
     */
    public Room getExit(String direction) 
    {
        return exits.get(direction);
    }
}

