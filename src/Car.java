public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = Math.max(1, doors);
        this.fuelType = (fuelType == null || fuelType.isBlank()) ? "Petrol" : fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car [" + brand + "] engine started (" + fuelType + ", " + doors + " doors).");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car [" + brand + "] engine stopped.");
    }
}
