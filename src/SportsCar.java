public class SportsCar extends Car {
    private int maxSpeed;
    public SportsCar(String brand, int year, int doors, String fuelType, int maxSpeed) {
        super(brand, year, doors, fuelType);
        this.maxSpeed = maxSpeed;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " sports car engine roared loudly!");
    }
    @Override
    public void stopEngine() {
        System.out.println(brand + " sports car engine cooled down and stopped.");
    }
    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Subtype: SportsCar | Max Speed: " + maxSpeed + " km/h");
    }
}
