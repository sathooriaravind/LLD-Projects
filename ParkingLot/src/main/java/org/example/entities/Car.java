package org.example.entities;

import org.example.enums.VehicleType;

public class Car extends Vehicle{

    public Car(String licensePlate) {
        super(licensePlate, VehicleType.CAR );
    }
}
