package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;

import java.util.Comparator;
import java.util.List;

public class NearestDriverStrategy implements RideMatchingStrategy {

    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {

        return drivers.stream()
                .filter(Driver::isAvailable)
                .min(Comparator.comparingDouble(
                        driver -> calculateDistance(
                                rider.getLocation(),
                                driver.getCurrentLocation()
                        )
                ))
                .orElse(null);
    }

    private double calculateDistance(
            String riderLocation,
            String driverLocation
    ) {
        /*
         * For this console MVP, locations are represented
         * as strings rather than GPS coordinates.
         *
         * We therefore use a simple deterministic comparison
         * based on the location text.
         *
         * This can later be replaced with real coordinates
         * without changing RideService.
         */
        return Math.abs(
                riderLocation.hashCode() - driverLocation.hashCode()
        );
    }
}