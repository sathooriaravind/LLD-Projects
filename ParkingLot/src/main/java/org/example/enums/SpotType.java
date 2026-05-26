package org.example.enums;

/**
 * Enum representing the physical size categories of parking spots.
 *
 * <p>Size values are compared against {@link org.example.enums.VehicleType}
 * sizes to determine compatibility. A spot can accommodate any vehicle
 * whose size is less than or equal to the spot's size.</p>
 *
 * <pre>
 *   SMALL  (1) → MOTORCYCLE only
 *   MEDIUM (2) → MOTORCYCLE, CAR
 *   LARGE  (3) → MOTORCYCLE, CAR, TRUCK
 * </pre>
 */
public enum SpotType {

    SMALL(1),
    MEDIUM(2),
    LARGE(3);

    private final int size;

    SpotType(int size){
        this.size = size;
    }

    public int getSize() {
        return size;
    }

}
