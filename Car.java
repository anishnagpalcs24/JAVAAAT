package com.traffic.vehicles;

public class Car extends Vehicle {
    public Car(String vehicleId, int speed) {
        super(vehicleId, speed, "Car");
    }

    @Override
    public void checkTraffic(boolean canProceed) {
        setMoving(canProceed);

        printedMoving = false;
        printedStopped = false;

        if (!canProceed) {
            System.out.println("Car " + vehicleId + " stopped for a red light.");
        }
    }
}
