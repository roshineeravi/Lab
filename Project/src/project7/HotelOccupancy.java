//Roshinee
//BC263927
//Lab 7

package project7;

import java.util.Scanner;

public class HotelOccupancy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Check number of floors (must be at least 1)
        System.out.print("Number of floors: ");
        int floors = scanner.nextInt();
        while (floors < 1) {
            System.out.println("Invalid floors. Must be at least 1.");
            System.out.print("Number of floors: ");
            floors = scanner.nextInt();
        }

        int totalRooms = 0;
        int totalOccupied = 0;
        int floor = 1;

        while (floor <= floors) {
            System.out.println("Floor " + floor);

            // Check rooms value (must be at least 10)
            System.out.print("No. of rooms: ");
            int rooms = scanner.nextInt();
            while (rooms < 10) {
                System.out.println("Invalid rooms. Must be at least 10.");
                System.out.print("No. of rooms: ");
                rooms = scanner.nextInt();
            }

            // Occupied rooms cannot be negative or more than the rooms on the floor
            System.out.print("No. of rooms occupied: ");
            int occupied = scanner.nextInt();
            while (occupied < 0 || occupied > rooms) {
                System.out.println("Invalid occupied rooms. Enter 0 to " + rooms + ".");
                System.out.print("No. of rooms occupied: ");
                occupied = scanner.nextInt();
            }

            totalRooms += rooms;
            totalOccupied += occupied;
            floor++;
        }

        // Calculate vacant rooms and occupancy rate
        int vacant = totalRooms - totalOccupied;
        double occupancyRate = (double) totalOccupied / totalRooms * 100;

        // Display results
        System.out.println();
        System.out.println("Total no. of rooms: " + totalRooms);
        System.out.println("Total no. of occupied rooms: " + totalOccupied);
        System.out.println("Total no. of vacant rooms: " + vacant);
        System.out.printf("Occupancy rate: %.2f%%%n", occupancyRate);

        scanner.close();
    }
}


