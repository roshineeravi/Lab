//Roshinee
//BC263927
//Lab 9

package project9;
public class WeightConversion {
	static final double POUNDS_PER_KG = 2.2;
	public static void main (String [] args) {
		printTable();
	}
	
    public static void printTable() {
        System.out.printf("%-12s%-10s|   %-10s%s%n", "Kilograms", "Pounds", "Pounds", "Kilograms");
        // 100 rows: kg goes up by 2, pounds goes up by 5
        for (int kg = 1, lb = 20; kg <= 199; kg += 2, lb += 5) {
            System.out.printf("%-12d%-10.1f|   %-10d%.2f%n",
                    kg, kilogramToPound(kg), lb, poundToKilogram(lb));
        }
    }

    // Convert from pounds to kilograms 
    public static double poundToKilogram(double pound) {
        return pound / POUNDS_PER_KG;
    }

    // Convert from kilograms to pounds 
    public static double kilogramToPound(double kilogram) {
        return kilogram * POUNDS_PER_KG;
    }


}




