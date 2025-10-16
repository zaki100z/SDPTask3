package com.smarthome.subsystems;

/**
 * Subsystem for entertainment control
 * Manages TV, sound system, and media
 */
public class EntertainmentSystem {
    private boolean tvOn = false;
    private boolean soundSystemOn = false;
    private String currentInput = "HDMI1";
    private int volumeLevel = 20;

    public void turnOnTV() {
        tvOn = true;
        System.out.println(" TV turned ON");
    }

    public void turnOffTV() {
        tvOn = false;
        System.out.println(" TV turned OFF");
    }

    public void activateMovieMode() {
        turnOnTV();
        soundSystemOn = true;
        volumeLevel = 40;
        currentInput = "HDMI1";
        System.out.println(" Movie mode activated - TV and sound system ready");
    }

    public void setVolume(int volume) {
        volumeLevel = volume;
        System.out.println(" Volume set to " + volume);
    }

    // Getters for state checking
    public boolean isTvOn() {
        return tvOn;
    }

    public boolean isSoundSystemOn() {
        return soundSystemOn;
    }

    public int getVolumeLevel() {
        return volumeLevel;
    }

    public String getCurrentInput() {
        return currentInput;
    }
}