package org.example.entities;

import org.example.enums.SpotType;

/**
 * Represents a single parking spot with a fixed size and availability state.
 *
 * <p>A spot can only be assigned to a vehicle whose size is less than or
 * equal to the spot's size. {@code assign} and {@code release} are
 * {@code synchronized} to prevent race conditions under concurrent access.</p>
 */
public class ParkingSpot {

    private final String id;
    private final SpotType spotType;
    private Vehicle assignedVehicle;
    private boolean isAvailable;

    /**
     * Creates a new spot that is initially available.
     *
     * @param id       unique identifier for this spot (e.g., "F1-S1")
     * @param spotType size category of this spot
     */
    public ParkingSpot(String id, SpotType spotType) {
        this.id = id;
        this.spotType = spotType;
        this.isAvailable = true;
    }

    /**
     * Checks if the given vehicle can fit in this spot.
     * Returns {@code false} if the spot is already occupied.
     *
     * @param vehicle the vehicle to check
     * @return {@code true} if the spot is available and large enough
     */
    public boolean canFit(Vehicle vehicle){
        if(!isAvailable) return false;
        return vehicle.getType().getSize() <= spotType.getSize();
    }

    /**
     * Atomically assigns a vehicle to this spot if it fits.
     *
     * @param vehicle the vehicle to assign
     * @return {@code true} if assignment succeeded, {@code false} otherwise
     */
    public synchronized boolean assign(Vehicle vehicle) {
        if (!canFit(vehicle)) return false;
        this.assignedVehicle = vehicle;
        this.isAvailable = false;
        return true;
    }

    /**
     * Releases the spot, making it available for the next vehicle.
     */
    public synchronized void release() {
        this.assignedVehicle = null;
        this.isAvailable = true;
    }

    public String getId() { return id; }
    public SpotType getSpotType() { return spotType; }
    public boolean isAvailable() { return isAvailable; }

}
