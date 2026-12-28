//Roshinee
//BC263927
//Lab 11

package project11;
import java.util.Scanner;


public class SortedList {
    public static void main(String[] args) {
        int[] list = readList();

        if (isSorted(list)) {
            System.out.println("The list is already sorted");
        } else {
            System.out.println("The list is not sorted");
        }
    }

    public static int[] readList() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter list: ");
        int[] list = new int[input.nextInt()];

        for (int i = 0; i < list.length; i++) {
            list[i] = input.nextInt();
        }
        input.close();
        return list;
    }

    // Returns true if no element is smaller than the one after it
    public static boolean isSorted(int[] list) {
        for (int i = 0; i < list.length - 1; i++) {
            if (list[i] < list[i + 1]) {
                return false;
            }
        }
        return true;
    }
}



