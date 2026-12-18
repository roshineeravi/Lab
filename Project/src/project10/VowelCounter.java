//Roshinee
//BC263927
//Lab 10

package project10;
import java.util.Scanner;
public class VowelCounter {
	public static void main (String[] args) {
		String text = readText();
		int total = countVowels(text);
		displayResult(text,total);
	}
	
	public static String readText() {
		Scanner scanner = new Scanner (System.in);
		System.out.print("Enter a string : ");
		String text = scanner.nextLine();
		scanner.close();
		return text;
	}
	
	public static int countLetter (String text, char letter) {
		int count = 0;
		for (int i=0; i < text.length(); i++) {
			if (Character.toLowerCase(text.charAt(i)) == letter) {
				count++;
			}
		}
		return count;
	}
	
	public static int countVowels(String text) {
		return countLetter(text, 'a') + countLetter(text, 'e') + countLetter(text, 'i') + countLetter(text, 'o') + countLetter(text, 'u');
	}
	
	public static void displayResult(String text, int total) {
		System.out.println("Total vowels: " + total);
		System.out.println("a " + countLetter(text, 'a'));
        System.out.println("e " + countLetter(text, 'e'));
        System.out.println("i " + countLetter(text, 'i'));
        System.out.println("o " + countLetter(text, 'o'));
        System.out.println("u " + countLetter(text, 'u'));
        System.out.println("others " + (text.length() - total));
	}
}



