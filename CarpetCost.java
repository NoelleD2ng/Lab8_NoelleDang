/**
 * Lab 8 - CarpetCost class.
 * Uses a RoomSize object and the cost per square foot
 * to work out how much it costs to carpet a room.
 *
 * @author Noelle Dang, ndang006@student.sdccd.edu
 * @version 1.0
 */
public class CarpetCost {

    /** the room being carpeted */
    private RoomSize size;

    /** cost of the carpet per square foot */
    private double costPerSqFt;

    /**
     * Makes a CarpetCost object. Uses the RoomSize copy constructor
     * so this object gets its own safe copy of the room.
     *
     * @param area the room to carpet
     * @param cost cost of the carpet per square foot
     */
    public CarpetCost(RoomSize area, double cost) {
        size = new RoomSize(area);
        costPerSqFt = cost;
    }

    /**
     * Works out the total cost (room area * cost per square foot).
     *
     * @return the total cost of the carpet
     */
    public double getCost() {
        return size.getArea() * costPerSqFt;
    }

    /**
     * Puts the room info, cost per square foot and total cost
     * into a String.
     *
     * @return the carpet cost info
     */
    public String toString() {
        return size
             + "\nThe cost per sq ft is: $" + String.format("%.2f", costPerSqFt)
             + "\nThe total cost is: $" + String.format("%,.2f", getCost());
    }
}
