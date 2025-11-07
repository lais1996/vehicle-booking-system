package vehicleBooking;

public class Main {
	public static void main(String[] args) {
		// Create vehicle management system
		VehicleManagement management = new VehicleManagement();

		// Add various vehicles to the system
		management.addVehicle(new SUV("Mercedes G-Class", 800));
		management.addVehicle(new SUV("BMW X5", 600));
		management.addVehicle(new eCar("Tesla Model 3", 500));
		management.addVehicle(new Plane("Boeing 737", 5000));
		management.addVehicle(new Plane("Airbus A320", 6000));
		management.addVehicle(new Helicopter("Bell 206", 700));
		management.addVehicle(new Boat("Yacht Sea Breeze", 300));
		management.addVehicle(new Boat("Speedboat Lightning", 200));
		management.addVehicle(new Jetski("Yamaha WaveRunner", 100));

		// Create customers
		Customer customer1 = new Customer(1, "Max Mustermann");
		Customer customer2 = new Customer(2, "Anna Schmidt");
		Customer customer3 = new Customer(3, "Peter Weber");

		// Set vehicle management for customers
		customer1.setVehicleManagement(management);
		customer2.setVehicleManagement(management);
		customer3.setVehicleManagement(management);

		// Demonstrate vehicle bookings
		System.out.println("=== Vehicle Booking System Demo ===\n");

		System.out.println("Customer 1: " + customer1.getName());
		customer1.searchAndBookVehicle(500, OperatingEnvironment.LAND);
		System.out.println();

		System.out.println("Customer 2: " + customer2.getName());
		customer2.searchAndBookVehicle(4000, OperatingEnvironment.AIR);
		System.out.println();

		System.out.println("Customer 3: " + customer3.getName());
		customer3.searchAndBookVehicle(150, OperatingEnvironment.WATER);
		System.out.println();

		// Try to book another vehicle for customer 1
		System.out.println("Customer 1: " + customer1.getName() + " (second booking)");
		customer1.searchAndBookVehicle(400, OperatingEnvironment.LAND);
		System.out.println();

		// Show all booked vehicles
		System.out.println("=== Final Booking Status ===");
		management.showBookedVehicles();
	}
}

