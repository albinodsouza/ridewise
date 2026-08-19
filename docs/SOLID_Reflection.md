# RideWise — SOLID Reflection

## 1. Single Responsibility Principle

Each major class has a focused responsibility.

`RiderService` handles rider-related operations.

`DriverService` handles driver-related operations.

`RideService` handles ride-related business operations.

`FareStrategy` implementations handle fare calculation.

`RideMatchingStrategy` implementations handle driver selection.

`Main` handles console interaction.

This separation prevents one class from becoming responsible for the entire application.

## 2. Open/Closed Principle

The system is open for extension and closed for modification through the strategy interfaces.

For example, a new driver matching strategy can be added:

```java
public class RatingBasedDriverStrategy
        implements RideMatchingStrategy {
    
    // implementation
}
```

The existing `RideService` does not need to be modified.

Similarly, a new fare strategy can implement:

```java
FareStrategy
```

without changing the core ride service.

## 3. Liskov Substitution Principle

Both:

* `NearestDriverStrategy`
* `LeastActiveDriverStrategy`

implement `RideMatchingStrategy`.

Either implementation can be passed to `RideService`.

Likewise:

* `DefaultFareStrategy`
* `PeakHourFareStrategy`

can both be substituted wherever `FareStrategy` is expected.

The service does not need to know which concrete implementation it receives.

## 4. Interface Segregation Principle

The application uses small, focused interfaces.

`RideMatchingStrategy` only defines driver matching behavior.

`FareStrategy` only defines fare calculation behavior.

Classes implementing these interfaces are not forced to implement unrelated methods.

## 5. Dependency Inversion Principle

`RideService` depends on the abstractions:

```java
RideMatchingStrategy
FareStrategy
```

rather than directly depending on:

```java
NearestDriverStrategy
DefaultFareStrategy
```

These dependencies are provided through the constructor.

For example:

```java
new RideService(
    driverService,
    new NearestDriverStrategy(),
    new DefaultFareStrategy()
);
```

This makes the ride service loosely coupled and allows different strategies to be composed.

## 6. DRY

Ride allocation and fare calculation are centralized in their respective services and strategies.

The console layer does not duplicate business logic.

## 7. KISS

The application uses simple Java classes and in-memory collections.

No database, external API, web server, or unnecessary infrastructure is introduced because these are outside the MVP requirements.

## 8. YAGNI

Only functionality required by the assignment has been implemented.

Potential future features such as:

* Payment processing
* Authentication
* GPS integration
* Database persistence
* Notifications
* Multiple riders per trip

have intentionally not been added.

## 9. Law of Demeter

Classes communicate with their direct collaborators rather than navigating through deeply nested object structures.

The service layer communicates directly with:

* `DriverService`
* `RideMatchingStrategy`
* `FareStrategy`

The console layer communicates directly with the appropriate services.

## 10. Overall Design

The design uses composition rather than inheritance for selecting algorithms.

The main extension points are:

```text
RideMatchingStrategy
        ↓
NearestDriverStrategy
LeastActiveDriverStrategy
```

and:

```text
FareStrategy
        ↓
DefaultFareStrategy
PeakHourFareStrategy
```

This keeps the system modular and makes future changes easier.
