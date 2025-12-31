package com.traffic.interfaces;

public interface VehicleBehavior {
    /** Defines the movement logic for a vehicle. */
    void move();

    /** Action taken when a vehicle stops. */
    void stop();

    /** Reports the current status of the vehicle. */
    String getStatus();
}
