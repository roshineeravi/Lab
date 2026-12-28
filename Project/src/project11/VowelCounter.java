//Roshinee
//BC263927
//Lab 11

package project11;
import java.util.Scanner;


public class VowelCounter {
    public static void main(String[] args) {
        String text = readText();

        int lower = countVowels(text, "aeiou");
        int upper = countVowels(text, "AEIOU");

        displayResult(lower, upper);
    }

    public static String readText() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = input.nextLine();
        input.close();
        return text;
    }

    // Count the characters of text that appear in vowels
    public static int countVowels(String text, String vowels) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (vowels.indexOf(text.charAt(i)) >= 0) {
                count++;
            }
        }
        return count;
    }

    public static void displayResult(int lower, int upper) {
        System.out.println("Lowercase vowels: " + lower);
        System.out.println("Uppercase vowels: " + upper);
        System.out.println("Total vowels: " + (lower + upper));
    }
}



