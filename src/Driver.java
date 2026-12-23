public class Driver {
    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber) {
        this.name = (name == null || name.isBlank()) ? "Unknown Driver" : name;
        this.licenseNumber = (licenseNumber == null || licenseNumber.isBlank()) ? "N/A" : licenseNumber;
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " | License: " + licenseNumber);
    }
}

