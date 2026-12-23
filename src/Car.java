public class Car extends Vehicle {
    private int doors;
    private String fuelType;
    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = (fuelType != null && !fuelType.isBlank()) ? fuelType : "Unknown";
    }
    @Override
    public void startEngine() {
        System.out.println(brand + " car engine started smoothly (" + fuelType + ").");
    }
    @Override
    public void stopEngine() {
        System.out.println(brand + " car engine stopped.");
    }
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Car | Doors: " + doors + " | Fuel: " + fuelType);
    }
}
