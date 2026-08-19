# RideWise — Class Model

## 1. Model Layer

### Rider

Represents a person requesting a ride.

Attributes:

* `id`
* `name`
* `location`

### Driver

Represents a driver who can accept rides.

Attributes:

* `id`
* `name`
* `currentLocation`
* `vehicleType`
* `available`
* `activeRides`

### Ride

Represents a ride requested by a rider.

Attributes:

* `id`
* `rider`
* `driver`
* `distance`
* `status`
* `fareReceipt`

### FareReceipt

Represents the fare generated for a ride.

Attributes:

* `rideId`
* `amount`
* `generatedAt`

### RideStatus

Represents the lifecycle status of a ride.

Values:

* `REQUESTED`
* `ASSIGNED`
* `COMPLETED`
* `CANCELLED`

### VehicleType

Represents the vehicle used by a driver.

Values:

* `BIKE`
* `AUTO`
* `CAR`

## 2. Strategy Layer

### RideMatchingStrategy

Interface defining the driver matching algorithm.

Method:

```java
Driver findDriver(Rider rider, List<Driver> drivers);
```

### NearestDriverStrategy

Selects an available driver using the nearest-driver matching algorithm.

### LeastActiveDriverStrategy

Selects the available driver with the fewest active rides.

### FareStrategy

Interface defining the fare calculation algorithm.

Method:

```java
double calculateFare(Ride ride);
```

### DefaultFareStrategy

Calculates the standard ride fare.

### PeakHourFareStrategy

Calculates the fare using a peak-hour multiplier when applicable.

## 3. Service Layer

### RiderService

Responsible for:

* Registering riders
* Finding riders by ID
* Returning registered riders

### DriverService

Responsible for:

* Registering drivers
* Finding drivers by ID
* Updating driver availability
* Returning available drivers
* Returning registered drivers

### RideService

Responsible for:

* Requesting rides
* Selecting drivers through `RideMatchingStrategy`
* Calculating fares through `FareStrategy`
* Creating fare receipts
* Completing rides
* Returning rides

## 4. Exception Layer

### NoDriverAvailableException

Runtime exception used when a requested ride cannot be assigned to an available driver.

## 5. Utility Layer

### IdGenerator

Generates unique identifiers for:

* Riders
* Drivers
* Rides

## 6. Application Layer

### Main

Provides the console interface and menu.

`Main` delegates business operations to the service layer.
