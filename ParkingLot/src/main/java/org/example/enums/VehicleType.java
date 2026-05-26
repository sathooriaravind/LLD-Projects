package org.example.enums;

/**
 * Enum representing the types of vehicles supported by the parking lot.
 *
 * <p>Each type has a numeric {@code size} value used to match against
 * {@link org.example.enums.SpotType} sizes. A vehicle can park in any spot
 * whose size is greater than or equal to the vehicle's size.</p>
 *
 * <pre>
 *   MOTORCYCLE (1) → fits in SMALL, MEDIUM, LARGE
 *   CAR        (2) → fits in MEDIUM, LARGE
 *   TRUCK      (3) → fits in LARGE only
 * </pre>
 */
public enum VehicleType {

    MOTORCYCLE(1),
    CAR(2),
    TRUCK(3);

    private final int size;

    VehicleType(int size) {
        this.size = size;
    }

    public int getSize() {
        return size;
    }

}
