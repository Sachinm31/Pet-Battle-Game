package com.petbattle.pets;

/**
 * FirePet concrete implementation.
 */
public class FirePet extends Pet {

    public FirePet(String name) {
        super(name, PetType.FIRE, 85, 25);
    }

    @Override
    public void performSpecialMove(Pet target) {
        if (target == null) throw new IllegalArgumentException("Target cannot be null");
        if (!isAlive()) throw new IllegalStateException("Dead pets cannot use special moves");
        if (!target.isAlive()) throw new IllegalArgumentException("Cannot attack a defeated pet");

        System.out.printf("%s uses FIRE BLAST! 🔥%n", getName());
        int specialDamage = (int) (getAttackPower() * 1.6);
        double multiplier = getType().getDamageMultiplier(target.getType());
        int finalDamage = (int) Math.round(specialDamage * multiplier);

        boolean burnEffect = random.nextInt(100) < 30;

        System.out.printf("A massive fire blast engulfs %s for %d damage!", target.getName(), finalDamage);
        if (multiplier > 1.0) System.out.print(" It's super effective!");
        else if (multiplier < 1.0) System.out.print(" It's not very effective...");
        System.out.println();

        target.takeDamage(finalDamage);

        if (burnEffect && target.isAlive()) {
            int burnDamage = getAttackPower() / 4;
            System.out.printf("%s is burned! Takes additional %d damage!%n", target.getName(), burnDamage);
            target.takeDamage(burnDamage);
        }
    }

    @Override
    public String getSpecialMoveDescription() {
        return "Fire Blast - A powerful fire attack with chance to burn";
    }

    @Override
    public void rest() {
        System.out.printf("%s meditates beside a warm flame...%n", getName());
        super.rest();
        System.out.printf("The fire within %s burns steady and strong!%n", getName());
    }
}
