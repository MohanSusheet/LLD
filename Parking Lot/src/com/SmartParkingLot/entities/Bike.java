package com.SmartParkingLot.entities;

import com.SmartParkingLot.enums.Size;

public class Bike extends Vehicle{

    public Bike(String vehicleNumber)
    {
        super(vehicleNumber, Size.SMALL);
    }
}
