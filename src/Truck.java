import java.util.Locale;

/**
 * Concrete subclass representing a heavy-duty truck.
 *
 * Directly inherits from Vehicle and demonstrates constructor chaining with super().
 */
public class Truck extends Vehicle {
    private double capacity; // Cargo capacity in metric tons
    private int numAxles;

    /**
     * Constructs a Truck object and chains to the Vehicle superclass constructor.
     *
     * @param brand    manufacturer or brand name
     * @param year     manufacturing year
     * @param capacity cargo capacity in metric tons (must be positive)
     * @param numAxles number of axles (must be at least 2)
     */
    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        setCapacity(capacity);
        setNumAxles(numAxles);
    }

    @Override
    public void startEngine() {
        if (!engineRunning) {
            updateEngineState(true);
            System.out.println(String.format(
                    Locale.US,
                    "[Truck] %s (%d) diesel engine roared to life (capacity: %.1f t, %d axles).",
                    brand, year, capacity, numAxles));
        } else {
            System.out.println("[Truck] " + brand + " engine is already running.");
        }
    }

    @Override
    public void stopEngine() {
        if (engineRunning) {
            updateEngineState(false);
            System.out.println("[Truck] " + brand + " (" + year + ") air brakes set and diesel engine stopped.");
        } else {
            System.out.println("[Truck] " + brand + " engine is already stopped.");
        }
    }

    @Override
    public void displayInfo() {
        System.out.print("Type: Truck | ");
        super.displayInfo();
        System.out.println(String.format(
                Locale.US,
                "  -> Capacity: %.1f tons | Axles: %d",
                capacity, numAxles));
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        if (capacity <= 0) {
            System.out.println("[Warning] Truck capacity must be positive. Defaulting to 1.0 ton.");
            this.capacity = 1.0;
        } else {
            this.capacity = capacity;
        }
    }

    public int getNumAxles() {
        return numAxles;
    }

    public void setNumAxles(int numAxles) {
        if (numAxles < 2) {
            System.out.println("[Warning] Truck must have at least 2 axles. Defaulting to 2.");
            this.numAxles = 2;
        } else {
            this.numAxles = numAxles;
        }
    }
}
