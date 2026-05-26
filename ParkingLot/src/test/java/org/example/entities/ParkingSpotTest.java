package org.example.entities;

import org.example.enums.SpotType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ParkingSpotTest {

    private Car car;
    private MotorCycle motorcycle;
    private Truck truck;

    @BeforeEach
    void setUp() {
        car = new Car("CAR-001");
        motorcycle = new MotorCycle("MOTO-001");
        truck = new Truck("TRUCK-001");
    }

    @Test
    void newSpotIsAvailable() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.MEDIUM);
        assertTrue(spot.isAvailable());
    }

    @Test
    void motorcycleFitsInSmallSpot() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.SMALL);
        assertTrue(spot.canFit(motorcycle));
    }

    @Test
    void carDoesNotFitInSmallSpot() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.SMALL);
        assertFalse(spot.canFit(car));
    }

    @Test
    void carFitsInMediumSpot() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.MEDIUM);
        assertTrue(spot.canFit(car));
    }

    @Test
    void truckDoesNotFitInMediumSpot() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.MEDIUM);
        assertFalse(spot.canFit(truck));
    }

    @Test
    void truckFitsInLargeSpot() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.LARGE);
        assertTrue(spot.canFit(truck));
    }

    @Test
    void assignMakesSpotUnavailable() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.MEDIUM);
        assertTrue(spot.assign(car));
        assertFalse(spot.isAvailable());
    }

    @Test
    void assignReturnsFalseWhenSpotTooSmall() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.SMALL);
        assertFalse(spot.assign(car));
        assertTrue(spot.isAvailable()); // spot stays available
    }

    @Test
    void assignReturnsFalseWhenAlreadyOccupied() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.MEDIUM);
        spot.assign(car);
        assertFalse(spot.assign(new Car("CAR-002")));
    }

    @Test
    void releaseMakesSpotAvailableAgain() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.MEDIUM);
        spot.assign(car);
        spot.release();
        assertTrue(spot.isAvailable());
    }

    @Test
    void spotCanBeReusedAfterRelease() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.MEDIUM);
        spot.assign(car);
        spot.release();
        assertTrue(spot.assign(new Car("CAR-002")));
    }
}