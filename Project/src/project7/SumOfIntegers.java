//Roshinee
//BC263927
//Lab 7

package project7;
import java.util.Scanner;
public class SumOfIntegers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter any positive number: ");
        int number = scanner.nextInt();

        // Input validation: keep asking only while the number is zero or negative
        while (number <= 0) {
            System.out.println("Invalid input. Number must be positive.");
            System.out.print("Enter any positive number: ");
            number = scanner.nextInt();
        }

        // Add 1 + 2 + 3 + ... + number
        int sum = 0;
        int i = 1;
        while (i <= number) {
            sum += i;
            i++;
        }

        System.out.println("Total sum for all integers between 1 and "
                + number + " is " + sum + ".");

        scanner.close();
    }
}




