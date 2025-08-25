package com.petbattle.battle;

import com.petbattle.player.Player;

public record BattleResult(
        Player winner,
        Player loser,
        int totalTurns,
        int totalDamageDealt,
        String battleSummary
) {
    public BattleResult {
        if (winner == null) throw new IllegalArgumentException("Winner cannot be null");
        if (loser == null) throw new IllegalArgumentException("Loser cannot be null");
        if (totalTurns < 1) throw new IllegalArgumentException("Battle must have at least 1 turn");
        if (totalDamageDealt < 0) throw new IllegalArgumentException("Total damage cannot be negative");
        if (battleSummary == null || battleSummary.trim().isEmpty())
            battleSummary = generateDefaultSummary(winner, loser, totalTurns);
    }

    public BattleResult(Player winner, Player loser, int turns, int damage) {
        this(winner, loser, turns, damage, generateDefaultSummary(winner, loser, turns));
    }

    private static String generateDefaultSummary(Player winner, Player loser, int turns) {
        return String.format("%s defeated %s in %d turns", winner.getName(), loser.getName(), turns);
    }

    public String getDetailedReport() {
        return String.format(
                "=== BATTLE RESULT ===%nWinner: %s%nLoser: %s%nDuration: %d turns%nTotal Damage: %d%nSummary: %s%n====================%n",
                winner.getName(), loser.getName(), totalTurns, totalDamageDealt, battleSummary);
    }
}
