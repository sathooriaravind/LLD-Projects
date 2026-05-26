package org.example;

import org.example.entities.*;
import org.example.enums.SpotType;
import org.example.enums.VehicleType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("========== PARKING LOT ==========");

        List<ParkingSpot> floor1Spots = new ArrayList<>();
        floor1Spots.add(new ParkingSpot("F1-S1", SpotType.SMALL));
        floor1Spots.add(new ParkingSpot("F1-S2", SpotType.SMALL));
        floor1Spots.add(new ParkingSpot("F1-M1", SpotType.MEDIUM));
        floor1Spots.add(new ParkingSpot("F1-M2", SpotType.MEDIUM));
        floor1Spots.add(new ParkingSpot("F1-L1", SpotType.LARGE));

        ParkingFloor floor1 = new ParkingFloor("Floor-1", floor1Spots);

        Map<VehicleType, Double> rates = new HashMap<>();
        rates.put(VehicleType.MOTORCYCLE, 2.0);
        rates.put(VehicleType.CAR, 5.0);
        rates.put(VehicleType.TRUCK, 10.0);
        PricingStrategy pricing = new HourlyPricing(rates);

        List<ParkingFloor> floors = new ArrayList<>();
        floors.add(floor1);
        ParkingLot lot = new ParkingLot(floors, pricing);

        Vehicle car = new Car("ABC-123");
        Vehicle motorcycle = new MotorCycle("MOTO-1");
        Vehicle truck = new Truck("TRUCK-1");

        ParkingTicket t1 = lot.enter(car);
        System.out.println("Car parked at spot: " + t1.getParkingSpot().getId());

        ParkingTicket t2 = lot.enter(motorcycle);
        System.out.println("Motorcycle parked at spot: " + t2.getParkingSpot().getId());

        ParkingTicket t3 = lot.enter(truck);
        System.out.println("Truck parked at spot: " + t3.getParkingSpot().getId());

        System.out.println("\nLot full? " + lot.isFull());

        double fee = lot.exit(t1);
        System.out.println("\nCar exit fee: $" + String.format("%.2f", fee));
        System.out.println("Lot full after exit? " + lot.isFull());
    }
}
