// Printing the Fibonacci sequence of a number
import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        int number;
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number of terms:");
        number = input.nextInt();

        int firstnumber = 0;
        int secondnumber = 1;

        System.out.print("Fibonacci Sequence: " + firstnumber + " " + secondnumber);

        for (int i = 3; i <= number; i++) {
            int thirdnumber = firstnumber + secondnumber;
            System.out.print(" " + thirdnumber);

            firstnumber = secondnumber;
            secondnumber = thirdnumber;
        }

        input.close();
    }
}
