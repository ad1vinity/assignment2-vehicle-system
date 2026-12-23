public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck (String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }
    @Override
    public void startEngine() {
        System.out.println(brand + " truck diesel engine rumbled on.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " truck engine powered down.");
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Truck | Capacity: " + capacity + " tons | Axles: " + numAxles);
    }
}
