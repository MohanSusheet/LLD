package com.SmartParkingLot.entities;

import com.SmartParkingLot.enums.Size;

import java.util.Comparator;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;


public class ParkingFloor
{
    private final int floorNumber;
    private final Map<String, ParkingSpot> spots;

    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
        this.spots = new ConcurrentHashMap<>();
    }

    public void addSpot(ParkingSpot parkingSpot)
    {
        spots.put(parkingSpot.getSpotId(), parkingSpot);
    }

    public void displayAvailability()
    {
        Map<Size, Long> availableSpots = spots.values().stream()
                .filter(spot -> !spot.isOccupied())
                .collect(Collectors.groupingBy(ParkingSpot::getSpotSize, Collectors.counting()));

        for(Size size: Size.values())
        {
            System.out.println(size + " -> " + availableSpots.getOrDefault(size, 0L));
        }

        //Alternate implementation
        /*
        Map<VehicleSize, Long> availableCounts = new HashMap<>();

        for (ParkingSpot spot : spots.values()) {

            if (spot.isOccupied())
                continue;

            VehicleSize size = spot.getSpotSize();

            availableCounts.put(
                    size,
                    availableCounts.getOrDefault(size, 0L) + 1
            );
        }
        */
    }

    public synchronized Optional<ParkingSpot> findAvailableSpot(Vehicle vehicle)
    {
        return spots.values().stream()
                .filter(spot -> !spot.isOccupied() && spot.canFitVehicle(vehicle))
                .sorted(Comparator.comparing(ParkingSpot::getSpotSize))
                .findFirst();

        //Alternate implementation using loop to iterate over the spots map.
//        ParkingSpot bestSpot = null;
//
//        for (ParkingSpot spot : spots.values()) {
//
//            if (spot.isOccupied())
//                continue;
//
//            if (!spot.canFitVehicle(vehicle))
//                continue;
//
//            if (bestSpot == null ||
//                    spot.getSpotSize().compareTo(bestSpot.getSpotSize()) < 0) {
//
//                bestSpot = spot;
//            }
//        }
//
//        return Optional.ofNullable(bestSpot);
    }
}
