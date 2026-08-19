package com.airtribe.ridewise.model;

public class Driver {

    private final String id;
    private final String name;
    private final String currentLocation;
    private final VehicleType vehicleType;

    private boolean available;
    private int activeRides;

    public Driver(
            String id,
            String name,
            String currentLocation,
            VehicleType vehicleType
    ) {
        this.id = id;
        this.name = name;
        this.currentLocation = currentLocation;
        this.vehicleType = vehicleType;
        this.available = true;
        this.activeRides = 0;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public boolean isAvailable() {
        return available;
    }

    public int getActiveRides() {
        return activeRides;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void incrementActiveRides() {
        activeRides++;
    }

    public void decrementActiveRides() {
        if (activeRides > 0) {
            activeRides--;
        }
    }

    @Override
    public String toString() {
        return "Driver{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", location='" + currentLocation + '\'' +
                ", vehicleType=" + vehicleType +
                ", available=" + available +
                ", activeRides=" + activeRides +
                '}';
    }
}