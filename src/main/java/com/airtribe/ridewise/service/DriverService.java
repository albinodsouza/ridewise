package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.VehicleType;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class DriverService {

    private final List<Driver> drivers = new ArrayList<>();

    public Driver registerDriver(
            String name,
            String location,
            VehicleType vehicleType
    ) {

        String driverId = IdGenerator.generateDriverId();

        Driver driver = new Driver(
                driverId,
                name,
                location,
                vehicleType
        );

        drivers.add(driver);

        return driver;
    }

    public Driver getDriverById(String driverId) {

        return drivers.stream()
                .filter(driver -> driver.getId().equals(driverId))
                .findFirst()
                .orElse(null);
    }

    public void updateAvailability(
            String driverId,
            boolean available
    ) {

        Driver driver = getDriverById(driverId);

        if (driver != null) {
            driver.setAvailable(available);
        }
    }

    public List<Driver> getAvailableDrivers() {

        return drivers.stream()
                .filter(Driver::isAvailable)
                .toList();
    }

    public List<Driver> getAllDrivers() {

        return new ArrayList<>(drivers);
    }
}