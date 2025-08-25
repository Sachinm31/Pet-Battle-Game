package com.petbattle.pets;

public class WaterPet extends Pet {

    public WaterPet(String name) {
        super(name, PetType.WATER, 120, 20);
    }

    @Override
    public void performSpecialMove(Pet target) {
        if (target == null) throw new IllegalArgumentException("Target cannot be null");
        if (!isAlive()) throw new IllegalStateException("Dead pets cannot use special moves");
        if (!target.isAlive()) throw new IllegalArgumentException("Cannot attack a defeated pet");

        System.out.printf("%s uses WATER CANNON! 💧%n", getName());

        int specialDamage = (int) (getAttackPower() * 1.4);
        double multiplier = getType().getDamageMultiplier(target.getType());
        int finalDamage = (int) Math.round(specialDamage * multiplier);

        System.out.printf("A powerful jet of water blasts %s for %d damage!", target.getName(), finalDamage);
        if (multiplier > 1.0) System.out.print(" It's super effective!");
        else if (multiplier < 1.0) System.out.print(" It's not very effective...");
        System.out.println();

        target.takeDamage(finalDamage);

        if (random.nextInt(100) < 40) {
            int healAmount = getAttackPower() / 3;
            System.out.printf("%s absorbs some water energy!%n", getName());
            heal(healAmount);
        }
    }

    @Override
    public String getSpecialMoveDescription() {
        return "Water Cannon - A pressurized water blast with chance to heal self";
    }

    @Override
    public void rest() {
        System.out.printf("%s finds a peaceful stream to rest by...%n", getName());
        super.rest();
        int bonusHeal = getMaxHealth() / 8;
        heal(bonusHeal);
        System.out.println("The flowing water provides extra restoration!");
    }
}
