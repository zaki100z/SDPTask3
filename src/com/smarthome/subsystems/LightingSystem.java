package com.smarthome.subsystems;

/**
 * Subsystem for lighting control
 * Demonstrates single responsibility principle
 */
public class LightingSystem {
    private boolean mainLightsOn = false;
    private boolean ambientLightsOn = false;
    private int brightnessLevel = 0;

    public void turnOnMainLights() {
        mainLightsOn = true;
        System.out.println(" Main lights turned ON");
    }

    public void turnOffMainLights() {
        mainLightsOn = false;
        System.out.println(" Main lights turned OFF");
    }

    public void setAmbientLighting(int brightness) {
        ambientLightsOn = brightness > 0;
        brightnessLevel = brightness;
        System.out.println(" Ambient lighting set to " + brightness + "%");
    }

    public void activateNightMode() {
        turnOffMainLights();
        setAmbientLighting(10);
        System.out.println(" Night mode activated");
    }

    // Getters for state checking
    public boolean isMainLightsOn() {
        return mainLightsOn;
    }

    public int getBrightnessLevel() {
        return brightnessLevel;
    }
}