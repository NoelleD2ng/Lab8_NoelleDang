/**
 * Lab 8 Extra Credit - FuelGauge class.
 * Keeps track of how many gallons of gas are in the car.
 * The tank holds 15 gallons max.
 *
 * @author Noelle Dang, ndang006@student.sdccd.edu
 * @version 1.0
 */
public class FuelGauge {

    /** most gas the tank can hold */
    public static final int MAX_FUEL = 15;

    /** gallons of gas in the tank right now */
    private int fuelLevel;

    /**
     * Makes a fuel gauge with a starting amount of gas.
     *
     * @param inFuel starting gallons
     */
    public FuelGauge(int inFuel) {
        fuelLevel = inFuel;
    }

    /**
     * Copy constructor - makes a new gauge with the same fuel level
     * as another gauge.
     *
     * @param object2 the gauge to copy
     */
    public FuelGauge(FuelGauge object2) {
        fuelLevel = object2.fuelLevel;
    }

    /**
     * Gets how much gas is left.
     *
     * @return gallons in the tank
     */
    public int getFuelLevel() {
        return fuelLevel;
    }

    /**
     * Adds 1 gallon, but only if the tank isn't already full.
     */
    public void addFuel() {
        if (fuelLevel < MAX_FUEL) {
            fuelLevel++;
        }
    }

    /**
     * Fills the tank all the way up to MAX_FUEL.
     */
    public void fillTank() {
        while (fuelLevel < MAX_FUEL) {
            addFuel();
        }
    }

    /**
     * Uses up 1 gallon, but only if there's gas left.
     */
    public void burnFuel() {
        if (fuelLevel > 0) {
            fuelLevel--;
        }
    }
}
