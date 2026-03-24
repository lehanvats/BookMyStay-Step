# Book My Stay App

This project presents the design and implementation of a Hotel Booking Management System to illustrate the practical application of Core Java and fundamental data structures in real\-world scenarios.

The system is developed incrementally, with each use case introducing a specific concept that addresses common software engineering challenges such as fair request handling, inventory consistency, and prevention of double\-booking. By focusing on core logic and system behavior rather than user interface concerns, the project helps learners understand not only how data structures are used, but why they are essential in scalable and maintainable software systems.

## Use Case 1: Application Entry \& Welcome Message

### Goal
Establish a clear and predictable starting point for the Hotel Booking application by demonstrating how a Java program begins execution and produces console output.

### Actor
User \- runs the application from the command line or IDE.

### Flow
1. User runs the application.
2. JVM invokes the `main()` method.
3. Application prints a welcome message along with the application name and version.
4. Application terminates.

### Key Concepts Used
- **Class**: Even the simplest Java application must be defined inside a class. The class acts as a container for application behavior and marks the logical boundary of the program.
- **`main()` Method**: The entry point of every standalone Java application. The JVM looks specifically for: `public static void main(String[] args)`.
- **`static` Keyword**: Allows `main()` to execute without creating an object of the class.
- **Console Output**: `System.out.println()` sends text output to the console.
- **String Literals**: Text in double quotes is immutable and stored in the String pool.
- **Method Invocation**: Calling `println()` on `out` demonstrates object method invocation.
- **Application Flow**: Execution proceeds top to bottom inside `main()` unless altered by control structures.
- **JavaDoc Comments**: Used to document class purpose.
- **JavaDoc Annotations**: Tags such as `@author` and `@version` provide metadata and traceability.

### Key Requirements
- Create a Java class that represents the application entry point.
- Implement `main()` using the correct signature.
- Print a welcome message to the console.
- Display application name and version information.
- Use JavaDoc comments to document class intent.
- Ensure program executes and terminates without errors.

### Key Benefits
- Clear and predictable application startup behavior.
- Single, well\-defined execution entry point.
- Improved debuggability during early development.

### Drawbacks of Previous Stage
- Not applicable \(initial use case\).

---

## Use Case 2: Basic Room Types \& Static Availability

### Goal
Introduce object modeling through inheritance and abstraction before introducing data structures, allowing learners to focus on domain design rather than optimization.

### Actor
User \- runs the application to view predefined room types and their availability.

### Flow
1. User runs the application.
2. Room objects representing different room types are created.
3. Availability for each room type is stored using simple variables.
4. Room details and availability information are printed to the console.
5. Application terminates.

### Key Concepts Used
- **Abstract Class**: `Room` defines common attributes and behavior and should not be instantiated directly.
- **Inheritance**: `SingleRoom`, `DoubleRoom`, and `SuiteRoom` extend `Room`.
- **Polymorphism**: Different room implementations are handled via the `Room` type.
- **Encapsulation**: Room attributes such as beds, size, and price are controlled within domain classes.
- **Static Availability Representation**: Availability is intentionally stored in simple variables.
- **Separation of Domain and State**: Room objects define what a room is; availability variables define current system state.

### Key Requirements
- Define an abstract `Room` class with common attributes.
- Create concrete classes for Single, Double, and Suite rooms.
- Initialize room objects in the application entry point.
- Store room availability using individual variables.
- Display room details and availability to the console.

### Key Benefits
- Clear introduction to object\-oriented domain modeling.
- Demonstrates inheritance and abstraction in a real\-world context.
- Establishes a strong foundation for later inventory refactoring.

### Drawbacks of Previous Use Case
- Use Case 1 focused only on startup and execution flow.
- No domain modeling or business concepts were introduced.

---

## Use Case 3: Centralized Room Inventory Management

### Goal
Introduce centralized inventory management by replacing scattered availability variables with a single, consistent data structure, demonstrating how `HashMap` solves real\-world state management problems.

### Actor
`RoomInventory` \- responsible for managing and exposing room availability across the system.

### Flow
1. The system initializes the inventory component.
2. Room types are registered with available counts.
3. Availability is stored and retrieved from a centralized `HashMap`.
4. Updates to availability are performed through controlled methods.
5. Current inventory state is displayed when requested.

### Key Concepts Used
- **Problem of Scattered State**: Separate variables cause inconsistency, duplication, and poor scalability.
- **`HashMap<String, Integer>`**: Maps room types to available counts for fast access and updates.
- **O\(1\) Lookup**: Average constant\-time complexity for `get` and `put`.
- **Single Source of Truth**: Availability data is maintained in one structure.
- **Encapsulation of Inventory Logic**: Inventory operations are exposed through dedicated methods.
- **Separation of Concerns**: Inventory manages quantities, while room classes manage room characteristics.
- **Scalability**: New room types can be added by inserting new map entries.

### Key Requirements
- Initialize room availability using a constructor.
- Store availability using a `HashMap`.
- Provide methods to retrieve current availability.
- Support controlled updates to room availability.
- Ensure inventory state remains consistent across operations.

### Key Benefits
- Single source of truth for room availability.
- Constant\-time inventory access and updates.
- Improved scalability for new room types.

### Drawbacks of Previous Use Case
- Availability was managed using independent variables.
- This approach does not scale and increases risk of inconsistent state.

---

## Source
- Main implementation: `src/BookMyStayApp.java`

## Run

```powershell
javac .\src\BookMyStayApp.java
java -cp .\src BookMyStayApp
