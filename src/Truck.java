public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;
    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year); this.capacity = capacity; this.numAxles = numAxles;
    }
    public double getCapacity() { return capacity; }
    public int getNumAxles() { return numAxles; }
    @Override public void startEngine() { System.out.println("Truck (" + brand + "): Heavy-duty diesel engine started."); }
    @Override public void stopEngine() { System.out.println("Truck (" + brand + "): Air brakes set, engine stopped."); }
    @Override public void displayInfo() { System.out.println("Truck: " + year + " " + brand + " | Capacity: " + capacity + "t | Axles: " + numAxles); }
}
