package com.petbattle.pets;

import java.util.Objects;
import java.util.random.RandomGenerator;

/**
 * Abstract base class for all pets.
 * Demonstrates ABSTRACTION and ENCAPSULATION.
 */
public abstract class Pet {

    private final String name;
    private final PetType type;
    private final int maxHealth;
    private final int attackPower;
    private int currentHealth;
    protected final RandomGenerator random;

    protected Pet(String name, PetType type, int maxHealth, int attackPower) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Pet name cannot be null or empty");
        if (type == null)
            throw new IllegalArgumentException("Pet type cannot be null");
        if (maxHealth <= 0)
            throw new IllegalArgumentException("Max health must be positive");
        if (attackPower <= 0)
            throw new IllegalArgumentException("Attack power must be positive");

        this.name = name.trim();
        this.type = type;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.attackPower = attackPower;
        this.random = RandomGenerator.getDefault();
    }

    // Encapsulation: Controlled getters
    public String getName() { return name; }
    public PetType getType() { return type; }
    public int getMaxHealth() { return maxHealth; }
    public int getCurrentHealth() { return currentHealth; }
    public int getAttackPower() { return attackPower; }
    public boolean isAlive() { return currentHealth > 0; }

    public int getHealthPercentage() {
        return (int) ((double) currentHealth / maxHealth * 100);
    }

    public void takeDamage(int damage) {
        if (damage < 0) throw new IllegalArgumentException("Damage cannot be negative");
        currentHealth = Math.max(0, currentHealth - damage);
        System.out.printf("%s takes %d damage! Health: %d/%d%n", name, damage, currentHealth, maxHealth);
    }

    public void heal(int healAmount) {
        if (healAmount < 0) throw new IllegalArgumentException("Heal amount cannot be negative");
        int oldHealth = currentHealth;
        currentHealth = Math.min(maxHealth, currentHealth + healAmount);
        int actualHeal = currentHealth - oldHealth;
        if (actualHeal > 0) System.out.printf("%s heals for %d health! Health: %d/%d%n", name, actualHeal, currentHealth, maxHealth);
    }

    public void attack(Pet target) {
        if (target == null) throw new IllegalArgumentException("Target cannot be null");
        if (!isAlive()) throw new IllegalStateException("Dead pets cannot attack");
        if (!target.isAlive()) throw new IllegalArgumentException("Cannot attack a defeated pet");

        int baseDamage = attackPower + random.nextInt(5) - 2;
        double multiplier = type.getDamageMultiplier(target.getType());
        int finalDamage = (int) Math.round(baseDamage * multiplier);

        System.out.printf("%s attacks %s for %d damage!", name, target.getName(), finalDamage);
        if (multiplier > 1) System.out.print(" It's super effective!");
        else if (multiplier < 1) System.out.print(" It's not very effective...");
        System.out.println();

        target.takeDamage(finalDamage);
    }

    // Abstract for subclasses to implement their unique special moves (Abstraction)
    public abstract void performSpecialMove(Pet target);
    public abstract String getSpecialMoveDescription();

    public void rest() {
        int restoreAmount = maxHealth / 4;
        heal(restoreAmount);
        System.out.printf("%s takes a rest!%n", name);
    }

    public String getStatus() {
        return String.format("%s (%s) - Health: %s [%d/%d]", name, type.getDisplayName(), createHealthBar(), currentHealth, maxHealth);
    }

    private String createHealthBar() {
        int barLength = 20;
        int filledLength = (int) ((double) currentHealth / maxHealth * barLength);
        return "█".repeat(filledLength) + "░".repeat(barLength - filledLength);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Pet pet = (Pet) obj;
        return Objects.equals(name, pet.name) && Objects.equals(type, pet.type);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type);
    }

    @Override
    public String toString() {
        return String.format("%s[name='%s', type=%s, health=%d/%d, attack=%d]", getClass().getSimpleName(), name, type, currentHealth, maxHealth, attackPower);
    }
}
