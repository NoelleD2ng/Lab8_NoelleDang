/**
 * Lab 8 Extra Credit - Odometer class.
 * Tracks the car's mileage and uses 1 gallon of gas from its
 * FuelGauge every 24 miles. Mileage goes back to 0 after 999,999.
 *
 * @author Noelle Dang, ndang006@student.sdccd.edu
 * @version 1.0
 */
public class Odometer {

    /** highest mileage before it rolls over to 0 */
    public static final int MAX_MILEAGE = 999999;

    /** miles the car can go on 1 gallon */
    public static final int MPG = 24;

    /** current mileage */
    private int mileage;

    /** miles driven since the tank was filled */
    private int milesSinceAddingFuel;

    /** the car's fuel gauge */
    private FuelGauge gauge;

    /**
     * Makes an odometer. Uses the FuelGauge copy constructor
     * so this object gets its own safe copy of the gauge.
     *
     * @param inMileage starting mileage
     * @param inGauge   the car's fuel gauge
     */
    public Odometer(int inMileage, FuelGauge inGauge) {
        mileage = inMileage;
        gauge = new FuelGauge(inGauge);
        milesSinceAddingFuel = 0;
    }

    /**
     * Gets the current mileage.
     *
     * @return the mileage
     */
    public int getMileage() {
        return mileage;
    }

    /**
     * Gets how much gas is left in this odometer's gauge.
     *
     * @return gallons left
     */
    public int getFuelLevel() {
        return gauge.getFuelLevel();
    }

    /**
     * Drives 1 mile. Rolls over to 0 after 999,999 and burns
     * 1 gallon every 24 miles.
     */
    public void addMileage() {
        if (mileage < MAX_MILEAGE) {
            mileage++;
        } else {
            mileage = 0;
        }

        milesSinceAddingFuel++;
        if (milesSinceAddingFuel % MPG == 0) {
            gauge.burnFuel();
        }
    }
}
