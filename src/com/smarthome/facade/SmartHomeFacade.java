package com.smarthome.facade;

import com.smarthome.subsystems.*;

/**
 * SmartHomeFacade - Provides a simplified interface to complex smart home subsystems
 * Demonstrates Facade Pattern by hiding subsystem complexity from clients
 * Follows Clean Code principles with meaningful method names
 */
public class SmartHomeFacade {
    // Composition of all subsystem components
    private final LightingSystem lighting;
    private final ClimateControlSystem climate;
    private final SecuritySystem security;
    private final EntertainmentSystem entertainment;

    // Constructor receiving all subsystem components
    public SmartHomeFacade(LightingSystem lighting,
                           ClimateControlSystem climate,
                           SecuritySystem security,
                           EntertainmentSystem entertainment) {
        this.lighting = lighting;
        this.climate = climate;
        this.security = security;
        this.entertainment = entertainment;
    }

    /**
     * Simplified method for leaving home - orchestrates multiple subsystems
     * Demonstrates high-level abstraction
     */
    public void leaveHome() {
        System.out.println("\n=== LEAVING HOME MODE ===");
        lighting.turnOffMainLights();
        climate.setTemperature(18.0); // Energy saving mode
        security.armAlarmSystem();
        security.lockAllDoors();
        entertainment.turnOffTV();
        System.out.println(" Home secured and in energy saving mode\n");
    }

    /**
     * Simplified method for returning home - orchestrates multiple subsystems
     */
    public void returnHome() {
        System.out.println("\n===  WELCOME HOME MODE ===");
        security.disarmAlarmSystem();
        security.unlockAllDoors();
        lighting.turnOnMainLights();
        climate.setTemperature(22.0); // Comfort temperature
        System.out.println(" Home ready and comfortable\n");
    }

    /**
     * Simplified method for movie night - coordinates entertainment and lighting
     */
    public void startMovieNight() {
        System.out.println("\n=== 🎬 MOVIE NIGHT MODE ===");
        lighting.setAmbientLighting(15);
        climate.setTemperature(21.0);
        entertainment.activateMovieMode();
        System.out.println(" Movie environment ready!\n");
    }

    /**
     * Simplified method for sleeping - prepares all systems for night
     */
    public void goodNightMode() {
        System.out.println("\n===  GOOD NIGHT MODE ===");
        lighting.activateNightMode();
        climate.setTemperature(20.0);
        security.armAlarmSystem();
        security.lockAllDoors();
        entertainment.turnOffTV();
        System.out.println("Good night! Home secured for sleep\n");
    }

    /**
     * Simplified method for waking up - gentle morning routine
     */
    public void goodMorningMode() {
        System.out.println("GOOD MORNING MODE ===");
        security.disarmAlarmSystem();
        lighting.setAmbientLighting(30);
        climate.setTemperature(21.0);
        System.out.println("Good morning! Home ready for the day\n");
    }

    /**
     * Method to demonstrate individual subsystem access (escape hatch)
     * Shows that facade doesn't prevent direct subsystem access
     */
    public void customLighting(int brightness) {
        lighting.setAmbientLighting(brightness);
        System.out.println("Custom lighting applied: " + brightness + "%");
    }
}