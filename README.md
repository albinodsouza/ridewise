# RideWise — Modular Ride-Sharing System

RideWise is a simplified console-based ride-sharing system developed to demonstrate object-oriented programming, SOLID principles, Strategy Pattern, composition over inheritance, low coupling, and separation of responsibilities.

The application supports rider registration, driver registration, driver availability, ride requests, driver matching, fare calculation, ride completion, and ride status tracking.

## Features

* Register riders
* Register drivers
* Support BIKE, AUTO, and CAR vehicle types
* View available drivers
* Request rides
* Match drivers using configurable strategies
* Calculate fares using configurable strategies
* Generate fare receipts
* Complete rides
* Track ride status
* Handle invalid console input
* Handle unavailable-driver scenarios

## Ride Matching Strategies

### NearestDriverStrategy

Selects an available driver using the nearest-driver strategy.

### LeastActiveDriverStrategy

Selects the available driver with the lowest number of active rides.

## Fare Strategies

### DefaultFareStrategy

Uses the standard fare calculation:

```text
Base Fare + (Distance × Per KM Rate)
```

Current implementation:

```text
₹50 + (distance × ₹15)
```

### PeakHourFareStrategy

Applies a peak-hour multiplier during configured peak periods.

## Ride Lifecycle

A ride follows this lifecycle:

```text
REQUESTED
    ↓
ASSIGNED
    ↓
COMPLETED
```

The model also supports:

```text
CANCELLED
```

## Project Structure

```text
ridewise
│
├── docs
│   ├── Requirements.md
│   ├── Class_Model.md
│   ├── SOLID_Reflection.md
│   └── Object_Relationships.md
│
├── src
│   ├── main
│   │   └── java
│   │       └── com
│   │           └── airtribe
│   │               └── ridewise
│   │                   ├── Main.java
│   │                   │
│   │                   ├── model
│   │                   │   ├── Rider.java
│   │                   │   ├── Driver.java
│   │                   │   ├── Ride.java
│   │                   │   ├── FareReceipt.java
│   │                   │   ├── RideStatus.java
│   │                   │   └── VehicleType.java
│   │                   │
│   │                   ├── strategy
│   │                   │   ├── RideMatchingStrategy.java
│   │                   │   ├── NearestDriverStrategy.java
│   │                   │   ├── LeastActiveDriverStrategy.java
│   │                   │   ├── FareStrategy.java
│   │                   │   ├── DefaultFareStrategy.java
│   │                   │   └── PeakHourFareStrategy.java
│   │                   │
│   │                   ├── service
│   │                   │   ├── RiderService.java
│   │                   │   ├── DriverService.java
│   │                   │   └── RideService.java
│   │                   │
│   │                   ├── exception
│   │                   │   └── NoDriverAvailableException.java
│   │                   │
│   │                   └── util
│   │                       └── IdGenerator.java
│
├── pom.xml
└── README.md
```

## Architecture

The application follows a layered design:

```text
Console Layer
     ↓
Service Layer
     ↓
Model / Strategy Layer
```

The main services are:

* `RiderService`
* `DriverService`
* `RideService`

The strategy layer provides configurable algorithms for:

* Driver matching
* Fare calculation

## SOLID Principles

### SRP

Each service and strategy has a focused responsibility.

### OCP

New matching or pricing strategies can be introduced without modifying `RideService`.

### LSP

All implementations of `RideMatchingStrategy` and `FareStrategy` can be substituted through their respective interfaces.

### ISP

The application uses small, focused interfaces.

### DIP

`RideService` depends on strategy abstractions rather than concrete strategy classes.

## Design Principles

### DRY

Business logic is centralized within services and strategies rather than duplicated in the console layer.

### KISS

The application uses simple Java objects and in-memory collections.

### YAGNI

Only functionality required for the MVP has been implemented.

### Law of Demeter

Components communicate with direct collaborators and avoid unnecessary deep method chains.

## Running the Application

### Requirements

* Java 17 or later
* IntelliJ IDEA or another Java IDE
* Maven

### Run from IntelliJ

Open:

```text
src/main/java/com/airtribe/ridewise/Main.java
```

Run:

```text
Main.main()
```

### Console Menu

The application provides:

```text
1. Add Rider
2. Add Driver
3. View Available Drivers
4. Request Ride
5. Complete Ride
6. View Rides
7. Exit
```

## Manual Testing

The application was manually tested through the console.

### Successful Ride Flow

```text
1. Register rider
2. Register drivers
3. View available drivers
4. Request a ride
5. Verify driver is assigned
6. Verify assigned driver becomes unavailable
7. View ride
8. Complete ride
9. Verify ride status becomes COMPLETED
10. Verify driver becomes available again
```

### Invalid Input Testing

The following cases were manually tested:

* Invalid menu option
* Empty rider name
* Empty driver name
* Invalid vehicle selection
* Invalid distance input
* Negative distance
* Unknown rider ID
* Unknown ride ID
* No available drivers

The application handles these cases without terminating unexpectedly.

## Example Fare

For a 10 km ride using the default fare strategy:

```text
Base Fare = ₹50
Distance = 10 km
Rate = ₹15/km

Fare = ₹50 + (10 × ₹15)

Fare = ₹200
```

## Future Extensions

The design can be extended with additional strategies and functionality, such as:

* Rating-based driver matching
* Vehicle-specific pricing
* Dynamic pricing
* GPS-based distance calculation
* Database persistence
* Payment processing
* Notifications
* Authentication

These features are intentionally outside the current MVP.

## Documentation

Additional design documentation is available in:

```text
docs/
├── Requirements.md
├── Class_Model.md
├── SOLID_Reflection.md
└── Object_Relationships.md
```

## Project Goal

The primary goal of RideWise is to demonstrate clean object-oriented design and the practical application of SOLID principles and Strategy Pattern in a small but extensible Java application.
