package com.petbattle.battle;

/**
 * Sealed class for move types.
 */
public sealed class Move permits Move.AttackMove, Move.SpecialMove, Move.RestMove {

    private final String name;
    private final String description;

    protected Move(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }

    public static final class AttackMove extends Move {
        private final int baseDamage;
        public AttackMove(String name, String description, int baseDamage) {
            super(name, description);
            this.baseDamage = baseDamage;
        }
        public int getBaseDamage() { return baseDamage; }
    }

    public static final class SpecialMove extends Move {
        private final int specialDamage;
        private final String specialEffect;
        public SpecialMove(String name, String description, int specialDamage, String specialEffect) {
            super(name, description);
            this.specialDamage = specialDamage;
            this.specialEffect = specialEffect;
        }
        public int getSpecialDamage() { return specialDamage; }
        public String getSpecialEffect() { return specialEffect; }
    }

    public static final class RestMove extends Move {
        private final int healAmount;
        public RestMove(String name, String description, int healAmount) {
            super(name, description);
            this.healAmount = healAmount;
        }
        public int getHealAmount() { return healAmount; }
    }
}
