package org.example;

import org.example.entities.*;
import org.example.enums.SpotType;
import org.example.enums.VehicleType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ParkingLotTest {

    private PricingStrategy pricing;

    @BeforeEach
    void setUp() {
        pricing = new HourlyPricing(Map.of(
                VehicleType.MOTORCYCLE, 2.0,
                VehicleType.CAR, 5.0,
                VehicleType.TRUCK, 10.0
        ));
    }

    private ParkingLot lotWithSpots(ParkingSpot... spots) {
        ParkingFloor floor = new ParkingFloor("F1", List.of(spots));
        return new ParkingLot(List.of(floor), pricing);
    }

    @Test
    void enterReturnsTicketWhenSpotAvailable() {
        ParkingLot lot = lotWithSpots(new ParkingSpot("S1", SpotType.MEDIUM));
        ParkingTicket ticket = lot.enter(new Car("CAR-001"));
        assertNotNull(ticket);
        assertNotNull(ticket.getTicketId());
    }

    @Test
    void enterAssignsSpotToVehicle() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.MEDIUM);
        ParkingLot lot = lotWithSpots(spot);
        lot.enter(new Car("CAR-001"));
        assertFalse(spot.isAvailable());
    }

    @Test
    void enterThrowsWhenParkingLotFull() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.MEDIUM);
        spot.assign(new Car("CAR-000")); // pre-occupy it
        ParkingLot lot = lotWithSpots(spot);

        assertThrows(RuntimeException.class, () -> lot.enter(new Car("CAR-001")));
    }

    @Test
    void enterThrowsWhenNoCompatibleSpot() {
        ParkingLot lot = lotWithSpots(new ParkingSpot("S1", SpotType.SMALL));
        assertThrows(RuntimeException.class, () -> lot.enter(new Truck("TRUCK-001")));
    }

    @Test
    void ticketIdsAreUnique() {
        ParkingLot lot = lotWithSpots(
                new ParkingSpot("S1", SpotType.MEDIUM),
                new ParkingSpot("S2", SpotType.MEDIUM)
        );
        ParkingTicket t1 = lot.enter(new Car("CAR-001"));
        ParkingTicket t2 = lot.enter(new Car("CAR-002"));
        assertNotEquals(t1.getTicketId(), t2.getTicketId());
    }

    @Test
    void exitReturnsFeeGreaterThanZero() {
        ParkingLot lot = lotWithSpots(new ParkingSpot("S1", SpotType.MEDIUM));
        ParkingTicket ticket = lot.enter(new Car("CAR-001"));
        double fee = lot.exit(ticket);
        assertTrue(fee > 0);
    }

    @Test
    void exitCalculatesExactFeeForTwoHours() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.MEDIUM);
        ParkingFloor floor = new ParkingFloor("F1", List.of(spot));
        ParkingLot lot = new ParkingLot(List.of(floor), pricing);

        LocalDateTime entry = LocalDateTime.now();
        ParkingTicket ticket = new ParkingTicket("T-1", new Car("CAR-001"), spot, entry);
        spot.assign(new Car("CAR-001"));

        ticket.setExitTime(entry.plusHours(2));
        double fee = ticket.calculateFee(pricing);

        assertEquals(10.0, fee); // 2 hours * $5/hr for CAR
    }

    @Test
    void exitReleasesSpot() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.MEDIUM);
        ParkingLot lot = lotWithSpots(spot);
        ParkingTicket ticket = lot.enter(new Car("CAR-001"));
        assertFalse(spot.isAvailable());
        lot.exit(ticket);
        assertTrue(spot.isAvailable());
    }

    @Test
    void isFullReturnsFalseWhenSpotAvailable() {
        ParkingLot lot = lotWithSpots(new ParkingSpot("S1", SpotType.MEDIUM));
        assertFalse(lot.isFull());
    }

    @Test
    void isFullReturnsTrueWhenAllSpotsOccupied() {
        ParkingSpot spot = new ParkingSpot("S1", SpotType.MEDIUM);
        ParkingLot lot = lotWithSpots(spot);
        lot.enter(new Car("CAR-001"));
        assertTrue(lot.isFull());
    }

    @Test
    void multipleFloorsSearchedInOrder() {
        ParkingSpot floor1Spot = new ParkingSpot("F1-S1", SpotType.MEDIUM);
        ParkingSpot floor2Spot = new ParkingSpot("F2-S1", SpotType.MEDIUM);
        ParkingFloor floor1 = new ParkingFloor("F1", List.of(floor1Spot));
        ParkingFloor floor2 = new ParkingFloor("F2", List.of(floor2Spot));
        ParkingLot lot = new ParkingLot(List.of(floor1, floor2), pricing);

        ParkingTicket ticket = lot.enter(new Car("CAR-001"));
        assertEquals("F1-S1", ticket.getParkingSpot().getId());
    }
}