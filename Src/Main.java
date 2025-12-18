import java.util.Scanner;

import parking.ParkingLot;
import vehicle.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter parking capacity: ");
        int capacity = sc.nextInt();

        ParkingLot parkingLot = new ParkingLot(capacity);

        while (true) {
            System.out.println("\n1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Vehicle Type (1-Car, 2-Bike, 3-Truck): ");
                int type = sc.nextInt();

                System.out.print("Vehicle Number: ");
                String number = sc.next();

                Vehicle vehicle = null;

                if (type == 1) vehicle = new Car(number);
                else if (type == 2) vehicle = new Bike(number);
                else if (type == 3) vehicle = new Truck(number);
                else {
                    System.out.println("Invalid type!");
                    continue;
                }

                parkingLot.parkVehicle(vehicle);

            } else if (choice == 2) {
                System.out.print("Enter vehicle number: ");
                String number = sc.next();
                parkingLot.removeVehicle(number);

            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
