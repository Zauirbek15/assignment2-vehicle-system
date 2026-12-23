public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        String sidecarNote = hasSidecar ? "with sidecar" : "solo";
        System.out.println("Motorcycle [" + brand + "] engine started (" + sidecarNote + ").");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle [" + brand + "] engine stopped.");
    }
}
