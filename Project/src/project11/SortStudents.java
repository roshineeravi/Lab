//Roshinee
//BC263927
//Lab 11

package project11;
import java.util.Scanner;


public class SortStudents {
 public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
     System.out.print("Enter the number of students: ");
     int count = input.nextInt();

     String[] names = new String[count];
     double[] scores = new double[count];

     readStudents(input, names, scores);
     sortByScore(names, scores);
     displayNames(names);
     input.close();
 }

 // Read the name and score of each student
 public static void readStudents(Scanner input, String[] names, double[] scores) {
     for (int i = 0; i < names.length; i++) {
         System.out.print("Enter name of student " + (i + 1) + ": ");
         names[i] = input.next();
         System.out.print("Enter score of student " + (i + 1) + ": ");
         scores[i] = input.nextDouble();
     }
 }

 
 public static void sortByScore(String[] names, double[] scores) {
     for (int i = 0; i < scores.length - 1; i++) {
         int max = i;
         for (int j = i + 1; j < scores.length; j++) {
             if (scores[j] > scores[max]) {
                 max = j;
             }
         }

         double tempScore = scores[i];
         scores[i] = scores[max];
         scores[max] = tempScore;

         String tempName = names[i];
         names[i] = names[max];
         names[max] = tempName;
     }
 }

 public static void displayNames(String[] names) {
     System.out.println("Students in decreasing order of scores:");
     for (int i = 0; i < names.length; i++) {
         System.out.println(names[i]);
     }
 }
}





