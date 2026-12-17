class RentalVehicle {
    public static int totalVehicles = 0;

    public String registrationNumber;
    public String vehicleType;

    public RentalVehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }

    public void displayDetails() {
        System.out.println("Registration Number: " + registrationNumber
                + ", Vehicle Type: " + vehicleType);
    }

    public static boolean sameCategory(RentalVehicle vehicle1, RentalVehicle vehicle2) {
        return vehicle1.vehicleType.equalsIgnoreCase(vehicle2.vehicleType);
    }
}

public class VehicleRentalDemo {
    public static void main(String[] args) {
        RentalVehicle vehicle1 = new RentalVehicle("KA01AB1234", "Car");
        RentalVehicle vehicle2 = new RentalVehicle("KA02CD5678", "Bike");
        RentalVehicle vehicle3 = new RentalVehicle("KA03EF9012", "Car");

        vehicle1.displayDetails();
        vehicle2.displayDetails();
        vehicle3.displayDetails();

        System.out.println("Total registered vehicles: " + RentalVehicle.totalVehicles);

        System.out.println("Vehicle 1 and Vehicle 2 are in the same category: "
                + RentalVehicle.sameCategory(vehicle1, vehicle2));

        System.out.println("Vehicle 1 and Vehicle 3 are in the same category: "
                + RentalVehicle.sameCategory(vehicle1, vehicle3));
    }
}