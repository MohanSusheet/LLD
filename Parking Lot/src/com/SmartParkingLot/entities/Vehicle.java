package com.SmartParkingLot.entities;

import com.SmartParkingLot.enums.Size;

public class Vehicle {
    private final String vehicleNumber;
    private final Size VehicleSize;

    public Vehicle(String vehicleNumber, Size size) {
        this.vehicleNumber = vehicleNumber;
        this.VehicleSize = size;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public Size getSize() {
        return VehicleSize;
    }
}
