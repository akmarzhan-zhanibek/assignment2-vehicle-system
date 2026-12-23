public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2024, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2022, false);
        Truck truck = new Truck("Volvo", 2023, 18.5, 3);
        Driver sharedDriver = new Driver("Arman Suleimenov", "KZ-948271");
        Driver secondaryDriver = new Driver("Dana Karimova", "KZ-510394");
        car.setDriver(sharedDriver);
        truck.setDriver(sharedDriver);
        motorcycle.setDriver(secondaryDriver);
        Vehicle[] fleet = { car, motorcycle, truck };
        for (Vehicle v : fleet) {
            if (v == null) continue;
            System.out.println("----------------------------------------");
            v.startEngine(); v.displayInfo(); v.displayDriver(); v.stopEngine();
        }
    }
}
