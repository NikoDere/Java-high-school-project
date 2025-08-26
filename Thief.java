package org.example;

import java.util.Random;

// Subclass Thief that extends the base class Character.
public class Thief extends Character {
    Random random = new Random();

    String armor;
    String weapon;
    int physicalDamage;
    int criticalHit = 200;
    int magicDamage;
    int damageDealt;
    int damageTaken;
    int chooseEnemy = random.nextInt(2);
    String enemy1 = "Valdrick";   // new rival name
    String enemy2 = "Nyx";        // new rival name

    // Constructor for attributes.
    public Thief(String name, int healthPoints, String armor, String weapon, int physicalDamage, int magicDamage, int criticalHit) {
        super(name, healthPoints);
        this.armor = armor;
        this.weapon = weapon;
        this.physicalDamage = physicalDamage;
        this.magicDamage = magicDamage;
    }

    public void attack() {
        System.out.println(name + " is equipped with: " + weapon);
        damageDealt = random.nextInt(300);
        System.out.println("Initial health points of " + name + ": " + healthPoints);
        String target;
        if (chooseEnemy == 0) {
            target = enemy1;
        } else {
            target = enemy2;
        }
        System.out.println(name + " attacks stealthily " + target + " and deals " + damageDealt + " damage!");

        if (damageDealt >= 75) {
            System.out.print("He dealt a critical hit! ");
            damageDealt = damageDealt + criticalHit;
            System.out.println("So the total damage dealt will be: " + damageDealt);
        } else {
            return;
        }
        if (damageDealt >= 250) {
            System.out.println(name + " has defeated the enemy!");
        } else {
            return;
        }
    }

    public void defend() {
        System.out.println(name + " is hit.");
        damageTaken = random.nextInt(150);
        System.out.println(name + " has taken " + damageTaken + " damage!");
        if (damageTaken >= healthPoints) {
            System.out.println(name + " is dead.");
            healthPoints = 0;
        } else {
            healthPoints -= damageTaken;
            System.out.println(name + " remains with: " + healthPoints + " health points and quickly escapes!");
            System.out.println(name + " uses a healing potion!");
            healthPoints += 30;
            System.out.println("Now he has: " + healthPoints + " health points!");
        }
    }
}