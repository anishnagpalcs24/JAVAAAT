package com.traffic.vehicles;

public class Bus extends Vehicle {
    public Bus(String vehicleId, int speed) {
        super(vehicleId, speed, "Bus");
    }

    @Override
    public void checkTraffic(boolean canProceed) {
        setMoving(canProceed);

        printedMoving = false;
        printedStopped = false;

        if (!canProceed) {
            System.out.println("Bus " + vehicleId + " is stopping due to traffic signal.");
        }
    }
}
