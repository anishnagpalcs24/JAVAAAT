package com.traffic.interfaces;

public interface TrafficControl {
    /** Sets the state of a traffic light. */
    void setLightState(String intersectionId, LightState state);

    /** Checks if a vehicle is allowed to proceed. */
    boolean canProceed(String vehicleType, LightState currentLight);

    enum LightState {
        RED, YELLOW, GREEN, EMERGENCY_PRIORITY
    }
}
