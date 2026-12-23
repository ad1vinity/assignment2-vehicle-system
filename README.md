Assignment 2: Vehicle Management System
1. Project Overview
This project implements a simple Vehicle Management System in Java to demonstrate core Object-Oriented Programming (OOP) principles:
- Abstraction: The Vehicle class is an abstract superclass that contains common fields and abstract engine methods.
- Inheritance: Car, Motorcycle, and Truck extend the Vehicle class and use its common fields and constructor.
- Composition & Aggregation: Each vehicle has a reference to a Driver object, and one driver can be assigned to multiple vehicles.
- Polymorphism: Different vehicle objects are stored in a Vehicle[] array and processed using the same loop.
2. Class Hierarchy
- Vehicle (Abstract Superclass): Contains protected fields (brand, year, driver), a constructor, and two abstract methods: startEnngine() and stopEngine(). It also has concrete methods (displayInfo() and displayAssignedDriver()) with default access.
- Car (extends Vehicle): Has two additional private fields: doors and fuelType. It overrides the engine methods and displayInfo().
- Motorcycle (extends Vehicle): Adds a private field called hasSidecar and provides its own implementations of the inherited methods.
- Truck (extends Vehicle): Adds private fields capacity and numAxles and overrides the inherited methods.
- Driver: A separate class with private fields name and licenseNumber, as well as a displayDriverInfo() method.
Access Modifiers Used
- private is used for fields that should only be accessed inside their own class, such as subclass-specific fields and Driver fields.
- protected is used for the Vehicle fields (brand, year, driver) so that its subclasses can access them.
- Default access (package-private) is used for displayInfo() and displayAssignedDriver(), allowing classes in the same package to access these methods.
- SportsCar (extends Car): Bonus subclass demonstrating multi-level inheritance (Vehicle → Car → SportsCar). Adds private field maxSpeed and overrides startEngine(), stopEngine(), and displayInfo().
- UML Class Diagram
[docs/uml-diagram.png]
3. Instructions to Compile and Run
Open the terminal inside the src/ folder and enter the following commands:
```bash
javac *.java
java Main
```
4. Screenshots
[docs/screenshots/output.png]
5. Reflection
Using inheritance and the abstract Vehicle class made the project easier to organize. I didn't have to write the same fields (brand, year, and driver) and driver-related methods separately in every subclass. The super(brand, year) constructor also helped keep the initialization of each vehicle consistent.
Method overriding allowed each vehicle type to have its own engine behavior and information display. At the same time, polymorphism made it possible to store all vehicle objects in one Vehicle[] array and process them using a single loop.
One thing I found a little challenging was working with different access modifiers, especially understanding when to use private, protected, or default access. I also had to consider how to handle cases where a vehicle doesn't have an assigned driver (null).