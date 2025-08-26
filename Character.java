package org.example;

// Base class Character with attributes name and healthPoints.
public class Character {
    String name;
    int healthPoints;

    // Constructor for attributes.
    public Character(String name, int healthPoints) {
        this.name = name;
        this.healthPoints = healthPoints;
    }

    // Common methods attack and defend for characters’ actions.
    public void attack() {
    }

    public void defend() {
    }
}