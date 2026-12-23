public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = Math.max(0.0, capacity);
        this.numAxles = Math.max(2, numAxles);
    }

    @Override
    public void startEngine() {
        System.out.println("Truck [" + brand + "] heavy engine started (" + capacity + "t, " + numAxles + " axles).");
    }

    @Override
    public void stopEngine() {
        System.out.println("Truck [" + brand + "] heavy engine stopped.");
    }
}
