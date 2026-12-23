public class Driver {
    private String name;
    private String licenseNumber;
    public Driver(String name, String licenseNumber) { this.name = name; this.licenseNumber = licenseNumber; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    public void displayDriverInfo() {
        String safeName = (name == null || name.isBlank()) ? "Unassigned" : name;
        String safeLicense = (licenseNumber == null || licenseNumber.isBlank()) ? "N/A" : licenseNumber;
        System.out.println("Driver: " + safeName + " | License: " + safeLicense);
    }
}
