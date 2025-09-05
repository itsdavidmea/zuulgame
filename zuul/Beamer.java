
import java.util.*;

/**
 * The {@code Beamer} class represents a special type of {@code Item} in the game.
 * A Beamer acts as a teleportation device that can store a {@code Room} and later
 * return to that stored room when activated. It functions similarly to a save-and-load
 * mechanic, where a player can "reload" a room and "fire" themselves back to it.
 *
 * The class provides the following methods:
 * <ul>
 *   <li>{@link #Beamer(String, Double)} - Constructs a Beamer with a name and weight.</li>
 *   <li>{@link #reloadRoom(Room)} - Stores a room inside the beamer.</li>
 *   <li>{@link #fireRoom()} - Returns the stored room, removing it from memory.</li>
 *   <li>{@link #isCharged()} - Checks if the beamer has a stored room.</li>
 * </ul>
 *
 * @author David Mea Andjou
 * @version March 16, 2025
 */

public class Beamer extends Item {

    private Stack<Room> ammoCapacity;


    /**
     * Constructs a new Beamer with the specified name and weight.
     *
     * @param name   The name of the beamer.
     * @param weigth The weight of the beamer in pounds.
     */
    public Beamer(String name, Double weigth) {
        super(name, weigth);
        ammoCapacity = new Stack<Room>();
    }


    /**
     * Stores the given Room inside the beamer.
     * The stored room can later be retrieved using the method fireRoom().
     *
     * @param room The room to store in the beamer.
     */
    public void reloadRoom(Room room) {

        ammoCapacity.push(room);
        System.out.println("Beamer was reload with " + room.getShortDescription());
    }

    /**
     * Fires the beamer, retrieving the last stored Room.
     * This removes the stored room from the beamer and returns it.
     *
     * @return The previously stored room.
     */
    public Room fireRoom() {
        return ammoCapacity.pop();

    }

    /**
     * Checks if the beamer is currently charged (i.e., has a stored room).
     *
     * @return true if the beamer has a stored room, false otherwise.
     */
    public boolean isCharged() {

        if (ammoCapacity.size() == 0) {

            return false;

        } else {
            return true;
        }
    }


}
