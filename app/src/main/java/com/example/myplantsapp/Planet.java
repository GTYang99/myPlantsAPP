package com.example.myplantsapp;

import android.media.Image;

// This class is acting as Model Class for our ListView
public class Planet {

    // Attributes
    private String planetName;
    private String moonNumber;
    private int planetImage;

    // Constructor
    public Planet(String planetName, String moonNumber, int planetImage) {
        this.planetName = planetName;
        this.moonNumber = moonNumber;
        this.planetImage = planetImage;
    }

    // Getter and Setter
    // ⌘ + N to generate getter and setter
    public String getPlanetName() {
        return planetName;
    }

    public void setPlanetName(String planetName) {
        this.planetName = planetName;
    }

    public String getMoonNumber() {
        return moonNumber;
    }

    public void setMoonNumber(String moonNumber) {
        this.moonNumber = moonNumber;
    }

    public int getPlanetImage() {
        return planetImage;
    }

    public void setPlanetImage(int planetImage) {
        this.planetImage = planetImage;
    }
}
