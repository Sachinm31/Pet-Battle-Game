package com.petbattle.pets;

/**
 * Enum representing different types of pets in the battle system.
 * Demonstrates Java enum features and encapsulation of constants.
 */
public enum PetType {
    FIRE("Fire", "Strong against Grass, weak against Water"),
    WATER("Water", "Strong against Fire, weak against Grass"),
    GRASS("Grass", "Strong against Water, weak against Fire");

    // Private fields demonstrate encapsulation
    private final String displayName;
    private final String description;

    PetType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Determines if this pet type is strong against another type.
     * @param other The opposing pet type
     * @return true if this type has advantage over the other
     */
    public boolean isStrongAgainst(PetType other) {
        return switch (this) {
            case FIRE -> other == GRASS;
            case WATER -> other == FIRE;
            case GRASS -> other == WATER;
        };
    }

    /**
     * Calculates damage multiplier based on type effectiveness.
     * @param defender The defending pet's type
     * @return Damage multiplier (1.5 for advantage, 0.75 for disadvantage, 1.0 for neutral)
     */
    public double getDamageMultiplier(PetType defender) {
        if (this.isStrongAgainst(defender)) return 1.5;
        if (defender.isStrongAgainst(this)) return 0.75;
        return 1.0;
    }
}
