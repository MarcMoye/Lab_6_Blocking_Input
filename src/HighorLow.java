import java.util.Random;
import java.util.Scanner;

public class HighorLow {
    public static void main(String[] args) {
        Random generator = new Random();
        Scanner in = new Scanner(System.in);
        int numberToGuess = generator.nextInt(10) + 1; // random number between 1 and 100
        int userGuess = 0;
        boolean done = false;
        String trash = "";

        // prompt user for input

        do {
            System.out.print("Enter your guess between 1 and 10: ");

            if (in.hasNextInt()) {
                userGuess = in.nextInt();
                in.nextLine(); // clear the buffer

                if (userGuess < 1 || userGuess > 10) {
                    System.out.println("Try again! The guess must be a number between 1 and 10.");
                } else if (userGuess > numberToGuess) {
                        System.out.println("Too high, try again.");
                    } else if (userGuess < numberToGuess) {
                        System.out.println("Too low, try again.");
                    } else {
                        System.out.println("Congratulations You were right on the Money!");
                        done = true; // exit the loop
                    }
                    }else{
                        trash = in.nextLine(); // clear the buffer
                        System.out.println("Try again! The guess must be a number between 1 and 10.");
                    }
                } while (!done) ;
            }
        }