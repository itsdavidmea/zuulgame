/**
 * The {@code Item} class represents an item inside a room in an adventure game.
 * This class is part of the "World of Zuul" application, a simple text-based
 * adventure game. Each item has a name, a description, and a weight.
 *
 * The class provides the following methods:
 * <ul>
 *   <li>{@link #Item()} - Default constructor initializing an empty item.</li>
 *   <li>{@link #Item(String, Double)} - Constructor initializing an item with a description and weight.</li>
 *   <li>{@link #getName()} - Retrieves the name of the item.</li>
 *   <li>{@link #getDescription()} - Returns a formatted string describing the item.</li>
 * </ul>
 *
 * @author  David Mea Andjou
 * @version February 14, 2025
 */


public class Item {
    private String description;
    private Double weight;
    private String name;

    /**
     * Constructor that sets the fields descrpition and weight to
     * an empty string and 0
     */
    public Item (){
        this("", 0.0);
    }

    /**
     * Constructs an Item with the specified description and weight.
     * The name of the item is set to the provided description.
     * @param description A brief description of the item.
     * @param weight The weight of the item in pounds.
     */
    public Item (String description, Double weight) {
        this.description = description;
        this.weight = weight;
        this.name = description;

    }

    /**
     * Returns the name of the Item
     * @return The name of the item
     */
    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }


    /**
     * Returns a string representation of the item, including its description
     * and weight.
     *     "a phone that weighs 30 lb"
     *
     *
     * @return A formatted string describing the item.
     */
    public String getDescription (){
        return "a " + description + " that weights " + weight + " lb";
    }


}
