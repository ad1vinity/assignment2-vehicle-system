public class Driver {
    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber) {
        this.name = (name != null && !name.isBlank()) ? name : "Unknown";
        this.licenseNumber = (licenseNumber != null && !licenseNumber.isBlank()) ? licenseNumber : "N/A";
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }
    public void displayDriverInfo() {
        System.out.println("Driver: " + name + " | License: " + licenseNumber);
    }
}
