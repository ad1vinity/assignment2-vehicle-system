public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota Camry", 2023, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha MT-07", 2022, false);
        Truck truck = new Truck("Volvo FH16", 2021, 25.5, 4);

        Driver driver1 = new Driver("Alihan Serik", "KZ-104829");
        Driver driver2 = new Driver("Dana Nurlubek", "KZ-209341");

        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        SportsCar sportsCar = new SportsCar("Porsche 911", 2024, 2, "Petrol", 310);
        sportsCar.setDriver(driver2);

        Vehicle[] vehicles = { car, motorcycle, truck, sportsCar };

        for (Vehicle vehicle : vehicles) {
            if (vehicle == null) {
                continue;
            }
            System.out.println("========================================");
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();

            vehicle.displayAssignedDriver();
        }
        System.out.println("========================================");
    }
}
