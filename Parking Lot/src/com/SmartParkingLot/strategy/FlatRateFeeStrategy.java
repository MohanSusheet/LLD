package com.SmartParkingLot.strategy;

import com.SmartParkingLot.entities.ParkingTicket;

import java.time.LocalDateTime;
import java.time.Duration;

public class FlatRateFeeStrategy implements FeeStrategy
{
    private static final int basePrice = 25;
    private static final int hourlyRate = 50;

    @Override
    public double calculateFee(ParkingTicket ticket)
    {
        LocalDateTime entry = ticket.getEntryTimeStamp();
        LocalDateTime exit = ticket.getExitTimeStamp();

        long hours = Duration.between(entry, exit).toHours();

        if (hours == 0) {hours = 1;}

        return basePrice + ((hours - 1)  * hourlyRate);
    }
}
