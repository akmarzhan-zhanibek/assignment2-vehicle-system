public class Car extends Vehicle {
    private int doors;
    private String fuelType;
    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year); this.doors = doors; this.fuelType = fuelType;
    }
    public int getDoors() { return doors; }
    public String getFuelType() { return fuelType; }
    @Override public void startEngine() { System.out.println("Car (" + brand + "): Starting " + fuelType + " ignition."); }
    @Override public void stopEngine() { System.out.println("Car (" + brand + "): Turning off engine."); }
    @Override public void displayInfo() { System.out.println("Car: " + year + " " + brand + " | Doors: " + doors + " | Fuel: " + fuelType); }
}
