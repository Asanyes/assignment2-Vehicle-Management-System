/**
 * Entry point for the Vehicle Management System (Assignment 2).
 *
 * Demonstrates:
 * - Polymorphism and arrays of abstract superclass references (Vehicle[])
 * - Method overriding (startEngine, stopEngine, displayInfo)
 * - Direct and indirect (multi-level) inheritance (ElectricCar -> Car -> Vehicle)
 * - Composition/aggregation between Vehicle and Driver
 * - Safe null-reference handling
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== Vehicle Management System ===");

        // 1. Create vehicle objects (direct subclasses + bonus multi-level subclass)
        Car car = new Car("Toyota Camry", 2023, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson Iron 883", 2021, false);
        Truck truck = new Truck("Volvo FH16", 2022, 18.5, 4);
        ElectricCar electricCar = new ElectricCar("Tesla Model 3", 2024, 4, 75.0, 580);

        // 2. Create Driver objects
        Driver driver1 = new Driver("Ayan Suleimenov", "KZ-482910");
        Driver driver2 = new Driver("Dana Akhmetova", "KZ-735104");

        // 3. Assign drivers to vehicles
        // Aggregation: driver1 is associated with multiple vehicles (car and motorcycle).
        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);
        electricCar.setDriver(driver2);

        // 4. Store all created vehicles in a Vehicle[] array
        Vehicle[] vehicles = { car, motorcycle, truck, electricCar };

        // 5 & 6. Process each vehicle polymorphically in a loop
        System.out.println("\n--- Fleet Operations ---");
        for (int i = 0; i < vehicles.length; i++) {
            Vehicle v = vehicles[i];
            if (v == null) {
                System.out.println("\n[Vehicle #" + (i + 1) + "] Empty slot (null reference skipped safely).");
                continue;
            }

            System.out.println("\n[Vehicle #" + (i + 1) + "]");
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            v.displayDriverInfo();
        }

        // Verification checks (Requirement 7: Testing Requirements)
        System.out.println("\n--- Validation Checks ---");
        System.out.println("Aggregation check (car & motorcycle share same Driver instance): "
                + (car.getDriver() == motorcycle.getDriver()));
        System.out.println("Direct inheritance check (car instanceof Vehicle): "
                + (car instanceof Vehicle));
        System.out.println("Multi-level inheritance check (electricCar instanceof Car && Vehicle): "
                + (electricCar instanceof Car && electricCar instanceof Vehicle));

        // Null-reference safety check with an unassigned vehicle
        Vehicle spareBike = new Motorcycle("Ural Gear Up", 2020, true);
        System.out.print("Null-safe driver check on unassigned vehicle -> ");
        spareBike.displayDriverInfo();
    }
}
