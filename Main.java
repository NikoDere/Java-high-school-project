package org.example;

// Each character has a name, initial health points, armor, a weapon, stats on physical damage, magic damage, and critical hit.
public class Main {
    public static void main(String[] args) {
        // The warrior has more health, high physical damage, and a medium critical hit bonus.
        Warrior warrior = new Warrior("Sora", 250, "Sora’s outfit", "Keyblade (Royal Key)", 100, 25, 50);

        // The mage has fewer health points, zero physical damage, high magic damage,
        // and a small additional bonus for critical hits.
        Mage mage = new Mage("Beelzebub", 150, "Magic robe", "Magic staff", 0, 100, 25);

        // The thief has the lowest health, slightly lower physical damage,
        // but a much stronger critical hit bonus. Critical hits are almost guaranteed!
        Thief thief = new Thief("Raven", 100, "Stealth robe", "Shadowfang Dagger", 75, 0, 200);

        // Call attack and defend methods for all characters.
        warrior.attack();
        warrior.defend();

        mage.attack();
        mage.defend();

        thief.attack();
        thief.defend();
    }
}