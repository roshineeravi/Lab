//Roshinee
//BC263927
//Lab 9

package project9;
import java.util.Scanner;
public class PalindromeInteger {
	public static void main (String[] args) {
		int number = readNumber();
		boolean result = isPalindrome(number);
		printResult(number,result);
	}
	
	//Read input from user
	public static int readNumber() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter an integer : ");
		int number = scanner.nextInt();
		scanner.close();
		return number;
	}
	
	//Checks whether the number is palindrome or not
	public static void printResult (int number, boolean result) {
		if (result)
			System.out.println("It is palindrome");
		else 
			System.out.println("It is not a palindrome");
	}
	
	//Returns the reversal of number entered
	public static int reverse (int number) {
		int result = 0;
		while (number != 0 ) {
			result = result * 10 + number % 10;
			number /= 10;
		}
		return result;
	}
	
	public static boolean isPalindrome (int number) {
		return number == reverse(number);
	}
}




