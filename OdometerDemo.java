/**
 * Lab 8 Extra Credit - OdometerDemo.
 * Fills up two cars and drives each one until it runs out of gas.
 *
 * @author Noelle Dang, ndang006@student.sdccd.edu
 * @version 1.0
 */
public class OdometerDemo {
    public static void main(String[] args) {
        // Car 1 - 6 gallons, 1,000 miles
        driveCar("Car1", 6, 1000);

        // Car 2 - 8 gallons, 999,850 miles
        driveCar("Car2", 8, 999850);
    }

    /**
     * Fills up a car and drives it until the tank is empty,
     * printing the mileage and fuel after every mile.
     *
     * @param carName   name to show for the car
     * @param startFuel starting gallons
     * @param startMiles starting mileage
     */
    public static void driveCar(String carName, int startFuel, int startMiles) {
        FuelGauge fuel = new FuelGauge(startFuel);
        System.out.println(carName + " gas level: " + fuel.getFuelLevel());

        System.out.println(carName + " is filling up");
        fuel.fillTank();
        System.out.println(carName + " gas level: " + fuel.getFuelLevel());
        System.out.println(carName + " is off");
        System.out.println("------------------");

        Odometer odometer = new Odometer(startMiles, fuel);
        while (odometer.getFuelLevel() > 0) {
            odometer.addMileage();
            System.out.printf("Mileage: %6d, Fuel(Gal Left): %2d%n",
                              odometer.getMileage(), odometer.getFuelLevel());
        }
        System.out.println("Out of gas!");
    }
}
