import java.util.Scanner;

/**
 * Lab 8 - CarpetCostDemo.
 * Asks the user for two rooms and prints the carpet cost for each.
 *
 * @author Noelle Dang, ndang006@student.sdccd.edu
 * @version 1.0
 */
public class CarpetCostDemo {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        String name;
        double length, width, cost;

        // Master Room - uses a temp RoomSize object
        System.out.print("Enter Room Name: ");
        name = keyboard.nextLine();
        System.out.print("Enter room length: ");
        length = keyboard.nextDouble();
        System.out.print("Enter room width: ");
        width = keyboard.nextDouble();
        System.out.print("Enter cost per square foot: ");
        cost = keyboard.nextDouble();

        RoomSize temp = new RoomSize(name, length, width);
        CarpetCost masterRoom = new CarpetCost(temp, cost);
        System.out.println("\n" + masterRoom + "\n");

        // clears out the leftover Enter from the last nextDouble()
        String clear = keyboard.nextLine();

        // Living Room - calls the RoomSize constructor right inside
        System.out.print("Enter Room Name: ");
        name = keyboard.nextLine();
        System.out.print("Enter room length: ");
        length = keyboard.nextDouble();
        System.out.print("Enter room width: ");
        width = keyboard.nextDouble();
        System.out.print("Enter cost per square foot: ");
        cost = keyboard.nextDouble();

        CarpetCost livingRoom = new CarpetCost(new RoomSize(name, length, width), cost);
        System.out.println("\n" + livingRoom);
    }
}
