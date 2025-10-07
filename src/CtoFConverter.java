import java.util.Scanner;

public class CtoFConverter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double celsius = 0.0;
        double fahrenheit = 0.0;
        String trash = "";
        boolean done = false;

        //fahrenheit = (celsius * 9/5) + 32;
        do {

            System.out.print("Enter temperature in Celsius: ");

            if (in.hasNextDouble())
            {
                celsius = in.nextDouble();
                in.nextLine();
                fahrenheit = (celsius * 9 / 5) + 32;
                System.out.println("Temperature in Fahrenheit: " + fahrenheit);
                System.out.printf("Temperature in Fahrenheit: %.2f\n", fahrenheit);
                done = true;
            }
            else
            {
                trash = in.nextLine();
                System.out.println("You must enter a valid celsius value, not: " + trash);
            }
        } while (!done);

    }
}