package com.SmartParkingLot.strategy;

import com.SmartParkingLot.entities.ParkingFloor;
import com.SmartParkingLot.entities.ParkingSpot;
import com.SmartParkingLot.entities.Vehicle;

import java.util.List;
import java.util.Optional;

public interface ParkingStrategy
{
    Optional<ParkingSpot> findSpot(List<ParkingFloor> floors, Vehicle vehicle);
}
