public abstract class Vehicle {
    protected String brand;
    protected int year;
    protected Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = (brand != null && !brand.isBlank()) ? brand : "Unknown";
        this.year = year;
    }
    public abstract void startEngine();
    public abstract void stopEngine();
    void displayInfo() {
        System.out.println("Brand: " + brand + " | Year: " + year);
    }
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Driver getDriver() {
        return driver;
    }
    void displayAssignedDriver() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("Driver: Not assigned");
        }
    }
}
