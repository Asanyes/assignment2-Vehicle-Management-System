/**
 * Represents a licensed driver who can operate one or more vehicles.
 *
 * Demonstrates:
 * - Association with Vehicle (each Vehicle holds a Driver reference — composition;
 *   one Driver instance may be assigned to multiple Vehicle objects — aggregation)
 * - Encapsulation with private fields and validated setters
 */
public class Driver {
    private String name;
    private String licenseNumber;

    /**
     * Constructs a Driver with a name and license number.
     *
     * @param name          full name of the driver
     * @param licenseNumber driver's license identifier
     */
    public Driver(String name, String licenseNumber) {
        setName(name);
        setLicenseNumber(licenseNumber);
    }

    /**
     * Prints formatted driver information to the console.
     */
    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " | License #: " + licenseNumber);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("[Warning] Driver name cannot be null or empty. Defaulting to \"Unnamed Driver\".");
            this.name = "Unnamed Driver";
        } else {
            this.name = name.trim();
        }
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            System.out.println("[Warning] License number cannot be null or empty. Defaulting to \"N/A\".");
            this.licenseNumber = "N/A";
        } else {
            this.licenseNumber = licenseNumber.trim();
        }
    }

    @Override
    public String toString() {
        return name + " (License #: " + licenseNumber + ")";
    }
}
