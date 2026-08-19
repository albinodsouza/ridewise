# RideWise — Object Relationships

## 1. Rider → Ride

A rider can request rides.

A `Ride` maintains a reference to the `Rider` who requested it.

```text
Rider
  |
  | requests
  ↓
Ride
```

## 2. Driver → Ride

A ride may have an assigned driver.

The `Ride` maintains a reference to its assigned `Driver`.

```text
Driver
  |
  | assigned to
  ↓
Ride
```

## 3. Ride → FareReceipt

A ride contains its generated fare receipt.

The receipt represents the fare associated with that specific ride.

```text
Ride
  |
  | contains
  ↓
FareReceipt
```

This represents composition because the fare receipt exists as part of the ride's business result.

## 4. RideService → DriverService

`RideService` uses `DriverService` to retrieve available drivers.

```text
RideService
     |
     ↓
DriverService
```

This keeps driver management responsibilities inside `DriverService`.

## 5. RideService → RideMatchingStrategy

`RideService` depends on the `RideMatchingStrategy` abstraction.

```text
             RideMatchingStrategy
                    ▲
                    |
               RideService
                    |
          ┌─────────┴─────────┐
          ↓                   ↓
NearestDriverStrategy   LeastActiveDriverStrategy
```

## 6. RideService → FareStrategy

`RideService` depends on the `FareStrategy` abstraction.

```text
                 FareStrategy
                      ▲
                      |
                 RideService
                      |
             ┌────────┴────────┐
             ↓                 ↓
DefaultFareStrategy    PeakHourFareStrategy
```

## 7. Main → Services

The console application communicates with the service layer.

```text
                    Main
                     |
        ┌────────────┼────────────┐
        ↓            ↓            ↓
RiderService   DriverService   RideService
```

The console layer does not directly implement business logic.

## 8. Overall Relationship

```text
                         Main
                          |
          ┌───────────────┼───────────────┐
          ↓               ↓               ↓
   RiderService    DriverService     RideService
                                          |
                              ┌───────────┴───────────┐
                              ↓                       ↓
                    RideMatchingStrategy       FareStrategy
                              |                       |
                       ┌──────┴──────┐         ┌──────┴──────┐
                       ↓             ↓         ↓             ↓
                    Nearest       Least     Default        Peak
                    Driver        Active      Fare          Hour
                                  Driver
                             
Rider ───────────────→ Ride ←────────────── Driver
                          |
                          ↓
                    FareReceipt
```
