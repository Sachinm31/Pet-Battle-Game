package com.petbattle.pets;

public class GrassPet extends Pet {

    public GrassPet(String name) {
        super(name, PetType.GRASS, 100, 22);
    }

    @Override
    public void performSpecialMove(Pet target) {
        if (target == null) throw new IllegalArgumentException("Target cannot be null");
        if (!isAlive()) throw new IllegalStateException("Dead pets cannot use special moves");
        if (!target.isAlive()) throw new IllegalArgumentException("Cannot attack a defeated pet");

        System.out.printf("%s uses VINE WHIP! 🌿%n", getName());

        int numHits = random.nextInt(3) + 2;
        int totalDamage = 0;

        System.out.printf("Powerful vines lash out %d times!%n", numHits);

        for (int i = 0; i < numHits && target.isAlive(); i++) {
            int hitDamage = (int) (getAttackPower() * 0.6);
            double multiplier = getType().getDamageMultiplier(target.getType());
            int finalHitDamage = (int) Math.round(hitDamage * multiplier);

            totalDamage += finalHitDamage;

            System.out.printf("Hit %d: %d damage!", i + 1, finalHitDamage);
            if (multiplier > 1.0) System.out.print(" Super effective!");
            else if (multiplier < 1.0) System.out.print(" Not very effective...");
            System.out.println();

            target.takeDamage(finalHitDamage);

            if (target.isAlive() && i < numHits - 1) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        System.out.printf("Total damage dealt: %d%n", totalDamage);
    }

    @Override
    public String getSpecialMoveDescription() {
        return "Vine Whip - Multiple vine attacks that hit 2-4 times";
    }

    @Override
    public void rest() {
        System.out.printf("%s roots itself in fertile soil...%n", getName());
        super.rest();
        System.out.printf("While resting, %s photosynthesizes!%n", getName());
        int healAmount = getMaxHealth() / 6;
        heal(healAmount);
        System.out.printf("Photosynthesis restores %s's vitality!%n", getName());
    }
}
