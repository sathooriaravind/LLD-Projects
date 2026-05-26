package org.example;

import org.example.enums.VehicleType;

/**
 * Strategy interface for calculating parking fees.
 *
 * <p>Implement this interface to define different pricing models
 * (e.g., hourly, daily, flat-rate). The implementation is injected
 * into {@link ParkingLot} at construction time.</p>
 */
public interface PricingStrategy {

    /**
     * Calculates the parking fee based on duration and vehicle type.
     *
     * @param durationMinutes total time parked in minutes
     * @param vehicleType     the type of vehicle being charged
     * @return the fee amount in dollars
     */
    double calculateFee(long durationMinutes, VehicleType vehicleType);
}
