# Assignment 2: Object-Oriented Programming — Vehicle Management System

## A. Project Overview

The **Vehicle Management System** is a console-based Java application designed to demonstrate core Object-Oriented Programming (OOP) principles: **abstraction**, **inheritance** (direct and multi-level), **method overriding**, **composition**, and **aggregation**. It models a diverse fleet of vehicles operated by licensed drivers and processes them uniformly through an array of abstract superclass references (`Vehicle[]`).

### OOP Principles Applied
- **Abstraction:** `Vehicle` is declared `abstract` with two abstract methods (`startEngine()` and `stopEngine()`) that define a required contract for every vehicle type without prescribing engine-specific details, alongside concrete shared methods (`displayInfo()` and driver management).
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` directly extend `Vehicle` and reuse its fields, validation, and concrete methods via `super(...)`. As an optional bonus, `ElectricCar` extends `Car`, demonstrating **multi-level (indirect) inheritance** (`ElectricCar → Car → Vehicle`).
- **Composition & Aggregation (Association):** Every `Vehicle` holds a `private Driver driver` reference (composition/"has-a" slot on each vehicle), while a single `Driver` instance can be assigned to multiple `Vehicle` objects simultaneously (aggregation — demonstrated by assigning `Ayan Suleimenov` to both the `Car` and `Motorcycle`, and `Dana Akhmetova` to both the `Truck` and `ElectricCar`).
- **Polymorphism:** `Main` stores all vehicle objects inside a `Vehicle[]` array and iterates through them with a single loop, invoking overridden methods dynamically at runtime.

---

## B. Class Hierarchy

![UML Class Diagram](docs/uml-diagram.png)

### Superclass and Subclasses

| Class | File | Relationship | Fields | Key Methods |
|---|---|---|---|---|
| `Vehicle` *(abstract)* | `src/Vehicle.java` | Base abstract superclass | `protected String brand`, `protected int year`, `boolean engineRunning` *(default)*, `private Driver driver` | `abstract startEngine()`, `abstract stopEngine()`, `displayInfo()`, `updateEngineState(boolean)` *(default)*, `getEngineStatus()` *(default)*, `getDriver()`, `setDriver(Driver)`, `displayDriverInfo()` |
| `Car` | `src/Car.java` | Direct subclass of `Vehicle` | `private int doors`, `private String fuelType` | Constructor chaining `super(brand, year)`; overrides `startEngine()`, `stopEngine()`, `displayInfo()` |
| `Motorcycle` | `src/Motorcycle.java` | Direct subclass of `Vehicle` | `private boolean hasSidecar` | Constructor chaining `super(brand, year)`; overrides `startEngine()`, `stopEngine()`, `displayInfo()` |
| `Truck` | `src/Truck.java` | Direct subclass of `Vehicle` | `private double capacity`, `private int numAxles` | Constructor chaining `super(brand, year)`; overrides `startEngine()`, `stopEngine()`, `displayInfo()` |
| `ElectricCar` *(Bonus)* | `src/ElectricCar.java` | Direct subclass of `Car` / Indirect subclass of `Vehicle` | `private double batteryCapacityKWh`, `private int rangeKm` | Constructor chaining `super(brand, year, doors, "Electric")`; overrides `startEngine()`, `stopEngine()`, `displayInfo()` |
| `Driver` | `src/Driver.java` | Associated with `Vehicle` | `private String name`, `private String licenseNumber` | `displayDriverInfo()`, getters/setters with validation, `toString()` |
| `Main` | `src/Main.java` | Driver program | — | `main(String[] args)`: creates vehicles & drivers, assigns drivers, runs `Vehicle[]` loop, runs validation checks |

### Overridden Methods
- **`startEngine()`:** Each subclass provides type-specific startup behavior and updates `engineRunning` via the package-private helper `updateEngineState(true)`:
  - `Car` prints ignition startup with fuel type.
  - `Motorcycle` revs the engine and reports whether a sidecar is attached.
  - `Truck` starts the diesel engine and reports tonnage capacity and axle count.
  - `ElectricCar` powers on silently and reports battery capacity (kWh) and range (km).
- **`stopEngine()`:** Each subclass implements its own shutdown sequence (`shut down safely`, `kill switch engaged`, `air brakes set`, `regenerative braking locked`) and updates `engineRunning` to `false`.
- **`displayInfo()`:** `Car`, `Motorcycle`, and `Truck` invoke `super.displayInfo()` to print the shared `brand`, `year`, and engine status, then append their own fields. `Car` uses `getClass().getSimpleName()` so `ElectricCar` prints `Type: ElectricCar` automatically while reusing `Car.displayInfo()` and appending battery/range details.

### Access Modifiers Used
- **`protected` (`brand`, `year` in `Vehicle`):** Allows subclasses (`Car`, `Motorcycle`, `Truck`, `ElectricCar`) to read these shared attributes directly in overridden methods while keeping them hidden from unrelated classes outside the package.
- **Default / package-private (no modifier) (`engineRunning`, `updateEngineState(boolean)`, `getEngineStatus()` in `Vehicle`):** Restricts direct engine-state management to classes in the same package, preventing arbitrary external code from bypassing `startEngine()` / `stopEngine()` while allowing subclasses clean access.
- **`private` (`driver` in `Vehicle`, all subclass-specific fields, and `Driver` fields):** Enforces strict encapsulation so every update goes through validated setters (preventing null/empty strings, negative capacities, or invalid door/axle counts).
- **`public`:** Exposed on constructors, getters/setters, and core behavioral methods (`startEngine`, `stopEngine`, `displayInfo`, `displayDriverInfo`).

---

## C. Instructions to Compile and Run

### Option 1: Command Line
From the project root directory, navigate to `src/`, compile all Java source files, and run `Main`:

```bash
cd src
javac *.java
java Main
```

Alternatively, compile bytecode cleanly into `bin/` (keeps `src/` clean):

```bash
cd src
javac -d ../bin *.java
java -cp ../bin Main
```

### Option 2: VS Code
1. Open the `assignment2-vehicle-system` folder in VS Code.
2. Run **Terminal → Run Task… → Compile & Run Main** (configured in `.vscode/tasks.json`), **or** press **F5** to launch using `.vscode/launch.json` (`Run Main (Vehicle Management)`).

---

## D. Screenshots

### Program Execution Output
![Program Output](docs/screenshots/program_output.png)

---

## E. Reflection

Using inheritance substantially simplified the design of the Vehicle Management System. Instead of duplicating `brand`, `year`, `engineRunning`, `driver`, validation logic, and `displayDriverInfo()` across four separate classes, all shared state and behavior live once in the abstract `Vehicle` superclass. Constructor chaining with `super(brand, year)` ensured every subclass initializes its inherited state through a single validated path, and adding the bonus `ElectricCar` class required minimal code because it inherited both `Vehicle` and `Car` functionality cleanly. Method overriding then let each subclass customize `startEngine()`, `stopEngine()`, and `displayInfo()` so a single loop over a `Vehicle[]` array could trigger distinct, realistic behavior for every vehicle type through runtime polymorphism.

Working with `protected` and default (package-private) access modifiers introduced careful design trade-offs. Because all source files reside in the default Java package, both `protected` members and package-private members behave similarly at compile time, which made it important to choose modifiers based on architectural intent: `protected` for fields genuinely belonging to the inheritance hierarchy (`brand`, `year`), package-private for internal engine-state coordination (`engineRunning`, `updateEngineState`), and `private` for `driver` and subclass-specific fields so invariants cannot be bypassed. Ensuring safe `null` handling—both when a vehicle has no assigned driver (`displayDriverInfo()` prints `[Unassigned]`) and when scanning a `Vehicle[]` array that might contain `null` slots—prevented potential `NullPointerException` failures and kept the program robust.

---

## Git Workflow

This repository follows the branch strategy defined in the assignment:
- `main` — working release containing merged features
- `feature/vehicle` — abstract `Vehicle` superclass and subclasses (`Car`, `Motorcycle`, `Truck`, `ElectricCar`)
- `feature/driver` — `Driver` class and null-safe `Vehicle`–`Driver` association
- `feature/main` — `Main.java` driver program, `Vehicle[]` loop, and validation checks
- `feature/docs` — `README.md`, UML diagram, and program output screenshot
