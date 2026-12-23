import java.util.Locale;

/**
 * Bonus subclass demonstrating multi-level (indirect) inheritance:
 * ElectricCar -> Car -> Vehicle.
 *
 * Chains constructor calls up through Car to Vehicle using super().
 */
public class ElectricCar extends Car {
    private double batteryCapacityKWh;
    private int rangeKm;

    /**
     * Constructs an ElectricCar with fuel type fixed to "Electric".
     *
     * @param brand              manufacturer or brand name
     * @param year               manufacturing year
     * @param doors              number of doors
     * @param batteryCapacityKWh battery pack size in kWh
     * @param rangeKm            estimated driving range per charge in km
     */
    public ElectricCar(String brand, int year, int doors, double batteryCapacityKWh, int rangeKm) {
        super(brand, year, doors, "Electric");
        setBatteryCapacityKWh(batteryCapacityKWh);
        setRangeKm(rangeKm);
    }

    @Override
    public void startEngine() {
        if (!engineRunning) {
            updateEngineState(true);
            System.out.println(String.format(
                    Locale.US,
                    "[ElectricCar] %s (%d) powered on silently (%.1f kWh battery, %d km range).",
                    brand, year, batteryCapacityKWh, rangeKm));
        } else {
            System.out.println("[ElectricCar] " + brand + " powertrain is already active.");
        }
    }

    @Override
    public void stopEngine() {
        if (engineRunning) {
            updateEngineState(false);
            System.out.println("[ElectricCar] " + brand + " (" + year + ") powertrain powered down; regenerative braking locked.");
        } else {
            System.out.println("[ElectricCar] " + brand + " powertrain is already off.");
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println(String.format(
                Locale.US,
                "  -> [ElectricCar] Battery: %.1f kWh | Range: %d km",
                batteryCapacityKWh, rangeKm));
    }

    public double getBatteryCapacityKWh() {
        return batteryCapacityKWh;
    }

    public void setBatteryCapacityKWh(double batteryCapacityKWh) {
        if (batteryCapacityKWh <= 0) {
            System.out.println("[Warning] Battery capacity must be positive. Defaulting to 60.0 kWh.");
            this.batteryCapacityKWh = 60.0;
        } else {
            this.batteryCapacityKWh = batteryCapacityKWh;
        }
    }

    public int getRangeKm() {
        return rangeKm;
    }

    public void setRangeKm(int rangeKm) {
        if (rangeKm <= 0) {
            System.out.println("[Warning] Driving range must be positive. Defaulting to 300 km.");
            this.rangeKm = 300;
        } else {
            this.rangeKm = rangeKm;
        }
    }
}
