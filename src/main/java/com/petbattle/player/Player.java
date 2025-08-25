package com.petbattle.player;

import com.petbattle.pets.Pet;
import java.util.*;

public class Player {

    private final String name;
    private final List<Pet> pets;
    private final PlayerStats stats;
    private Pet activePet;
    private final int maxPets;

    public Player(String name) {
        this(name, 6);
    }

    public Player(String name, int maxPets) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Player name cannot be null or empty");
        if (maxPets < 1 || maxPets > 10)
            throw new IllegalArgumentException("Max pets must be between 1 and 10");
        this.name = name.trim();
        this.maxPets = maxPets;
        pets = new ArrayList<>();
        stats = new PlayerStats();
        activePet = null;
    }

    public String getName() { return name; }
    public List<Pet> getPets() { return new ArrayList<>(pets); }
    public PlayerStats getStats() { return stats; }
    public Pet getActivePet() { return activePet; }
    public int getMaxPets() { return maxPets; }
    public int getPetCount() { return pets.size(); }

    public boolean addPet(Pet pet) {
        if (pet == null) throw new IllegalArgumentException("Pet cannot be null");
        if (pets.size() >= maxPets) {
            System.out.printf("%s already has the maximum number of pets (%d)!%n", name, maxPets);
            return false;
        }
        if (pets.contains(pet)) {
            System.out.printf("%s already has %s!%n", name, pet.getName());
            return false;
        }
        pets.add(pet);
        System.out.printf("%s caught %s (%s)!%n", name, pet.getName(), pet.getType().getDisplayName());
        if (activePet == null) setActivePet(pet);
        return true;
    }

    public boolean removePet(Pet pet) {
        if (pet == null) return false;
        boolean removed = pets.remove(pet);
        if (removed) {
            System.out.printf("%s released %s back to the wild.%n", name, pet.getName());
            if (activePet == pet) {
                activePet = pets.isEmpty() ? null : pets.get(0);
                if (activePet != null) System.out.printf("%s is now the active pet.%n", activePet.getName());
            }
        }
        return removed;
    }

    public void setActivePet(Pet pet) {
        if (pet == null) throw new IllegalArgumentException("Active pet cannot be null");
        if (!pets.contains(pet)) throw new IllegalArgumentException("Player does not own this pet");
        if (!pet.isAlive()) throw new IllegalArgumentException("Cannot set defeated pet as active");
        activePet = pet;
        System.out.printf("%s, I choose you! %s is now active.%n", pet.getName(), pet.getName());
    }

    public void selectPetByIndex(int index) {
        if (index < 0 || index >= pets.size()) throw new IndexOutOfBoundsException("Pet index out of range");
        Pet selectedPet = pets.get(index);
        if (!selectedPet.isAlive()) throw new IllegalArgumentException("Cannot select defeated pet");
        setActivePet(selectedPet);
    }

    public List<Pet> getAlivePets() {
        return pets.stream().filter(Pet::isAlive).toList();
    }

    public boolean hasAlivePets() {
        return pets.stream().anyMatch(Pet::isAlive);
    }

    public boolean selectNextAvailablePet() {
        if (activePet != null && activePet.isAlive()) return true;
        Optional<Pet> nextPet = pets.stream().filter(Pet::isAlive).findFirst();
        if (nextPet.isPresent()) {
            activePet = nextPet.get();
            System.out.printf("%s sends out %s!%n", name, activePet.getName());
            return true;
        }
        activePet = null;
        return false;
    }

    public String getPetSummary() {
        if (pets.isEmpty()) return String.format("%s has no pets.", name);
        StringBuilder summary = new StringBuilder();
        summary.append(String.format("%s's Pets (%d/%d):%n", name, pets.size(), maxPets));
        for (int i=0; i<pets.size(); i++) {
            Pet pet = pets.get(i);
            String activeIndicator = (pet == activePet) ? " [ACTIVE]" : "";
            String statusIndicator = pet.isAlive() ? "✓" : "✗";
            summary.append(String.format("  %d. %s %s%s%n", i + 1, statusIndicator, pet.getStatus(), activeIndicator));
        }
        return summary.toString();
    }

    public void healAllPets() {
        System.out.printf("Healing all of %s's pets...%n", name);
        for (Pet pet : pets) {
            int missingHealth = pet.getMaxHealth() - pet.getCurrentHealth();
            if (missingHealth > 0) pet.heal(missingHealth);
        }
        System.out.printf("All of %s's pets are now fully healed!%n", name);
    }

    public String getFullStatus() {
        StringBuilder status = new StringBuilder();
        status.append(String.format("=== PLAYER: %s ===%n", name.toUpperCase()));
        status.append(getPetSummary()).append("%n");
        status.append(stats.getStatsSummary());
        status.append("%n========================%n");
        return status.toString();
    }
}
