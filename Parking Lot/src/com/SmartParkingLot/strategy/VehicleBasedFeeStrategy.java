package com.SmartParkingLot.strategy;

import com.SmartParkingLot.entities.ParkingTicket;

import java.time.Duration;
import java.time.LocalDateTime;

public class VehicleBasedFeeStrategy implements FeeStrategy
{

    @Override
    public double calculateFee(ParkingTicket ticket) {
        LocalDateTime entry = ticket.getEntryTimeStamp();
        LocalDateTime exit = ticket.getExitTimeStamp();

        long hours = Duration.between(entry, exit).toHours();

        if (hours == 0) {hours = 1;}

        double hourlyRate = switch (ticket.getVehicle().getSize()) {
            case SMALL -> 20;
            case MEDIUM -> 50;
            case LARGE -> 100;
        };

        return (hours * hourlyRate);
    }
}
