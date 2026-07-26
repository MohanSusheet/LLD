package com.SmartParkingLot.entities;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

public class ParkingTicket
{
    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private final LocalDateTime entryTimeStamp;
    private LocalDateTime exitTimeStamp;

    public ParkingTicket(Vehicle vehicle, ParkingSpot parkingSpot) {
        this.ticketId = UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTimeStamp = LocalDateTime.now();
    }

    public String getTicketId() {
        return ticketId;
    }

    public LocalDateTime getExitTimeStamp() {
        return exitTimeStamp;
    }

    public LocalDateTime getEntryTimeStamp() {
        return entryTimeStamp;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setExitTimeStamp()
    {
        this.exitTimeStamp = LocalDateTime.now();
    }

}
