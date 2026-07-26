package com.SmartParkingLot.strategy;

import com.SmartParkingLot.entities.ParkingTicket;

public interface FeeStrategy {
    double calculateFee(ParkingTicket ticket);
}
