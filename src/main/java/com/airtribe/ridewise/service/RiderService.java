package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class RiderService {

    private final List<Rider> riders = new ArrayList<>();

    public Rider registerRider(
            String name,
            String location
    ) {

        String riderId = IdGenerator.generateRiderId();

        Rider rider = new Rider(
                riderId,
                name,
                location
        );

        riders.add(rider);

        return rider;
    }

    public Rider getRiderById(String riderId) {

        return riders.stream()
                .filter(rider -> rider.getId().equals(riderId))
                .findFirst()
                .orElse(null);
    }

    public List<Rider> getAllRiders() {

        return new ArrayList<>(riders);
    }
}