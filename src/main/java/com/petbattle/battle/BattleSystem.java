package com.petbattle.battle;

import com.petbattle.pets.Pet;
import com.petbattle.player.Player;

import java.util.Scanner;
import java.util.random.RandomGenerator;

/**
 * Coordinates battles between Players and Pets.
 */
public class BattleSystem {

    private final RandomGenerator random;
    private final Scanner scanner;
    private Player player1;
    private Player player2;
    private int currentTurn;
    private int totalDamageDealt;
    private boolean battleInProgress;

    public BattleSystem() {
        this.random = RandomGenerator.getDefault();
        this.scanner = new Scanner(System.in);
        this.currentTurn = 0;
        this.totalDamageDealt = 0;
        this.battleInProgress = false;
    }

    public BattleResult startBattle(Player player1, Player player2) {
        if (player1 == null || player2 == null)
            throw new IllegalArgumentException("Both players must be provided");
        if (!player1.hasAlivePets() || !player2.hasAlivePets())
            throw new IllegalStateException("Both players must have alive pets to battle");

        this.player1 = player1;
        this.player2 = player2;
        this.currentTurn = 0;
        this.totalDamageDealt = 0;
        this.battleInProgress = true;

        System.out.println("\n==================================================");
        System.out.printf("BATTLE: %s VS %s%n", player1.getName(), player2.getName());
        System.out.println("==================================================");

        if (!player1.selectNextAvailablePet() || !player2.selectNextAvailablePet())
            throw new IllegalStateException("Unable to select active pets for battle");

        Player winner = null;
        while (battleInProgress && winner == null) {
            currentTurn++;
            System.out.printf("%n--- TURN %d ---%n", currentTurn);

            if (player1.hasAlivePets()) {
                executeTurn(player1, player2);
                if (!player2.hasAlivePets()) winner = player1;
            }
            if (winner != null) break;

            if (player2.hasAlivePets()) {
                executeTurn(player2, player1);
                if (!player1.hasAlivePets()) winner = player2;
            }

            if (currentTurn > 50) {
                System.out.println("Battle timeout - declaring a draw!");
                winner = (random.nextBoolean()) ? player1 : player2;
                break;
            }
        }

        battleInProgress = false;
        return processBattleEnd(winner);
    }

    private void executeTurn(Player currentPlayer, Player opponent) {
        Pet activePet = currentPlayer.getActivePet();
        Pet opponentPet = opponent.getActivePet();

        if (activePet == null || !activePet.isAlive()) {
            if (!currentPlayer.selectNextAvailablePet()) return;
            activePet = currentPlayer.getActivePet();
        }

        System.out.printf("%s's %s vs %s's %s%n", currentPlayer.getName(), activePet.getName(), opponent.getName(), opponentPet.getName());

        BattleAction action = chooseAction(activePet, opponentPet);
        int damageDealt = executeAction(activePet, opponentPet, action);
        totalDamageDealt += damageDealt;

        if (!opponentPet.isAlive()) {
            System.out.printf("%s's %s was defeated!%n", opponent.getName(), opponentPet.getName());
            if (opponent.hasAlivePets()) {
                opponent.selectNextAvailablePet();
                System.out.printf("%s sends out their next pet!%n", opponent.getName());
            }
        }

        try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    private BattleAction chooseAction(Pet attacker, Pet defender) {
        double healthPercentage = (double) attacker.getCurrentHealth() / attacker.getMaxHealth();
        if (healthPercentage < 0.3 && random.nextInt(100) < 40) return BattleAction.REST;
        if (random.nextInt(100) < 30) return BattleAction.SPECIAL;
        return BattleAction.ATTACK;
    }

    private int executeAction(Pet attacker, Pet target, BattleAction action) {
        int initialHealth = target.getCurrentHealth();
        switch (action) {
            case ATTACK -> {
                System.out.printf("%s chooses to attack!%n", attacker.getName());
                attacker.attack(target);
            }
            case SPECIAL -> {
                System.out.printf("%s uses their special move!%n", attacker.getName());
                attacker.performSpecialMove(target);
            }
            case REST -> {
                System.out.printf("%s decides to rest!%n", attacker.getName());
                attacker.rest();
                return 0;
            }
        }
        return Math.max(0, initialHealth - target.getCurrentHealth());
    }

    private BattleResult processBattleEnd(Player winner) {
        Player loser = (winner == player1) ? player2 : player1;

        System.out.println("\n==================================================");
        System.out.printf("BATTLE COMPLETE! %s WINS!%n", winner.getName().toUpperCase());
        System.out.println("==================================================");

        winner.getStats().recordWin(totalDamageDealt / 2, totalDamageDealt / 2);
        loser.getStats().recordLoss(totalDamageDealt / 2, totalDamageDealt / 2);

        String summary = String.format("%s defeated %s in an epic %d-turn battle!", winner.getName(), loser.getName(), currentTurn);

        BattleResult result = new BattleResult(winner, loser, currentTurn, totalDamageDealt, summary);
        System.out.println(result.getDetailedReport());
        return result;
    }

    private enum BattleAction { ATTACK, SPECIAL, REST }

    public BattleResult simulateQuickBattle(Player player1, Player player2) {
        System.out.println("Starting quick simulation...");
        return startBattle(player1, player2);
    }

    public String getBattleStatus() {
        if (!battleInProgress) return "No battle in progress";
        return String.format("Battle in progress: %s vs %s (Turn %d)", player1.getName(), player2.getName(), currentTurn);
    }

    public boolean isBattleInProgress() { return battleInProgress; }
}
