package org.example;

import java.util.Random;

public class Warrior extends Character {
    Random random = new Random();

    int physicalDamage;
    String armor;
    String weapon;
    int magicDamage;
    int criticalHit = 50;
    int damageTaken;

    int damageDealt = random.nextInt(250);

    int chooseEnemy = random.nextInt(2);
    String enemy1 = "Beelzebub";
    String enemy2 = "Raven";  // changed from "Juventus"

    // Constructor for attributes.
    public Warrior(String name, int healthPoints, String armor, String weapon, int physicalDamage, int magicDamage, int criticalHit) {
        super(name, healthPoints);
        this.physicalDamage = physicalDamage;
        this.armor = armor;
        this.weapon = weapon;
        this.magicDamage = magicDamage;
    }

    public void attack() {
        System.out.println(name + " is equipped with: " + weapon);
        System.out.println("Initial health points of " + name + ": " + healthPoints);
        String target;
        if (chooseEnemy == 0) {
            target = enemy1;
        } else {
            target = enemy2;
        }
        System.out.println(name + " attacks!");
        System.out.println(name + " dealt " + damageDealt + " damage to " + target);
        if (damageDealt > 150) {
            damageDealt += criticalHit;
            System.out.println(name + " landed a critical hit! So the total damage dealt is: " + damageDealt);
        } else {
            return;
        }
        if (damageDealt >= 200) {
            System.out.println(name + " has defeated the opponent!");
        } else {
            return;
        }
    }

    public void defend() {
        System.out.print(name + " has suffered a magical attack! ");
        damageTaken = random.nextInt(300);
        System.out.println(name + " has taken " + damageTaken + " damage!");
        if (damageTaken > healthPoints) {
            System.out.println(name + " has suffered a heavy blow and faints. \n");
            healthPoints = 0;
        } else {
            healthPoints -= damageTaken;
            System.out.println(name + " now has " + healthPoints + " health points left.");
            if (healthPoints <= 60) {
                System.out.println(name + " has suffered a heavy blow and must retreat. \n");
            } else {
                System.out.println(name + " withstands the damage and escapes. He has " + healthPoints + " health points left.");
                System.out.print(name + " grits his teeth and heals himself, ");
                healthPoints += 15;
                System.out.println("The health points left for " + name + ": " + healthPoints + "\n");
            }
        }
    }
}