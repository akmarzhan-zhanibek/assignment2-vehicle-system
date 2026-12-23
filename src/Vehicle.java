public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;
    public Vehicle(String brand, int year) { this.brand = brand; this.year = year; }
    public String getBrand() { return brand; }
    public int getYear() { return year; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    public abstract void startEngine();
    public abstract void stopEngine();
    public void displayInfo() { System.out.println("Vehicle: " + year + " " + brand); }
    public void displayDriver() {
        if (driver == null) System.out.println("Driver: None assigned");
        else driver.displayDriverInfo();
    }
}
