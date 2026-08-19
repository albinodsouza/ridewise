package com.airtribe.ridewise.util;

import java.util.concurrent.atomic.AtomicInteger;

public final class IdGenerator {

    private static final AtomicInteger RIDER_ID = new AtomicInteger(0);
    private static final AtomicInteger DRIVER_ID = new AtomicInteger(0);
    private static final AtomicInteger RIDE_ID = new AtomicInteger(0);

    private IdGenerator() {
    }

    public static String generateRiderId() {
        return "R" + RIDER_ID.incrementAndGet();
    }

    public static String generateDriverId() {
        return "D" + DRIVER_ID.incrementAndGet();
    }

    public static String generateRideId() {
        return "RD" + RIDE_ID.incrementAndGet();
    }
}