import java.util.Arrays;
import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double miles = 0.0;
        double gallons = 0.0;
        double mpg = 0.0;
        double pricePerGallon = 0.0;
        double costPerMile = 0.0;
        String trash = "";
        boolean done = false;

        do {
            System.out.print("Enter number of gallons in the tank: ");

            if (in.hasNextDouble()) {
                gallons = in.nextDouble();
                in.nextLine();
                if (gallons > 0) {
                    done = true;
                }
            } else {
                trash = in.nextLine();
                System.out.println("You must enter a valid number of gallons.");
                in.nextLine(); // clear the invalid input
                gallons = 0; // reset gallons to stay in the loop
            }

        } while (!done);

        do {
            System.out.print("Enter the fuel efficiency in miles per gallon: ");
            if (in.hasNextDouble()) {
                mpg = in.nextDouble();
                in.nextLine();
                if (mpg > 0) {
                    done = true;
                }
            } else {
                trash = in.nextLine();
                System.out.println("You must enter a valid number for miles per gallon.");
                in.nextLine(); // clear the invalid input
                mpg = 0; // reset mpg to stay in the loop
            }
        } while (!done);
        // input for price per gallon
        done = false;
        do {
            System.out.print("Enter the price of gas per gallon: ");
            if (in.hasNextDouble()) {
                pricePerGallon = in.nextDouble();
                in.nextLine();
            }
            if (pricePerGallon > 0) {
                done = true;
            } else {
                trash = in.nextLine(); // clear the invalid input
                pricePerGallon = 0; // reset pricePerGallon to stay in the
                System.out.println("You must enter a valid price per gallon.");
                in.nextLine(); // clear the invalid input
            }
        } while (!done);
        // calculations
        double costper100Miles = (100 / mpg) * pricePerGallon;
        double distanceWithFullTank = mpg * gallons;

        // results
        System.out.printf("The cost to drive 100 miles is: $%.2f\n", costper100Miles);
        System.out.printf("The total miles you can drive with a full tank is: %.2f miles\n", (mpg * gallons));
    }
}
