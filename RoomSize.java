/**
 * Lab 8 - RoomSize class.
 * Holds a room's name, length and width and can work out its area.
 *
 * @author Noelle Dang, ndang006@student.sdccd.edu
 * @version 1.0
 */
public class RoomSize {

    /** name of the room */
    private String name;

    /** length of the room in feet */
    private double length;

    /** width of the room in feet */
    private double width;

    /**
     * Makes a room with a name, length and width.
     *
     * @param inName  name of the room
     * @param inLen   length of the room in feet
     * @param inWidth width of the room in feet
     */
    public RoomSize(String inName, double inLen, double inWidth) {
        name = inName;
        length = inLen;
        width = inWidth;
    }

    /**
     * Copy constructor - makes a new room with the same values
     * as another room so the two objects are separate.
     *
     * @param object2 the room to copy
     */
    public RoomSize(RoomSize object2) {
        name = object2.name;
        length = object2.length;
        width = object2.width;
    }

    /**
     * Works out the area of the room (length * width).
     *
     * @return the area in square feet
     */
    public double getArea() {
        return length * width;
    }

    /**
     * Puts the room name, length, width and area into a String.
     *
     * @return the room info
     */
    public String toString() {
        return "Room Name: " + name
             + "\nLength: " + length
             + "\nWidth: " + width
             + "\nArea: " + String.format("%.2f", getArea());
    }
}
