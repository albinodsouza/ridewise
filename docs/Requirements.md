# RideWise — Requirements

## 1. Project Overview

RideWise is a simplified console-based ride-sharing system inspired by applications such as Uber and Ola.

The system allows riders to register, drivers to register and become available for rides, riders to request rides, drivers to be matched using configurable strategies, fares to be calculated using configurable pricing strategies, and rides to be completed.

The project focuses on demonstrating object-oriented design, SOLID principles, Strategy Pattern, composition over inheritance, low coupling, and separation of responsibilities.

## 2. Functional Requirements

### 2.1 Register Riders

The system shall allow a rider to be registered with:

* Rider ID
* Name
* Location

### 2.2 Register Drivers

The system shall allow a driver to be registered with:

* Driver ID
* Name
* Current location
* Vehicle type
* Availability status

Supported vehicle types:

* BIKE
* AUTO
* CAR

### 2.3 View Available Drivers

The system shall display drivers who are currently available to accept rides.

### 2.4 Request a Ride

A rider shall be able to request a ride by providing:

* Rider ID
* Distance

The system shall create a ride and attempt to assign an available driver.

### 2.5 Match a Driver

The system shall use a `RideMatchingStrategy` to select a driver.

Supported strategies:

* `NearestDriverStrategy`
* `LeastActiveDriverStrategy`

### 2.6 Calculate Fare

The system shall use a `FareStrategy` to calculate the ride fare.

Supported strategies:

* `DefaultFareStrategy`
* `PeakHourFareStrategy`

### 2.7 Track Ride Status

A ride shall support the following statuses:

* REQUESTED
* ASSIGNED
* COMPLETED
* CANCELLED

### 2.8 Complete a Ride

The system shall allow an assigned ride to be completed.

When a ride is completed:

* Ride status becomes `COMPLETED`
* The assigned driver becomes available
* The driver's active ride count is decreased

## 3. Console Requirements

The application shall provide the following menu:

1. Add Rider
2. Add Driver
3. View Available Drivers
4. Request Ride
5. Complete Ride
6. View Rides
7. Exit

The console application shall:

* Validate user input
* Handle invalid input without crashing
* Delegate business operations to service classes
* Avoid placing business logic directly inside the menu handling

## 4. Non-Functional Requirements

### Extensibility

New ride matching strategies and fare calculation strategies should be addable without modifying the core ride service logic.

### Low Coupling

Services should depend on abstractions where appropriate rather than concrete strategy implementations.

### Maintainability

Classes should have focused responsibilities and readable implementations.

### Simplicity

The system should implement the required MVP functionality without introducing unnecessary infrastructure or features.

## 5. Design Patterns

### Strategy Pattern

The Strategy Pattern is used for:

* Driver matching
* Fare calculation

This allows algorithms to be changed independently of `RideService`.

## 6. Error Handling

The application handles:

* Invalid menu options
* Empty input
* Invalid distance values
* Unknown rider IDs
* Unknown ride IDs
* No available drivers

`NoDriverAvailableException` is used when a ride cannot be assigned because no suitable driver is available.
