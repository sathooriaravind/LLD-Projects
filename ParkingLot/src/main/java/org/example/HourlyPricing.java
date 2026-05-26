package org.example;
import org.example.enums.VehicleType;

import java.util.Map;
import java.util.*;

/**
 * Hourly pricing strategy for parking fee calculation.
 *
 * <p>Charges a per-vehicle-type hourly rate. Partial hours are rounded up
 * to the next full hour. A minimum of 1 hour is always charged.</p>
 *
 * <p>Example rates: MOTORCYCLE=$2/hr, CAR=$5/hr, TRUCK=$10/hr</p>
 */
public class HourlyPricing implements PricingStrategy {

    private final Map<VehicleType, Double> hourlyRates;

    /**
     * @param hourlyRates map of vehicle type to hourly rate in dollars
     */
    public HourlyPricing(Map<VehicleType, Double> hourlyRates) {
        this.hourlyRates = hourlyRates;
    }

    /**
     * Calculates fee by ceiling the duration to the nearest hour.
     * Falls back to $5.0/hr if the vehicle type is not in the rate map.
     */
    @Override
    public double calculateFee(long durationMinutes, VehicleType vehicleType) {
        double hours = Math.ceil(durationMinutes / 60.0);
        if (hours < 1) hours = 1;
        return hours * hourlyRates.getOrDefault(vehicleType, 5.0);
    }
}

