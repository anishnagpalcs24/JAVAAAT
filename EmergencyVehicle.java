package com.traffic.emergency;

import com.traffic.vehicles.Vehicle;
import com.traffic.interfaces.TrafficControl.LightState;
import com.traffic.intersections.TrafficLightController;

public class EmergencyVehicle extends Vehicle {
    private final TrafficLightController controller;

    public EmergencyVehicle(String vehicleId, int speed, TrafficLightController controller) {
        super(vehicleId, speed, "Emergency");
        this.controller = controller;
    }

    @Override
    public void run() {
        System.out.println("\n!!! EMERGENCY VEHICLE " + vehicleId + " APPROACHING. ACTIVATING PRIORITY !!!");
        
        controller.setLightState("Main", LightState.EMERGENCY_PRIORITY);

        try {
            Thread.sleep(2000);
            move();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("!!! EMERGENCY VEHICLE " + vehicleId + " PASSED. RESETTING LIGHTS !!!\n");
    }

    @Override
    public void checkTraffic(boolean canProceed) {
        setMoving(true); // Emergency vehicles always move
        printedMoving = false;
        printedStopped = false;
    }
}
