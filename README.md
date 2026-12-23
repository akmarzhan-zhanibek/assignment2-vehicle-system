# Assignment 2: Vehicle Management System
## A. Project Overview
Java OOP console app implementing Vehicle, Car, Motorcycle, Truck, and Driver with inheritance, abstraction, method overriding, super chaining, and aggregation.
## B. Class Hierarchy
- Vehicle (abstract): protected brand and year, private driver, abstract startEngine/stopEngine, concrete displayInfo/displayDriver.
- Car, Motorcycle, Truck: extend Vehicle, call super(brand, year), override engine and display methods.
- Driver: encapsulates name and licenseNumber; shared across vehicles in Main.
## C. Instructions to Compile and Run
cd src && javac *.java && java Main
## D. Screenshots
See docs/screenshots/output.txt.
## E. Reflection
Inheritance avoided duplicating brand and year across subclasses and allowed polymorphic iteration in Main. Overriding methods kept lifecycle calls uniform while exposing type-specific details, and protected fields balance subclass access against encapsulation.
