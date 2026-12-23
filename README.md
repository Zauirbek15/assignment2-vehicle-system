# Assignment 2: Vehicle Management System

A Java console program that models vehicles and their drivers to demonstrate **inheritance**, **abstraction**, **method overriding**, **composition/aggregation** and **polymorphism**.

## A. Project Overview

The Vehicle Management System describes different types of vehicles (cars, motorcycles and trucks) and the drivers assigned to them.

| Class | Purpose |
|---|---|
| `Vehicle` | Abstract superclass with the common data of every vehicle (brand, year) and the methods every vehicle must have |
| `Car` | Subclass of `Vehicle` with doors and fuel type |
| `Motorcycle` | Subclass of `Vehicle` that may have a sidecar |
| `Truck` | Subclass of `Vehicle` with load capacity and number of axles |
| `Driver` | A driver with a name and a license number |
| `Main` | Creates drivers and vehicles, stores them in a `Vehicle[]` array and calls their methods in a loop |

**How the OOP concepts are used:**

- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle`, so `brand`, `year`, `displayInfo()` and the driver methods are written only once.
- **Abstraction:** `Vehicle` is an abstract class. It defines *what* every vehicle can do (`startEngine()`, `stopEngine()`), and each subclass decides *how*.
- **Method overriding:** every subclass overrides `startEngine()` and `stopEngine()` with its own behaviour.
- **Polymorphism:** one `Vehicle[]` array stores different vehicle types, and the same call `vehicle.startEngine()` runs a different version for each object.
- **Composition / aggregation (has-a):** every `Vehicle` has a `Driver`, and one driver can be assigned to several vehicles.
- **Encapsulation:** fields are `private` or `protected` and are set through constructors and methods with validation.

## B. Class Hierarchy

### UML diagram

```mermaid
classDiagram
    class Vehicle {
        <<abstract>>
        #String brand
        #int year
        -Driver driver
        +Vehicle(String brand, int year)
        +startEngine()* void
        +stopEngine()* void
        +displayInfo() void
        +assignDriver(Driver driver) void
        +getDriver() Driver
        +displayDriver() void
    }
    class Car {
        -int doors
        -String fuelType
        +Car(String brand, int year, int doors, String fuelType)
        +startEngine() void
        +stopEngine() void
    }
    class Motorcycle {
        -boolean hasSidecar
        +Motorcycle(String brand, int year, boolean hasSidecar)
        +startEngine() void
        +stopEngine() void
    }
    class Truck {
        -double capacity
        -int numAxles
        +Truck(String brand, int year, double capacity, int numAxles)
        +startEngine() void
        +stopEngine() void
    }
    class Driver {
        -String name
        -String licenseNumber
        +Driver(String name, String licenseNumber)
        +getName() String
        +getLicenseNumber() String
        +displayDriverInfo() void
    }
    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    Vehicle <|-- Truck
    Vehicle o-- Driver : has a
```

`-` private, `#` protected, `+` public, `*` abstract method, `<|--` inheritance (is-a), `o--` aggregation (has-a).

### Superclass: `Vehicle` (abstract)

- **Fields:** `brand` (String) and `year` (int) are `protected`; `driver` (Driver) is `private`.
- **Constructor:** `Vehicle(String brand, int year)` initializes the fields. If the brand is empty or `null`, it is set to `"Unknown Brand"`.
- **Abstract methods:** `startEngine()` and `stopEngine()` have no body. Every subclass **must** implement them.
- **Concrete methods:**
  - `displayInfo()` prints the brand and year (the same for all vehicles)
  - `assignDriver(Driver driver)` and `getDriver()` set and return the driver
  - `displayDriver()` prints the driver, or `Driver: Not assigned` if the driver is `null`
- An abstract class **cannot be instantiated**: `new Vehicle(...)` gives a compile error.

### Subclasses

All three subclasses use `extends Vehicle`, and every constructor calls the superclass constructor with **`super(brand, year)`** as its first statement (constructor chaining).

| Subclass | Own fields | Validation in constructor |
|---|---|---|
| `Car` | `doors` (int), `fuelType` (String) | at least 1 door; empty fuel type becomes `"Petrol"` |
| `Motorcycle` | `hasSidecar` (boolean) | — |
| `Truck` | `capacity` (double), `numAxles` (int) | capacity is not negative; at least 2 axles |

### Overridden methods

Each subclass overrides the two abstract methods with `@Override` and prints its own message:

| Class | `startEngine()` output |
|---|---|
| `Car` | `Car [Toyota Camry] engine started (Hybrid, 4 doors).` |
| `Motorcycle` | `Motorcycle [Yamaha MT-07] engine started (solo).` |
| `Truck` | `Truck [Volvo FH16] heavy engine started (24.5t, 4 axles).` |

### `Driver` and the has-a relationship

- **Fields:** `name` and `licenseNumber`, both `private`, with getters and `displayDriverInfo()`.
- **Each vehicle has a driver:** `Vehicle` stores a `Driver` object as a field. This is a **has-a** relationship.
- **Aggregation:** the `Driver` is created in `Main` and passed to vehicles with `assignDriver()`. It exists independently of any vehicle, and **one driver can drive several vehicles**: in `Main`, the same driver Zaurbek is assigned to both the car and the motorcycle.
- **Composition vs aggregation:** in composition, the part is created inside the whole and cannot exist without it (like an engine inside a car). In aggregation, the part is shared and lives on its own, which is how drivers work here.

### Access modifiers used

| Modifier | Where | Why |
|---|---|---|
| `private` | `driver` in `Vehicle`; all fields of `Car`, `Motorcycle`, `Truck`, `Driver` | hidden data, accessed only through methods (encapsulation) |
| `protected` | `brand`, `year` in `Vehicle` | subclasses can use them in their own `startEngine()` messages, but unrelated classes in other packages cannot |
| `public` | classes, constructors and methods | other classes, like `Main`, need to call them |
| default (no modifier) | not used | all classes are in the same package; `public` makes the intent clear |

## C. Instructions to Compile and Run

Requirements: JDK 17 or newer.

```bash
cd src
javac *.java
java Main
```

In IntelliJ IDEA: open `Main.java` and press **Shift + F10**.

## D. Screenshots

![Program output](docs/screenshots/output.png)

The output shows:

- every vehicle type starting and stopping its engine with **its own overridden message** (polymorphism through the `Vehicle[]` array)
- `displayInfo()` inherited from `Vehicle` working the same for all vehicles
- the **same driver (Zaurbek)** assigned to the car and the motorcycle (aggregation)
- `Driver: Not assigned` for the Hyundai Accent, which has no driver (safe `null` handling)

## E. Reflection

Inheritance made this project much easier than my first assignment. In Assignment 1, I wrote every field and method in each class. Here, I wrote `brand`, `year`, `displayInfo()` and the driver methods only once in the abstract `Vehicle` class, and `Car`, `Motorcycle` and `Truck` got them automatically with `extends`. Each subclass only adds its own fields, like `doors` or `numAxles`. Method overriding helped me give every vehicle its own behaviour: all of them have `startEngine()`, but each one prints a different message. The most interesting part for me was the loop over the `Vehicle[]` array: the same line `vehicle.startEngine()` calls a different method for a car, a motorcycle and a truck. Now I understand what polymorphism means in practice, and also why `@Override` is useful, because the compiler checks that I really override the parent method.

The hardest part was choosing the access modifiers. At first I wanted to make all fields `private`, like in Assignment 1, but then the subclasses could not use `brand` in their messages, so I made `brand` and `year` `protected`. I also learned that `protected` and default (no modifier) both work inside the same package, so in a small project like this the difference is hard to see. I kept `driver` private, because subclasses can use `assignDriver()` and `getDriver()`. Another challenge was a vehicle without a driver: calling a method on `null` gives a `NullPointerException`, so I added a check in `displayDriver()`. Besides Java, I practiced a proper Git workflow with feature branches. At first I forgot to merge one branch into `main`, but I found the mistake and fixed it before submitting.