package proj_1242947_sec5;

public class Vehicle {

    private int vehicleid, capacity;
    private String vehicleType;
    private boolean isRented;
    private double rentalPricePerDay;

    public Vehicle() {

    }

    public Vehicle(int vehicleid, String vehicleType, int capacity, boolean isRented, double rentalPricePerDay) {
        this.vehicleid = vehicleid;
        this.vehicleType = vehicleType;
        this.capacity = capacity;
        this.isRented = isRented;
        this.rentalPricePerDay = rentalPricePerDay;
    }

    int getVehicleid() {
        return this.vehicleid;
    }

    String getVehicleType() {
        return this.vehicleType;
    }

    int getCapacity() {
        return this.capacity;
    }

    boolean getIsrented() {
        return this.isRented;
    }

    double getRentalPricePerDay() {
        return this.rentalPricePerDay;
    }

    void setVehicleid(int vehicleid) {
        if (validateID(vehicleid)) {
            this.vehicleid = vehicleid;
        } else {
            System.out.println("error: vehicle ID should be 1001-1050");
        }
    }

    void setVehicleType(String vehicleType) {
        if (validateType(vehicleType)) {
            this.vehicleType = vehicleType;
        } else {
            System.out.println("error: vehicle type should be Truck, Sedan or SUV");

        }
    }

    void setCapacity(int capacity) {
        if (validateCapacity(capacity)) {
            this.capacity = capacity;
        } else {
            System.out.println("error: capacity should be 2-7");
        }
    }

    void setIsRented(boolean isRented) {
        this.isRented = isRented;
    }

    void setRentalPricePerDay(double rentalPricePerDay) {
        this.rentalPricePerDay = rentalPricePerDay;
    }

    boolean validateID(int vehicleid) {
        if (vehicleid > 1050 || vehicleid < 1001) {
            return false;
        }
        return true;

    }

    boolean validateType(String vehicleType) {
        vehicleType = vehicleType.toLowerCase();
        if (vehicleType.equals("suv") || vehicleType.equals("truck") || vehicleType.equals("sedan")) {
            return true;
        } else {
            return false;
        }

    }

    boolean validateCapacity(int capacity) {
        if (capacity > 7 || capacity < 2) {
            return false;
        } else {
            return true;
        }
    }

    public String inferVehicleType(int vehicleid) {
        if (vehicleid >= 1001 && vehicleid <= 1020) {
            return "sedan";
        } else if (vehicleid >= 1021 && vehicleid <= 1040) {
            return "SUV";
        } else if (vehicleid >= 1041 && vehicleid <= 1050) {
            return "Truck";
        } else {
            return "Error: vehicle ID should be 1001 - 1050";
        }
    }

    @Override
    public String toString() {
        return String.format("Vehicle ID: %d, vehicle Type: %s, vehicle capacity: %d, vehicle price per day: %f. is it rented?: %s", vehicleid, vehicleType, capacity, rentalPricePerDay, isRented ? "yes" : "no");

    }
}
