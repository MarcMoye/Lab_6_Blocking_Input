import java.util.Scanner;

public class RectangleInfo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double width = 0.0;
        double height = 0.0;
        double area = 0.0;
        double perimeter = 0.0;
        String trash = "";
        boolean done = false;


        System.out.print("Enter the lengths of the sides of a rectangle: ");

        do
        {
            if(in.hasNextDouble()) {
                width = in.nextDouble();
                if(width > 0) {
                    done = true;
                } else {
                    System.out.println("You must enter a positive number for width.");
                }
            } else {
                trash = in.nextLine();
                System.out.println("You must enter a valid number for width, not: " + trash);
            }
        }
        while(!done);
        done = false; // reset for height input
        do
        {
            if(in.hasNextDouble()) {
                height = in.nextDouble();
                if(height > 0) {
                    done = true;
                } else {
                    System.out.println("You must enter a positive number for height.");
                }
            } else {
                trash = in.nextLine();
                System.out.println("You must enter a valid number for height, not: " + trash);
            }
        }
        while(!done);
        area = width * height;
        perimeter = 2 * (width + height);
        System.out.println("The area is: " + area);
        System.out.println("The perimeter is: " + perimeter);
        System.out.println("The length of the diagonal is: " + Math.sqrt(width * width + height * height));

    }
}
