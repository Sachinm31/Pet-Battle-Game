package com.petbattle;

import com.petbattle.battle.BattleResult;
import com.petbattle.battle.BattleSystem;
import com.petbattle.pets.*;
import com.petbattle.player.Player;

import java.util.Scanner;

public class GameEngine {

    private final BattleSystem battleSystem;

    private final Scanner scanner;
    private Player player1;
    private Player player2;
    private boolean gameRunning;

    public GameEngine() {
        battleSystem = new BattleSystem();
        scanner = new Scanner(System.in);
        gameRunning = true;
    }

    public void startGame() {
        displayWelcomeMessage();
        initializePlayers();

        while (gameRunning) {
            displayMainMenu();
            int choice = getPlayerChoice();
            switch (choice) {
                case 1 -> startBattle();
                case 2 -> displayPlayerStatus();
                case 3 -> managePets();
                case 4 -> demonstrateOOPConcepts();
                case 5 -> healAllPets();
                case 6 -> exitGame();
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private void displayWelcomeMessage() {
        System.out.println("\n============================================================");
        System.out.println("         WELCOME TO DIGITAL PET BATTLE SYSTEM");
        System.out.println("    A Java OOP Demonstration Project (Java 17+)");
        System.out.println("============================================================\n");
        System.out.println("This project demonstrates core Object-Oriented Programming concepts:");
        System.out.println("• ENCAPSULATION: Private fields with controlled access");
        System.out.println("• INHERITANCE: Pet subclasses extending abstract Pet class");
        System.out.println("• POLYMORPHISM: Different pet types with unique behaviors");
        System.out.println("• ABSTRACTION: Abstract Pet class with concrete implementations");
        System.out.println("• COMPOSITION: Player 'has-a' pets, BattleSystem coordinates objects\n");
        System.out.println("Java 17 Features Used:");
        System.out.println("• Records: BattleResult record class");
        System.out.println("• Sealed Classes: Move sealed class hierarchy");
        System.out.println("• Pattern Matching: Switch expressions");
        System.out.println("• Text Blocks: Multi-line strings\n");
    }

    private void initializePlayers() {
        System.out.println("Initializing players...");

        player1 = new Player("Trainer Alice");
        player2 = new Player("Trainer Bob");

        Pet[] player1Pets = { new FirePet("Blaze"), new WaterPet("Aqua"), new GrassPet("Leaf") };
        for (Pet pet : player1Pets) player1.addPet(pet);

        Pet[] player2Pets = { new FirePet("Inferno"), new WaterPet("Tsunami"), new GrassPet("Thorn") };
        for (Pet pet : player2Pets) player2.addPet(pet);

        System.out.printf("Players initialized! %s has %d pets, %s has %d pets.%n%n",
                player1.getName(), player1.getPetCount(), player2.getName(), player2.getPetCount());
    }

    private void displayMainMenu() {
        System.out.println("=== MAIN MENU ===");
        System.out.println("1. Start Battle");
        System.out.println("2. View Player Status");
        System.out.println("3. Manage Pets");
        System.out.println("4. Demonstrate OOP Concepts");
        System.out.println("5. Heal All Pets");
        System.out.println("6. Exit Game");
        System.out.print("Choose an option: ");
    }

    private int getPlayerChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void startBattle() {
        if (!player1.hasAlivePets() || !player2.hasAlivePets()) {
            System.out.println("Both players need alive pets to battle!");
            System.out.println("Healing all pets first...");
            player1.healAllPets();
            player2.healAllPets();
        }
        System.out.println("\nStarting battle...");

        BattleResult result = battleSystem.startBattle(player1, player2);

        System.out.println("\nBattle completed!");
        System.out.println(result.getDetailedReport());

        waitForEnter();
    }

    private void displayPlayerStatus() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("PLAYER STATUS");
        System.out.println("=".repeat(70));

        System.out.println(player1.getFullStatus());
        System.out.println(player2.getFullStatus());

        waitForEnter();
    }

    private void managePets() {
        System.out.println("\n=== PET MANAGEMENT ===");
        System.out.println("1. View " + player1.getName() + "'s pets");
        System.out.println("2. View " + player2.getName() + "'s pets");
        System.out.println("3. Demonstrate pet special moves");
        System.out.println("4. Back to main menu");
        System.out.print("Choose an option: ");

        int choice = getPlayerChoice();
        switch (choice) {
            case 1 -> displayPetDetails(player1);
            case 2 -> displayPetDetails(player2);
            case 3 -> demonstratePetMoves();
            case 4 -> { /* back */ }
            default -> System.out.println("Invalid choice!");
        }
    }

    private void displayPetDetails(Player player) {
        System.out.printf("%n=== %s'S PETS ===%n", player.getName().toUpperCase());
        var pets = player.getPets();
        if (pets.isEmpty()) {
            System.out.println("No pets to display.");
            return;
        }

        for (int i = 0; i < pets.size(); i++) {
            Pet pet = pets.get(i);
            System.out.printf("%n%d. %s%n", i + 1, pet.getStatus());
            System.out.printf("   Type: %s%n", pet.getType().getDisplayName());
            System.out.printf("   Type Description: %s%n", pet.getType().getDescription());
            System.out.printf("   Special Move: %s%n", pet.getSpecialMoveDescription());
            System.out.printf("   Status: %s%n", pet.isAlive() ? "Ready to battle!" : "Needs healing");
        }

        waitForEnter();
    }

    private void demonstratePetMoves() {
        System.out.println("\n=== SPECIAL MOVE DEMONSTRATION ===");

        Pet firePet = new FirePet("Demo Fire");
        Pet waterPet = new WaterPet("Demo Water");
        Pet grassPet = new GrassPet("Demo Grass");
        Pet targetPet = new FirePet("Target Dummy");

        Pet[] demoPets = {firePet, waterPet, grassPet};
        System.out.println("Demonstrating each pet type's special move:\n");

        for (Pet pet : demoPets) {
            System.out.printf("--- %s (%s) ---%n", pet.getName(), pet.getType().getDisplayName());
            System.out.printf("Special Move: %s%n", pet.getSpecialMoveDescription());
            targetPet.heal(targetPet.getMaxHealth());
            pet.performSpecialMove(targetPet);
            System.out.println();
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        waitForEnter();
    }

    private void demonstrateOOPConcepts() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("OOP CONCEPTS DEMONSTRATION");
        System.out.println("=".repeat(60));

        System.out.println("\n1. ENCAPSULATION:");
        System.out.println("   - Private fields with public getters/setters");
        System.out.println("   - Controlled access to object state");
        Pet pet = new FirePet("Encapsulation Demo");
        System.out.printf("   Example: Pet name is private, accessed via getName(): %s%n", pet.getName());
        System.out.printf("   Health is private, controlled via takeDamage(): %d/%d%n", pet.getCurrentHealth(), pet.getMaxHealth());
        pet.takeDamage(10);
        System.out.printf("   After taking damage: %d/%d (encapsulated modification)%n", pet.getCurrentHealth(), pet.getMaxHealth());

        System.out.println("\n2. INHERITANCE:");
        System.out.println("   - Pet subclasses inherit from abstract Pet class");
        System.out.println("   - Common behavior inherited, specific behavior overridden");
        Pet firePet = new FirePet("Inheritance Fire");
        Pet waterPet = new WaterPet("Inheritance Water");
        System.out.printf("   Both pets inherit getName(): Fire='%s', Water='%s'%n", firePet.getName(), waterPet.getName());
        System.out.printf("   Both inherit isAlive(): Fire=%s, Water=%s%n", firePet.isAlive(), waterPet.isAlive());

        System.out.println("\n3. POLYMORPHISM:");
        System.out.println("   - Same method calls work on different pet types");
        System.out.println("   - Runtime method resolution based on actual object type");
        Pet[] pets = {new FirePet("Poly Fire"), new WaterPet("Poly Water"), new GrassPet("Poly Grass")};
        System.out.println("   Same getSpecialMoveDescription() call, different results:");
        for (Pet p : pets) {
            System.out.printf("   - %s: %s%n", p.getClass().getSimpleName(), p.getSpecialMoveDescription());
        }

        System.out.println("\n4. ABSTRACTION:");
        System.out.println("   - Abstract Pet class defines common interface");
        System.out.println("   - Concrete implementations provide specific behavior");
        System.out.println("   - Client code works with abstraction, not implementation");
        System.out.println("   Abstract methods force implementation in subclasses:");
        System.out.println("   - performSpecialMove() must be implemented by each pet type");
        System.out.println("   - getSpecialMoveDescription() provides type-specific info");

        System.out.println("\n5. COMPOSITION:");
        System.out.println("   - Player 'has-a' collection of pets");
        System.out.println("   - Player 'has-a' PlayerStats object");
        System.out.println("   - BattleSystem coordinates multiple objects");
        System.out.printf("   Example: %s has %d pets and PlayerStats stats%n", player1.getName(), player1.getPetCount());
        System.out.printf("   Player stats: %s%n", player1.getStats().toString());

        waitForEnter();
    }

    private void healAllPets() {
        System.out.println("\nHealing all pets...");
        player1.healAllPets();
        player2.healAllPets();
        System.out.println("All pets are now fully healed!");
        waitForEnter();
    }

    private void exitGame() {
        System.out.println("\nThank you for exploring Java OOP concepts!");
        System.out.println("This project demonstrated:");
        System.out.println("✓ Encapsulation - Private fields with controlled access");
        System.out.println("✓ Inheritance - Pet subclasses extending abstract Pet");
        System.out.println("✓ Polymorphism - Different behaviors through same interface");
        System.out.println("✓ Abstraction - Abstract Pet class with concrete implementations");
        System.out.println("✓ Composition - Objects containing and coordinating other objects");
        System.out.println("\nJava 17+ features used:");
        System.out.println("✓ Records - BattleResult record class");
        System.out.println("✓ Sealed Classes - Move sealed class hierarchy");
        System.out.println("✓ Pattern Matching - Switch expressions");
        System.out.println("✓ var keyword - Local variable type inference");
        gameRunning = false;
    }

    private void waitForEnter() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }

    public static void main(String[] args) {
        System.out.println("Starting Digital Pet Battle System...");
        GameEngine game = new GameEngine();
        game.startGame();
    }
}
