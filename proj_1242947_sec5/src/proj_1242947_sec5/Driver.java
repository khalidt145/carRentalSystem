package proj_1242947_sec5;

import java.util.Scanner;

public class Driver {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VehicleManagement manage = new VehicleManagement();
        menu();
        System.out.println();
        System.out.println("Enter your option");
        int op = scanner.nextInt();
        while (op != 12) {
            switch (op) {
                case 1:
                    manage.showAll();
                    break;
                case 2:
                    manage.showAvailable();
                    break;
                case 3:
                    manage.changeDetails(scanner);
                    break;
                case 4:
                    manage.searchByType(scanner);
                    break;
                case 5:
                    manage.searchByCapacity(scanner);
                    break;
                case 6:
                    manage.addCustomerRecord(scanner);
                    break;
                case 7:
                    manage.searchByCustomerName(scanner);
                    break;
                case 8:
                    manage.displayCustomerRecord();
                    break;
                case 9:
                    manage.sortByType();
                    break;
                case 10:
                    manage.loadvehicleData();
                    break;
                case 11:
                    manage.saveVehicleData();
                    break;
                case 12:

                    break;
            }
            scanner.nextLine();
            System.out.println("\n\n");
            menu();
            System.out.println();
            System.out.println("Enter your option");
            op = scanner.nextInt();
        }
        System.out.println("Exiting.....");

    }

    static void menu() {
        System.out.println("1. Show All Vehicles");
        System.out.println("2. Show Available Vehicles");
        System.out.println("3. Change Vehicle Details");
        System.out.println("4. Search by Vehicle Type");
        System.out.println("5. Search by Seating Capacity");
        System.out.println("6. Add a Customer Record (Name + Vehicle ID)");
        System.out.println("7. Search for Customer by Name (first or last) and return vehicle ID if found");
        System.out.println("8. Display All Customer Records");
        System.out.println("9. Sort and Display Vehicles by Vehicle Type in Ascending Order");
        System.out.println("10. Load Vehicle Details from a File (Vehicle.txt) and update the array accordingly");
        System.out.println("11. Save Vehicle Data to a File (Vehicle.txt)");
        System.out.println("12. Quit");

    }

}
