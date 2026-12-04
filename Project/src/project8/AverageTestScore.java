//Roshinee
//BC263927
//Lab 8

package project8;
import java.io.*;
import java.util.*;

public class AverageTestScore {

 public static void main(String[] args) throws Exception {
     Scanner keyboard = new Scanner(System.in);

     //type in the student data and save it into StudentsData.txt
     PrintWriter output = new PrintWriter(new File("StudentsData.txt"));

     System.out.print("Enter student name (-999 to stop): ");
     String name = keyboard.next();

     while (!name.equals("-999")) {
         output.print(name);
         for (int i = 1; i <= 5; i++) {
             System.out.print("Enter test score " + i + ": ");
             int score = keyboard.nextInt();
             output.print(" " + score);
         }
         output.println();

         System.out.print("Enter student name (-999 to stop): ");
         name = keyboard.next();
     }
     output.close();

     //read StudentsData.txt, find average and grade
     //save into StudentsGrade.txt
     Scanner input = new Scanner(new File("StudentsData.txt"));
     output = new PrintWriter(new File("StudentsGrade.txt"));

     while (input.hasNext()) {              // hasNext() = check if there's more data to read
         name = input.next();
         int sum = 0;
         for (int i = 1; i <= 5; i++) {
             sum += input.nextInt();
         }
         double average = sum / 5.0;

         char grade;
         if (average >= 90) {
             grade = 'A';
         } else if (average >= 80) {
             grade = 'B';
         } else if (average >= 70) {
             grade = 'C';
         } else if (average >= 60) {
             grade = 'D';
         } else {
             grade = 'F';
         }

         output.printf("%s %.1f %c", name, average, grade);
         output.println();
     }

     input.close();
     output.close();
     System.out.println("Done. Results saved in StudentsGrade.txt");
     keyboard.close();
 }
}

