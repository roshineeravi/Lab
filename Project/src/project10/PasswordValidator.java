//Roshinee
//BC263927
//Lab 10

package project10;
import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {
        String password = readPassword();
        boolean valid = isValid(password);
        displayResult(valid);
    }

    // Read module
    public static String readPassword() {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a password: ");
        String password = scan.nextLine();
        scan.close();
        return password;
    }

    // Rule a: at least six characters
    public static boolean isLongEnough(String password) {
        return password.length() >= 6;
    }

    // Rule b: at least one uppercase letter
    public static boolean hasUpperCase(String password) {
        boolean found = false;
        for (int i = 0; i < password.length(); i++) {
            if (Character.isUpperCase(password.charAt(i))) {
                found = true;
            }
        }
        return found;
    }

    // Rule b: at least one lowercase letter
    public static boolean hasLowerCase(String password) {
        boolean found = false;
        for (int i = 0; i < password.length(); i++) {
            if (Character.isLowerCase(password.charAt(i))) {
                found = true;
            }
        }
        return found;
    }

    // Rule c: at least one digit
    public static boolean hasDigit(String password) {
        boolean found = false;
        for (int i = 0; i < password.length(); i++) {
            if (Character.isDigit(password.charAt(i))) {
                found = true;
            }
        }
        return found;
    }

    // Combines all the rules
    public static boolean isValid(String password) {
        return isLongEnough(password) && hasUpperCase(password)
                && hasLowerCase(password) && hasDigit(password);
    }

    // Print module
    public static void displayResult(boolean valid) {
        if (valid) {
            System.out.println("Valid Password");
        } else {
            System.out.println("Invalid Password");
        }
    }
}






