/**
 * Concrete subclass representing a motorcycle.
 *
 * Directly inherits from Vehicle and demonstrates constructor chaining with super().
 */
public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    /**
     * Constructs a Motorcycle object and chains to the Vehicle superclass constructor.
     *
     * @param brand      manufacturer or brand name
     * @param year       manufacturing year
     * @param hasSidecar true if the motorcycle is equipped with a sidecar
     */
    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        if (!engineRunning) {
            updateEngineState(true);
            String sidecarNote = hasSidecar ? "with sidecar" : "solo setup";
            System.out.println("[Motorcycle] " + brand + " (" + year + ") revved to life (" + sidecarNote + ").");
        } else {
            System.out.println("[Motorcycle] " + brand + " engine is already running.");
        }
    }

    @Override
    public void stopEngine() {
        if (engineRunning) {
            updateEngineState(false);
            System.out.println("[Motorcycle] " + brand + " (" + year + ") kill switch engaged; engine stopped.");
        } else {
            System.out.println("[Motorcycle] " + brand + " engine is already stopped.");
        }
    }

    @Override
    public void displayInfo() {
        System.out.print("Type: Motorcycle | ");
        super.displayInfo();
        System.out.println("  -> Has Sidecar: " + (hasSidecar ? "Yes" : "No"));
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }

    public void setHasSidecar(boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }
}
