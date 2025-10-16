package com.smarthome.subsystems;

/**
 * Subsystem for climate control
 * Handles temperature regulation
 */
public class ClimateControlSystem {
    private double currentTemperature = 22.0;
    private boolean acRunning = false;
    private boolean heaterRunning = false;

    public void setTemperature(double temperature) {
        this.currentTemperature = temperature;
        System.out.println(" Temperature set to " + temperature + "°C");

        if (temperature > 25) {
            activateCooling();
        } else if (temperature < 18) {
            activateHeating();
        } else {
            maintainComfortZone();
        }
    }

    private void activateCooling() {
        acRunning = true;
        heaterRunning = false;
        System.out.println(" AC activated for cooling");
    }

    private void activateHeating() {
        heaterRunning = true;
        acRunning = false;
        System.out.println(" Heater activated for warming");
    }

    private void maintainComfortZone() {
        acRunning = false;
        heaterRunning = false;
        System.out.println(" Maintaining comfort zone - no HVAC active");
    }

    // Getters for state checking
    public double getCurrentTemperature() {
        return currentTemperature;
    }

    public boolean isAcRunning() {
        return acRunning;
    }

    public boolean isHeaterRunning() {
        return heaterRunning;
    }
}