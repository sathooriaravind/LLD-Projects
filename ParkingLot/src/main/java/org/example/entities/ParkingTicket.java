package org.example.entities;

import org.example.PricingStrategy;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Issued to a vehicle upon entry. Records the assigned spot, entry time,
 * and is used to calculate the fee on exit.
 *
 * <p>{@code entryTime} is passed in (not captured internally) to keep
 * the class testable with controlled time values.</p>
 */
public class ParkingTicket {

    private final String ticketId;
    private final Vehicle vehicle;
    private final ParkingSpot parkingSpot;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;

    /**
     * @param ticketId    unique ticket identifier (e.g., "T-1")
     * @param vehicle     the vehicle that entered
     * @param parkingSpot the spot assigned to this vehicle
     * @param entryTime   the time the vehicle entered the lot
     */
    public ParkingTicket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot, LocalDateTime entryTime) {
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = entryTime;
    }

    /**
     * Calculates the parking fee using the given strategy.
     * If exit time was not set explicitly, defaults to the current time.
     *
     * @param strategy the pricing strategy to apply
     * @return the fee in dollars
     */
    public double calculateFee(PricingStrategy strategy){
        if(exitTime == null ) exitTime = LocalDateTime.now();
        long minutes = Duration.between(entryTime, exitTime).toMinutes();
        return strategy.calculateFee(minutes, vehicle.getType());
    }

    public void setExitTime(LocalDateTime t) { this.exitTime = t; }
    public String getTicketId() { return ticketId; }
    public ParkingSpot getParkingSpot() { return parkingSpot; }

}
