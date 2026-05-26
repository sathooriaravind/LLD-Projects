package org.example.entities;

import org.example.enums.VehicleType;

import java.util.List;

/**
 * Represents a single floor in the parking lot.
 *
 * <p>Each floor holds a list of {@link ParkingSpot}s. Spot selection
 * is based on size compatibility: a spot is eligible if its size is
 * greater than or equal to the vehicle's size (e.g., a motorcycle
 * can park in a large spot if no small spot is free).</p>
 */
public class ParkingFloor {

    private final String floorId;
    private final List<ParkingSpot> parkingSpots;

    /**
     * @param floorId      unique identifier for this floor (e.g., "Floor-1")
     * @param parkingSpots list of spots on this floor
     */
    public ParkingFloor(String floorId, List<ParkingSpot> parkingSpots) {
        this.floorId = floorId;
        this.parkingSpots = parkingSpots;
    }

    /**
     * Finds the first available spot that can fit the given vehicle type.
     *
     * @param type the vehicle type to accommodate
     * @return the first compatible available spot, or {@code null} if none exists
     */
    public ParkingSpot findAvailableSpot(VehicleType type) {
        for (ParkingSpot parkingSpot : parkingSpots)
            if (parkingSpot.isAvailable() && parkingSpot.getSpotType().getSize() >= type.getSize())
                return parkingSpot;
        return null;
    }

    public List<ParkingSpot> getParkingSpots() { return parkingSpots; }
}
