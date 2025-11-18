package proj_1242947_sec5;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class VehicleManagement {

    private final Vehicle vehicle = new Vehicle();
    private final Vehicle[] vehicles = new Vehicle[50];
    private final String[][] customerRecords = new String[50][2];

    public VehicleManagement() {
        initializeVehicles();
    }

    private void initializeVehicles() {
        for (int i = 0; i < 20; i++) {
            vehicles[i] = new Vehicle(1001 + i, "Sedan", 5, false, 60.0);
        }
        for (int i = 20; i < 40; i++) {
            vehicles[i] = new Vehicle(1001 + i, "SUV", 7, false, 100.0);
        }
        for (int i = 40; i < 50; i++) {
            vehicles[i] = new Vehicle(1001 + i, "Truck", 2, false, 120.0);
        }
    }

    public void showAll() {
        System.out.println("\t\t\t\t\t\tSedans: ");
        for (int i = 0; i < 20; i++) {

            System.out.println(vehicles[i]);
        }
        System.out.println("\t\t\t\t\t\tSUV: ");
        for (int i = 20; i < 40; i++) {

            System.out.println(vehicles[i]);
        }
        System.out.println("\t\t\t\t\t\tTrucks: ");
        for (int i = 40; i < 50; i++) {

            System.out.println(vehicles[i]);
        }
    }

    public void showAvailable() {
        System.out.println("\t\t\t\t\t\tSedans: ");
        for (int i = 0; i < 20; i++) {
            if (vehicles[i].getIsrented() == false) {
                System.out.println(vehicles[i]);
            }
        }
        System.out.println("\t\t\t\t\t\tSUV: ");
        for (int i = 20; i < 40; i++) {
            if (vehicles[i].getIsrented() == false) {
                System.out.println(vehicles[i]);
            }
        }
        System.out.println("\t\t\t\t\t\tTrucks: ");
        for (int i = 40; i < 50; i++) {
            if (vehicles[i].getIsrented() == false) {
                System.out.println(vehicles[i]);
            }
        }
    }

    public void changeDetails(Scanner scanner) {
        System.out.println("enter the ID of the vehicle that you want to change: ");
        int id = scanner.nextInt();
        for (int i = 0; i < vehicles.length; i++) {
            if (id == vehicles[i].getVehicleid()) {
                System.out.println("current details: ");
                System.out.println(vehicles[i]);
                System.out.println();
                scanner.nextLine();
                System.out.println("enter the new type(sedan // SUV // Truck: )");
                String newType = scanner.nextLine();
                if (vehicles[i].validateType(newType) == true) {
                    vehicles[i].setVehicleType(newType);
                } else {
                    System.out.println("error: vehicle type should be Truck, Sedan or SUV");
                    break;
                }
                System.out.println();
                System.out.println("enter the new capacity(2 // 5 // 7): ");
                int newCapacity = scanner.nextInt();
                if (vehicles[i].validateCapacity(newCapacity) == true) {
                    vehicles[i].setCapacity(newCapacity);
                } else {
                    System.out.println("error: capacity should be 2-7");
                    break;
                }
                System.out.println();
                System.out.println("is the vehicle rented? (true // false): ");
                boolean newIsRented = scanner.nextBoolean();
                vehicles[i].setIsRented(newIsRented);
                System.out.println();
                System.out.println("enter the new rental price: ");
                double newPrice = scanner.nextDouble();
                vehicles[i].setRentalPricePerDay(newPrice);
                System.out.println("details has been changed!");

            } else {
                System.out.println("error: vehicle can't be found(vehicle ID should be 1001-1050)");
                break;
            }
        }

    }

    public void searchByType(Scanner scanner) {
        System.out.println("enter which the type of the vehicle(Sedan // SUV // Truck): ");
        scanner.nextLine();
        String type = scanner.nextLine();
        if (type.equalsIgnoreCase("sedan")) {
            for (int i = 0; i < 20; i++) {
                System.out.println(vehicles[i]);
            }
        }
        if (type.equalsIgnoreCase("SUV")) {
            for (int i = 20; i < 40; i++) {
                System.out.println(vehicles[i]);
            }
        }
        if (type.equalsIgnoreCase("truck")) {
            for (int i = 40; i < 50; i++) {
                System.out.println(vehicles[i]);
            }
        }
        if (!type.equalsIgnoreCase("sedan") || !type.equalsIgnoreCase("SUV") || !type.equalsIgnoreCase("truck")) {
            System.out.println("error: type is not valid");
        }

    }

    public void searchByCapacity(Scanner scanner) {
        System.out.println("enter the capacity of the vehicle that you are looking for(7 // 5 // 2): ");
        int capacity = scanner.nextInt();
        if (capacity == 5) {
            for (int i = 0; i < 20; i++) {
                System.out.println(vehicles[i]);
            }
        }
        if (capacity == 7) {
            for (int i = 20; i < 40; i++) {
                System.out.println(vehicles[i]);
            }
        }
        if (capacity == 2) {
            for (int i = 40; i < 50; i++) {
                System.out.println(vehicles[i]);
            }
        }
        if (capacity != 5 || capacity != 7 || capacity != 2) {
            System.out.println("error: capacity should be 2, 5 or 7");
        }
    }

    public void addCustomerRecord(Scanner scanner) {
        System.out.println("Enter the customer Name: ");
        scanner.nextLine();
        String name = scanner.nextLine().toUpperCase();
        System.out.println("Enter the vehicle ID: ");
        String vehicleid = scanner.nextLine();
        int vehicleidint = Integer.parseInt(vehicleid);
        vehicle.validateID(vehicleidint);
        for (int i = 0; i < customerRecords.length; i++) {
            if (customerRecords[i][0] == null) {
                customerRecords[i][0] = name;
                customerRecords[i][1] = vehicleid;
                break;
            }

        }
        for (int i = 0; i < vehicles.length; i++) {
            if (vehicles[i].getVehicleid() == vehicleidint) {
                vehicles[i].setIsRented(true);
                break;
            }
        }

        System.out.println("Customer has been added");

    }

    public void searchByCustomerName(Scanner scanner) {
        System.out.println("Enter the customer name (first or last)");
        scanner.nextLine();
        String name = scanner.nextLine().toUpperCase();
        try {
            for (int i = 0; i < customerRecords.length; i++) {
                if (customerRecords[i][0] == null) {
                    break;
                }
                if (customerRecords[i][0].contains(name)) {
                    System.out.println("Name: " + customerRecords[i][0] + " vehicle ID: " + customerRecords[i][1]);
                }

            }
        } catch (NullPointerException e) {
            System.out.println("error name can't be found");
        }
    }

    public void displayCustomerRecord() {
        for (int i = 0; i < customerRecords.length; i++) {

            if (customerRecords[i][0] == null) {
                continue;
            }
            System.out.println("Name: " + customerRecords[i][0] + " vehicle ID: " + customerRecords[i][1]);
            System.out.println();
        }
    }

    public void sortByType() {
        for (int i = 0; i < vehicles.length - 1; i++) {
            for (int j = 0; j < vehicles.length - i - 1; j++) {
                String type1 = vehicles[j].getVehicleType().toUpperCase();
                String type2 = vehicles[j + 1].getVehicleType().toUpperCase();
                if (type1.compareTo(type2) > 0) {
                    Vehicle temp = vehicles[j];
                    vehicles[j] = vehicles[j + 1];
                    vehicles[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(vehicles[i]);
        }
    }

    public void loadvehicleData() {
        try {

            BufferedReader reader = new BufferedReader(new FileReader("Vehicle.txt"));
            try {

                for (int i = 0; i < vehicles.length; i++) {
                    String Line = reader.readLine();
                    String[] splitted = Line.split(",");
                    int id = Integer.parseInt(splitted[0]);
                    String type = vehicle.inferVehicleType(id);
                    Boolean rented = Boolean.parseBoolean(splitted[1]);
                    int capacity = Integer.parseInt(splitted[2]);
                    double price = Double.parseDouble(splitted[3]);
                    vehicles[i] = new Vehicle(id, type, capacity, rented, price);

                }
                reader.close();
            } catch (IOException e) {
                System.out.println("Error loading file");
            }
        } catch (FileNotFoundException e) {
            System.out.println("File does not exist");
        }
        System.out.println("data has been loaded");
    }

    public void saveVehicleData() {
        try {
            FileWriter writer = new FileWriter("Vehicle.txt");
            for (int i = 0; i < vehicles.length; i++) {
                writer.write(vehicles[i].getVehicleid() + "," + vehicles[i].getIsrented() + "," + vehicles[i].getCapacity() + "," + vehicles[i].getRentalPricePerDay());
                writer.write("\n");

            }
            writer.close();
            System.out.println("Data has been saved");
        } catch (IOException e) {
            System.out.println("Error Saving to the file");
        }
    }

}
