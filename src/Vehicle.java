public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = (brand == null || brand.isBlank()) ? "Unknown Brand" : brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Vehicle: " + brand + " (" + year + ")");
    }

    public void assignDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }

    public void displayDriver() {
        if (driver == null) {
            System.out.println("Driver: Not assigned");
        } else {
            driver.displayDriverInfo();
        }
    }
}
