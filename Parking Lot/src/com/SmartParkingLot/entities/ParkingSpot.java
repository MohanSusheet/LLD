package com.SmartParkingLot.entities;

import com.SmartParkingLot.enums.Size;

public class ParkingSpot
{
    private final String spotId;
    private final Size spotSize;
    private boolean isOccupied;
    private Vehicle vehicle;

    public ParkingSpot(String spotId, Size spotSize) {
        this.isOccupied = false;
        this.spotSize = spotSize;
        this.spotId = spotId;
    }

    public String getSpotId() {
        return spotId;
    }

    public Size getSpotSize() {
        return spotSize;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public boolean canFitVehicle(Vehicle vehicle)
    {
        if(isOccupied())return false;

        switch (vehicle.getSize())
        {
            case SMALL : return spotSize == Size.SMALL;

            case MEDIUM : return spotSize == Size.MEDIUM || spotSize == Size.LARGE;

            case LARGE : return spotSize == Size.LARGE;

            default: return false;
        }
    }

    public synchronized void parkVehicle(Vehicle vehicle)
    {
        //Inside the class itself, direct field access is preferred unless
        //the setter contains validation or business logic. So that unnecessary call stacks
        //can be avoided.
        this.isOccupied = true;
        this.vehicle = vehicle;
    }

    public synchronized void unparkVehicle() //no parameters are required
    {
        this.isOccupied = false;
        this.vehicle = null;
    }
}
