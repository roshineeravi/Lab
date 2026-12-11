//Roshinee
//BC263927
//Lab 9

package project9;
import java.util.Scanner;


public class SumOfDigits {
	public static void main(String [] args) {
		long number = readNumber();
		int total = sumDigits(number);
		printSum(total);
	}
	
	//Read input from user
	public static long readNumber() {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter an integer: ");
		long number = scanner.nextLong();
		scanner.close();
		return number;
	}
	
	//Display sum of the digits
	public static void printSum(int total) {
		System.out.println("The sum of the digits is " + total);
	}
	
	//Return the sum of all the digits
	public static int sumDigits (long n) {
		int sum = 0;
		while (n!=0) {
			sum += Math.abs(n%10); //Math.abs is used to change negative integer to positive integer
			n/=10;
		}
		return sum;
	}
}
