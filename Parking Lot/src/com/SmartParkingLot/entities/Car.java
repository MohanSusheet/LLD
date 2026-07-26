package com.SmartParkingLot.entities;

import com.SmartParkingLot.enums.Size;

public class Car extends Vehicle{

    public Car(String vehicleNumber)
    {
        super(vehicleNumber, Size.MEDIUM);
    }

}
