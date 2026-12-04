//Roshinee
//BC263927
//Lab 8

package project8;
import java.io.*;
import java.util.*;

public class babyDetails {

 public static void main(String[] args) throws Exception {
     Scanner keyboard = new Scanner(System.in);
     PrintWriter output = new PrintWriter(new File("OutputFile.txt"));

     // Write the header into the file
     output.println("------------------------------------------------------------");
     output.printf("%-8s%-9s%-14s%s", "Year", "Gender", "Weight (kg)", "Name");
     output.println();
     output.println("------------------------------------------------------------");

     // Read the details of 5 babies and write each one to the file
     for (int i = 1; i <= 5; i++) {
         
         System.out.print("Enter the year: ");
         int year = keyboard.nextInt();
         while (year < 2001 || year > 2010) {
             System.out.print("Year must be 2001 to 2010. Enter the year again: ");
             year = keyboard.nextInt();
         }

         System.out.print("Enter the gender: ");
         String gender = keyboard.next();

         System.out.print("Enter the weight: ");
         double weight = keyboard.nextDouble();

         System.out.print("Enter the name: ");
         String name = keyboard.next();

         output.printf("%-8d%-9s%-14.1f%s", year, gender, weight, name);
         output.println();
     }

     output.close();
     keyboard.close();
     System.out.println("Done. Details saved in OutputFile.txt");
 }
}


