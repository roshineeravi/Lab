//Roshinee
//BC263927
//Lab 11

package project11;
import java.util.Scanner;

public class AccountValidator {
    public static void main(String[] args) {
        int[] accounts = {
            5658845, 4520125, 7895122, 8777541, 1302850,
            8080152, 4562555, 5552012, 5050512, 1250255,
            1005231, 6545231, 3852085, 7576651, 7881200
        };

        Scanner input = new Scanner(System.in);
        System.out.print("Enter the account number: ");
        int number = input.nextInt();

        // Repeat until the user enters 0
        while (number != 0) {
            if (sequentialSearch(accounts, number) != -1) {
                System.out.println("The account number is valid.");
            } else {
                System.out.println("The account number is invalid.");
            }
            System.out.print("\nEnter the account number: ");
            number = input.nextInt();
        }

        System.out.println("Good bye!");
        input.close();
    }

    // Returns the index of key in list, or -1 if it is not found
    public static int sequentialSearch(int[] list, int key) {
        for (int i = 0; i < list.length; i++) {
            if (list[i] == key) {
                return i;
            }
        }
        return -1;
    }
}


