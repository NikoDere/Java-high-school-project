package org.example;

import java.util.Random;

// Subclass Mage that extends the base class Character.
public class Mage extends Character {

    Random random = new Random();
    int physicalDamage;
    int magicDamage;
    String armor;
    String weapon;
    int criticalHit = 25;
    int damageDealt;
    int damageTaken;
    int chooseEnemy = random.nextInt(2);
    String enemy1 = "Cloud";
    String enemy2 = "Raven";  // changed from "Juventus"

    // Constructor for attributes.
    public Mage(String name, int healthPoints, String armor, String weapon, int physicalDamage, int magicDamage, int criticalHit) {
        super(name, healthPoints);
        this.physicalDamage = physicalDamage;
        this.armor = armor;
        this.weapon = weapon;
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
        if (damageDealt > 150) {
            System.out.println(name + " casts a spell and deals " + damageDealt + " magic damage to " + target + "!");
            damageDealt = damageDealt + criticalHit;
            System.out.println(name + " landed a critical hit! So the total damage dealt is: " + damageDealt);
        } else {
            return;
        }
        if (damageDealt >= 250) {
            System.out.println(name + " has defeated the opponent!");
        } else {
            return;
        }
    }

    public void defend() {
        System.out.print(name + " has suffered a physical attack! ");
        damageTaken = random.nextInt(300);
        System.out.println(name + " has taken " + damageTaken + " damage!");

        if (damageTaken >= healthPoints) {
            System.out.println(name + " has lost all health points and has been defeated.\n");
            healthPoints = 0;
        } else {
            healthPoints -= damageTaken;
            System.out.println("Remaining health points: " + healthPoints);
            System.out.println(name + " flees and uses a healing potion!");
            healthPoints += 30;
            System.out.println("Now " + name + " has " + healthPoints + " health points.\n");
        }
    }
}