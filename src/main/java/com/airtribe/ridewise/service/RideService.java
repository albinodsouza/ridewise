package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class RideService {

    private final DriverService driverService;
    private final RideMatchingStrategy matchingStrategy;
    private final FareStrategy fareStrategy;

    private final List<Ride> rides = new ArrayList<>();

    public RideService(
            DriverService driverService,
            RideMatchingStrategy matchingStrategy,
            FareStrategy fareStrategy
    ) {
        this.driverService = driverService;
        this.matchingStrategy = matchingStrategy;
        this.fareStrategy = fareStrategy;
    }

    public Ride requestRide(
            Rider rider,
            double distance
    ) {

        List<Driver> availableDrivers =
                driverService.getAvailableDrivers();

        if (availableDrivers.isEmpty()) {
            throw new NoDriverAvailableException(
                    "No drivers are currently available."
            );
        }

        String rideId =
                IdGenerator.generateRideId();

        Ride ride = new Ride(
                rideId,
                rider,
                distance
        );

        Driver selectedDriver =
                matchingStrategy.findDriver(
                        rider,
                        availableDrivers
                );

        if (selectedDriver == null) {
            throw new NoDriverAvailableException(
                    "No suitable driver found."
            );
        }

        ride.assignDriver(selectedDriver);

        selectedDriver.setAvailable(false);
        selectedDriver.incrementActiveRides();

        double fare =
                fareStrategy.calculateFare(ride);

        FareReceipt receipt =
                new FareReceipt(
                        ride.getId(),
                        fare
                );

        ride.setFareReceipt(receipt);

        rides.add(ride);

        return ride;
    }

    public void completeRide(String rideId) {

        Ride ride = getRideById(rideId);

        if (ride == null) {
            throw new IllegalArgumentException(
                    "Ride not found: " + rideId
            );
        }

        if (ride.getDriver() == null) {
            throw new IllegalStateException(
                    "Ride does not have an assigned driver."
            );
        }

        ride.complete();

        Driver driver = ride.getDriver();

        driver.decrementActiveRides();
        driver.setAvailable(true);
    }

    public Ride getRideById(String rideId) {

        return rides.stream()
                .filter(ride -> ride.getId().equals(rideId))
                .findFirst()
                .orElse(null);
    }

    public List<Ride> getAllRides() {

        return new ArrayList<>(rides);
    }
}