public class Main {
    public static void main(String[] args) {
        Driver driver1 = new Driver("Zaurbek", "KZ-482910");
        Driver driver2 = new Driver("Alisher", "KZ-903144");

        Car car = new Car("Toyota Camry", 2022, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Yamaha MT-07", 2023, false);
        Truck truck = new Truck("Volvo FH16", 2021, 24.5, 4);
        Car car2 = new Car("Hyundai Accent", 2019, 4, "Petrol");


        Vehicle[] fleet = {car, motorcycle, truck, car2};
        car.assignDriver(driver1);
        motorcycle.assignDriver(driver1);
        truck.assignDriver(driver2);


        for (Vehicle vehicle : fleet) {
            if (vehicle == null) {
                continue;
            }
            System.out.println("----------------------------------------");
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.displayDriver();
            vehicle.stopEngine();
        }
    }
}

