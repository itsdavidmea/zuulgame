import java.util.Random;

/**
 * The {@code TransporterRoom} class represents a special type of {@code Room}
 * in the adventure game.
 * A {@code TransporterRoom} functions as a portal that randomly transports
 * the player to another room upon exit. Unlike regular rooms, it does not have
 * fixed exits. Instead, calling {@link #getExit(String)} returns a random room
 * from the available room list.
 *
 * The class provides the following methods:
 * <ul>
 *   <li>{@link #TransporterRoom(String)} - Constructs a transporter room with a description.</li>
 *   <li>{@link #getExit(String)} - Ignores the given direction and returns a random room.</li>
 *   <li>{@link #findRandomRoom()} - Selects and returns a random room from the available room list.</li>
 * </ul>
 *
 * @author  David Mea Andjou
 * @version March 16, 2025
 */
public class TransporterRoom extends Room{

    private Random ran;


    /**
     * Constructs a {@code TransporterRoom} with the given description.
     *
     * @param description The description of the transporter room.
     */
    public TransporterRoom (String description) {
        super(description);
        ran = new Random();
    }


    /**
     * Returns a random room, independent of the direction parameter.
     *
     * @param direction Ignored.
     * @return A randomly selected room.
     */
    public Room getExit(String direction)
    {
        return findRandomRoom();
    }

    /**
     * Choose a random room.
     *
     * @return The room we end up in upon leaving this one.
     */
    private Room findRandomRoom()
    {


        int randomNum = ran.nextInt(Room.randomRooms.size());
        return Room.randomRooms.get(randomNum);

    }
}
