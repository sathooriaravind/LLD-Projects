package org.example.entities;

import org.example.enums.VehicleType;

/**
 * Base class for all vehicles in the parking lot system.
 *
 * <p>Each vehicle has a license plate and a {@link VehicleType} that
 * determines which spots it can occupy based on size compatibility.</p>
 *
 * <p>Concrete subclasses: {@link Car}, {@link MotorCycle}, {@link Truck}</p>
 */
public abstract class Vehicle {
    private final String licensePlate;
    private final VehicleType type;

    /**
     * @param licensePlate the vehicle's license plate number
     * @param type         the vehicle type (determines size for spot matching)
     */
    public Vehicle(String licensePlate, VehicleType type) {
        this.licensePlate = licensePlate;
        this.type = type;
    }

    public String getLicensePlate() { return licensePlate; }
    public VehicleType getType() { return type; }
}
