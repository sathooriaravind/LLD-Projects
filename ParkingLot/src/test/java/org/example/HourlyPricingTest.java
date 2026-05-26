package org.example;

import org.example.enums.VehicleType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HourlyPricingTest {

    private HourlyPricing pricing;

    @BeforeEach
    void setUp() {
        pricing = new HourlyPricing(Map.of(
                VehicleType.MOTORCYCLE, 2.0,
                VehicleType.CAR, 5.0,
                VehicleType.TRUCK, 10.0
        ));
    }

    @Test
    void lessThanOneHourChargesMinimumOneHour() {
        double fee = pricing.calculateFee(30, VehicleType.CAR);
        assertEquals(5.0, fee);
    }

    @Test
    void exactOneHourChargesOneHour() {
        double fee = pricing.calculateFee(60, VehicleType.CAR);
        assertEquals(5.0, fee);
    }

    @Test
    void partialHourIsCeiledToNextHour() {
        double fee = pricing.calculateFee(61, VehicleType.CAR);
        assertEquals(10.0, fee);
    }

    @Test
    void zeroMinutesChargesMinimumOneHour() {
        double fee = pricing.calculateFee(0, VehicleType.CAR);
        assertEquals(5.0, fee);
    }

    @Test
    void motorcycleUsesCorrectRate() {
        double fee = pricing.calculateFee(60, VehicleType.MOTORCYCLE);
        assertEquals(2.0, fee);
    }

    @Test
    void truckUsesCorrectRate() {
        double fee = pricing.calculateFee(120, VehicleType.TRUCK);
        assertEquals(20.0, fee);
    }

    @Test
    void unknownVehicleTypeUsesDefaultRate() {
        HourlyPricing emptyRates = new HourlyPricing(Map.of());
        double fee = emptyRates.calculateFee(60, VehicleType.CAR);
        assertEquals(5.0, fee); // default is 5.0
    }
}