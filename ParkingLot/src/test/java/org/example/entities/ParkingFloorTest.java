package org.example.entities;

import org.example.enums.SpotType;
import org.example.enums.VehicleType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ParkingFloorTest {

    @Test
    void findsAvailableSpotForCar() {
        ParkingFloor floor = new ParkingFloor("F1", List.of(
                new ParkingSpot("S1", SpotType.MEDIUM)
        ));
        ParkingSpot spot = floor.findAvailableSpot(VehicleType.CAR);
        assertNotNull(spot);
    }

    @Test
    void returnsNullWhenNoSuitableSpot() {
        ParkingFloor floor = new ParkingFloor("F1", List.of(
                new ParkingSpot("S1", SpotType.SMALL)
        ));
        ParkingSpot spot = floor.findAvailableSpot(VehicleType.TRUCK);
        assertNull(spot);
    }

    @Test
    void returnsNullWhenAllSpotsOccupied() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.MEDIUM);
        spot.assign(new Car("CAR-001"));

        ParkingFloor floor = new ParkingFloor("F1", List.of(spot));
        assertNull(floor.findAvailableSpot(VehicleType.CAR));
    }

    @Test
    void motorcycleFitsInLargerSpotWhenSmallUnavailable() {
        ParkingSpot small = new ParkingSpot("S1", SpotType.SMALL);
        small.assign(new MotorCycle("MOTO-001"));
        ParkingSpot medium = new ParkingSpot("S2", SpotType.MEDIUM);

        ParkingFloor floor = new ParkingFloor("F1", List.of(small, medium));
        ParkingSpot found = floor.findAvailableSpot(VehicleType.MOTORCYCLE);

        assertNotNull(found);
        assertEquals("S2", found.getId());
    }

    @Test
    void returnsFirstAvailableMatchingSpot() {
        ParkingSpot s1 = new ParkingSpot("S1", SpotType.MEDIUM);
        ParkingSpot s2 = new ParkingSpot("S2", SpotType.MEDIUM);
        ParkingFloor floor = new ParkingFloor("F1", List.of(s1, s2));

        ParkingSpot found = floor.findAvailableSpot(VehicleType.CAR);
        assertEquals("S1", found.getId());
    }
}