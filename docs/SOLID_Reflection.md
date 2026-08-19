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

A new driver matching strategy can be added by implementing the `RideMatchingStrategy` interface.

For example, a future `RatingBasedDriverStrategy` could provide a different driver selection algorithm without requiring changes to the existing `RideService` logic.

Similarly, a new fare strategy can implement the `FareStrategy` interface without changing the core ride service.

This allows the system to grow without repeatedly modifying existing business logic.

## 3. Liskov Substitution Principle

Both `NearestDriverStrategy` and `LeastActiveDriverStrategy` implement `RideMatchingStrategy`.

Either implementation can be supplied to `RideService`.

Likewise, `DefaultFareStrategy` and `PeakHourFareStrategy` implement `FareStrategy`.

The service can work with any valid implementation of these interfaces without needing to know the concrete class.

Therefore, the strategy implementations remain interchangeable.

## 4. Interface Segregation Principle

The application uses small, focused interfaces.

`RideMatchingStrategy` only defines driver matching behavior.

`FareStrategy` only defines fare calculation behavior.

Classes implementing these interfaces are not forced to implement unrelated methods.

This keeps the interfaces simple and focused.

## 5. Dependency Inversion Principle

`RideService` depends on the abstractions `RideMatchingStrategy` and `FareStrategy` rather than directly depending on concrete strategy classes.

These strategy dependencies are provided through the `RideService` constructor.

This means that different matching and pricing algorithms can be supplied without changing the internal ride-management logic.

This reduces coupling between `RideService` and individual strategy implementations.

## 6. DRY — Don't Repeat Yourself

Business logic is centralized inside the service and strategy layers.

The console application does not duplicate driver allocation or fare calculation logic.

Driver matching is handled by `RideMatchingStrategy`.

Fare calculation is handled by `FareStrategy`.

This avoids repeating the same business logic in multiple places.

## 7. KISS — Keep It Simple

The application uses simple Java classes and in-memory collections.

No unnecessary database, web server, external API, or infrastructure has been introduced.

The implementation focuses on the required MVP functionality.

## 8. YAGNI — You Aren't Gonna Need It

Only functionality required by the assignment has been implemented.

Potential future features such as payment processing, authentication, GPS integration, database persistence, and notifications have intentionally not been added.

This keeps the current implementation focused and maintainable.

## 9. Law of Demeter

Classes communicate primarily with their direct collaborators.

For example, `RideService` works directly with `DriverService`, `RideMatchingStrategy`, and `FareStrategy`.

The console layer communicates with the appropriate service classes instead of navigating through deeply nested object relationships.

This reduces unnecessary coupling between components.

## 10. Overall Design

The application uses composition rather than inheritance for selecting algorithms.

Driver matching is represented by the `RideMatchingStrategy` abstraction.

Its implementations include:

- `NearestDriverStrategy`
- `LeastActiveDriverStrategy`

Fare calculation is represented by the `FareStrategy` abstraction.

Its implementations include:

- `DefaultFareStrategy`
- `PeakHourFareStrategy`

The overall design allows new strategies to be added with minimal changes to the existing system.

## Conclusion

RideWise demonstrates the practical application of SOLID principles in a small Java application.

The use of focused services, small interfaces, and injected strategies keeps the system modular, maintainable, and extensible while avoiding unnecessary complexity.