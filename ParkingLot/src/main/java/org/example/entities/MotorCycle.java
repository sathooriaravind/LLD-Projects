package org.example.entities;

import org.example.enums.VehicleType;

public class MotorCycle extends Vehicle{

    public MotorCycle(String licensePlate) {
        super(licensePlate, VehicleType.MOTORCYCLE);
    }
}
