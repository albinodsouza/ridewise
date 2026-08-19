package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

import java.time.LocalTime;

public class PeakHourFareStrategy implements FareStrategy {

    private static final double BASE_FARE = 50.0;
    private static final double PER_KM_RATE = 15.0;
    private static final double PEAK_MULTIPLIER = 1.5;

    @Override
    public double calculateFare(Ride ride) {

        double normalFare =
                BASE_FARE +
                        (ride.getDistance() * PER_KM_RATE);

        LocalTime currentTime = LocalTime.now();

        boolean peakHour =
                isPeakHour(currentTime);

        if (peakHour) {
            return normalFare * PEAK_MULTIPLIER;
        }

        return normalFare;
    }

    private boolean isPeakHour(LocalTime time) {

        LocalTime morningStart = LocalTime.of(8, 0);
        LocalTime morningEnd = LocalTime.of(10, 0);

        LocalTime eveningStart = LocalTime.of(17, 0);
        LocalTime eveningEnd = LocalTime.of(20, 0);

        return isBetween(
                time,
                morningStart,
                morningEnd
        ) || isBetween(
                time,
                eveningStart,
                eveningEnd
        );
    }

    private boolean isBetween(
            LocalTime time,
            LocalTime start,
            LocalTime end
    ) {
        return !time.isBefore(start)
                && !time.isAfter(end);
    }
}