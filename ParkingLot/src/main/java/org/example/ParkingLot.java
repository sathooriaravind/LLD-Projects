package org.example;

import org.example.entities.ParkingFloor;
import org.example.entities.ParkingSpot;
import org.example.entities.ParkingTicket;
import org.example.entities.Vehicle;
import org.example.enums.VehicleType;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Central coordinator for the parking lot system.
 *
 * <p>Manages entry and exit of vehicles across multiple {@link ParkingFloor}s.
 * Uses a {@link PricingStrategy} to calculate fees on exit.</p>
 *
 * <p>Thread safety: entry is guarded by a {@link ReentrantLock} to prevent
 * double-assignment of the same spot under concurrent access. Active tickets
 * are stored in a {@link ConcurrentHashMap}. Spot assign/release operations
 * are individually synchronized on {@link ParkingSpot}.</p>
 */
public class ParkingLot {

    private final List<ParkingFloor> parkingFloors;
    private final PricingStrategy pricingStrategy;
    private final Map<String, ParkingTicket> activeTickets;
    private final AtomicInteger ticketCounter;
    private final ReentrantLock entryLock;

    /**
     * @param parkingFloors    list of floors in the lot, searched top-to-bottom on entry
     * @param pricingStrategy  strategy used to calculate exit fees
     */
    public ParkingLot(List<ParkingFloor> parkingFloors, PricingStrategy pricingStrategy) {
        this.parkingFloors = parkingFloors;
        this.pricingStrategy = pricingStrategy;
        this.activeTickets = new ConcurrentHashMap<>();
        this.ticketCounter = new AtomicInteger(0);
        this.entryLock = new ReentrantLock();
    }

    /**
     * Parks a vehicle in the first available compatible spot across all floors.
     *
     * @param vehicle the vehicle entering the lot
     * @return a {@link ParkingTicket} with entry time and assigned spot
     * @throws RuntimeException if no compatible spot is available
     */
    public ParkingTicket enter(Vehicle vehicle) {
        entryLock.lock();
        try {
            for (ParkingFloor parkingFloor : parkingFloors) {
                ParkingSpot spot = parkingFloor.findAvailableSpot(vehicle.getType());
                if (spot != null && spot.assign(vehicle)) {
                    String ticketId = "T-" + ticketCounter.incrementAndGet();
                    ParkingTicket ticket = new ParkingTicket(ticketId, vehicle, spot, LocalDateTime.now());
                    activeTickets.put(ticketId, ticket);
                    return ticket;
                }
            }
            throw new RuntimeException("Parking lot is full for: " + vehicle.getType());
        } finally {
            entryLock.unlock();
        }
    }

    /**
     * Processes a vehicle's exit: records exit time, calculates fee,
     * releases the spot, and removes the ticket from active records.
     *
     * @param parkingTicket the ticket issued on entry
     * @return the fee owed in dollars
     */
    public double exit(ParkingTicket parkingTicket){
        parkingTicket.setExitTime(LocalDateTime.now());
        double fee = parkingTicket.calculateFee(pricingStrategy);
        parkingTicket.getParkingSpot().release();
        activeTickets.remove(parkingTicket.getTicketId());
        return fee;
    }

    /**
     * Returns {@code true} if every spot across all floors is occupied.
     *
     * <p>Note: a {@code false} result does not guarantee a spot exists for
     * a specific vehicle type — only that at least one spot is physically free.</p>
     */
    public boolean isFull() {
        for (ParkingFloor floor : parkingFloors)
            for (ParkingSpot parkingSpot : floor.getParkingSpots())
                if (parkingSpot.isAvailable()) return false;
        return true;
    }

}
