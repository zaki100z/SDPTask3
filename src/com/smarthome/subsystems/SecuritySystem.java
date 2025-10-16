package com.smarthome.subsystems;

/**
 * Subsystem for security management
 * Handles alarms, cameras, and door locks
 */
public class SecuritySystem {
    private boolean alarmArmed = false;
    private boolean camerasRecording = false;
    private boolean doorsLocked = false;

    public void armAlarmSystem() {
        alarmArmed = true;
        camerasRecording = true;
        System.out.println("Security system ARMED - cameras recording");
    }

    public void disarmAlarmSystem() {
        alarmArmed = false;
        camerasRecording = false;
        System.out.println(" Security system DISARMED");
    }

    public void lockAllDoors() {
        doorsLocked = true;
        System.out.println(" All doors LOCKED");
    }

    public void unlockAllDoors() {
        doorsLocked = false;
        System.out.println(" All doors UNLOCKED");
    }

    // Getters for state checking
    public boolean isAlarmArmed() {
        return alarmArmed;
    }

    public boolean isCamerasRecording() {
        return camerasRecording;
    }

    public boolean isDoorsLocked() {
        return doorsLocked;
    }
}