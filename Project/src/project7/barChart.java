// Roshinee
// BC263927
// Lab 7

package project7;
import java.util.Scanner;
public class barChart {
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		double[] sales = new double[5];

		//Receive input from user
		for (int i=0; i<5; i++) {
			double value = -1;
			while (value < 0) {
				System.out.print("Enter today's sales for store " + (i + 1) +" : ");
				value = scanner.nextDouble();
				if (value< 0 ) {
					System.out.println("Invalid input, sales cannot be negative.");
				}

			}
			sales[i] = value;
		}

		//Display the bar chart
		System.out.println("SALES BAR CHART");

		for (int i = 0; i <5; i++) {
			System.out.print("Store " + (i + 1) + ": ");
			int stars = (int) (sales[i] / 100);
		    for (int j = 0; j< stars; j++) {
		    	System.out.print("*");
		    }
		    System.out.println();
		}

		scanner.close();
	}
}



