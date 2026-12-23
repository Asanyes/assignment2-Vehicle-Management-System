/**
 * Abstract superclass representing a general vehicle in the Vehicle Management System.
 *
 * Demonstrates:
 * - Abstraction via abstract methods (startEngine, stopEngine)
 * - Encapsulation with protected and default (package-private) access modifiers
 * - Shared state and concrete behavior reused by all subclasses
 */
public abstract class Vehicle {
    // Protected fields are directly accessible to subclasses and classes in the same package.
    protected String brand;
    protected int year;

    // Default (package-private) field tracks engine state within the package without public exposure.
    boolean engineRunning;

    /**
     * Initializes common vehicle attributes.
     *
     * @param brand manufacturer or brand name of the vehicle
     * @param year  manufacturing year of the vehicle
     */
    public Vehicle(String brand, int year) {
        setBrand(brand);
        setYear(year);
        this.engineRunning = false;
    }

    /**
     * Starts the vehicle's engine. Each subclass defines its own startup behavior.
     */
    public abstract void startEngine();

    /**
     * Stops the vehicle's engine. Each subclass defines its own shutdown behavior.
     */
    public abstract void stopEngine();

    /**
     * Displays basic vehicle information shared by all subclasses.
     */
    public void displayInfo() {
        System.out.println("Brand: " + brand + " | Year: " + year + " | Engine: " + getEngineStatus());
    }

    /**
     * Default (package-private) helper to update the engine state consistently across subclasses.
     *
     * @param running true if engine is started, false if stopped
     */
    void updateEngineState(boolean running) {
        this.engineRunning = running;
    }

    /**
     * Default (package-private) helper returning a human-readable engine status label.
     *
     * @return "Running" if started, otherwise "Stopped"
     */
    String getEngineStatus() {
        return engineRunning ? "Running" : "Stopped";
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            System.out.println("[Warning] Vehicle brand cannot be null or empty. Defaulting to \"Unknown\".");
            this.brand = "Unknown";
        } else {
            this.brand = brand.trim();
        }
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 1886 || year > 2100) {
            System.out.println("[Warning] Invalid manufacturing year (" + year + "). Defaulting to 2020.");
            this.year = 2020;
        } else {
            this.year = year;
        }
    }

    public boolean isEngineRunning() {
        return engineRunning;
    }
}
