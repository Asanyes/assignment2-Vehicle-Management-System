/**
 * Concrete subclass representing a passenger car.
 *
 * Directly inherits from Vehicle and demonstrates constructor chaining with super().
 */
public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    /**
     * Constructs a Car object and chains to the Vehicle superclass constructor.
     *
     * @param brand    manufacturer or brand name
     * @param year     manufacturing year
     * @param doors    number of doors (must be positive)
     * @param fuelType type of fuel (e.g., Gasoline, Hybrid, Electric)
     */
    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        setDoors(doors);
        setFuelType(fuelType);
    }

    @Override
    public void startEngine() {
        if (!engineRunning) {
            updateEngineState(true);
            System.out.println("[Car] " + brand + " (" + year + ") ignition turned on (" + fuelType + " engine purring).");
        } else {
            System.out.println("[Car] " + brand + " engine is already running.");
        }
    }

    @Override
    public void stopEngine() {
        if (engineRunning) {
            updateEngineState(false);
            System.out.println("[Car] " + brand + " (" + year + ") engine shut down safely.");
        } else {
            System.out.println("[Car] " + brand + " engine is already stopped.");
        }
    }

    @Override
    public void displayInfo() {
        System.out.print("Type: " + getClass().getSimpleName() + " | ");
        super.displayInfo();
        System.out.println("  -> Doors: " + doors + " | Fuel Type: " + fuelType);
    }

    public int getDoors() {
        return doors;
    }

    public void setDoors(int doors) {
        if (doors <= 0) {
            System.out.println("[Warning] Door count must be positive. Defaulting to 4.");
            this.doors = 4;
        } else {
            this.doors = doors;
        }
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        if (fuelType == null || fuelType.trim().isEmpty()) {
            System.out.println("[Warning] Fuel type cannot be null or empty. Defaulting to \"Gasoline\".");
            this.fuelType = "Gasoline";
        } else {
            this.fuelType = fuelType.trim();
        }
    }
}
