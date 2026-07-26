package com.SmartParkingLot.entities;

import com.SmartParkingLot.enums.Size;

public class Bus extends Vehicle{

    public Bus(String vehicleNumber)
    {
        super(vehicleNumber, Size.LARGE);
    }
}
