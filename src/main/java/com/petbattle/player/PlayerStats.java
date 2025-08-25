package com.petbattle.player;

public class PlayerStats {

    private int totalWins;
    private int totalLosses;
    private int totalBattles;
    private int totalDamageDealt;
    private int totalDamageTaken;

    public PlayerStats() {
        totalWins = 0;
        totalLosses = 0;
        totalBattles = 0;
        totalDamageDealt = 0;
        totalDamageTaken = 0;
    }

    public int getTotalWins() { return totalWins; }
    public int getTotalLosses() { return totalLosses; }
    public int getTotalBattles() { return totalBattles; }
    public int getTotalDamageDealt() { return totalDamageDealt; }
    public int getTotalDamageTaken() { return totalDamageTaken; }

    public double getWinRate() {
        if (totalBattles == 0) return 0.0;
        return (double) totalWins / totalBattles * 100.0;
    }

    public String getRank() {
        double winRate = getWinRate();
        if (totalBattles < 5) return "Rookie";
        if (winRate >= 80) return "Champion";
        if (winRate >= 65) return "Expert";
        if (winRate >= 50) return "Veteran";
        if (winRate >= 35) return "Novice";
        return "Beginner";
    }

    public void recordWin(int damageDealt, int damageTaken) {
        if (damageDealt < 0 || damageTaken < 0) throw new IllegalArgumentException("Damage values cannot be negative");
        totalWins++; totalBattles++;
        totalDamageDealt += damageDealt;
        totalDamageTaken += damageTaken;
        System.out.printf("Victory recorded! Win rate: %.1f%%%n", getWinRate());
    }

    public void recordLoss(int damageDealt, int damageTaken) {
        if (damageDealt < 0 || damageTaken < 0) throw new IllegalArgumentException("Damage values cannot be negative");
        totalLosses++; totalBattles++;
        totalDamageDealt += damageDealt;
        totalDamageTaken += damageTaken;
        System.out.printf("Defeat recorded. Win rate: %.1f%%%n", getWinRate());
    }

    public double getAverageDamagePerBattle() {
        if (totalBattles == 0) return 0.0;
        return (double) totalDamageDealt / totalBattles;
    }

    public void resetStats() {
        totalWins = totalLosses = totalBattles = totalDamageDealt = totalDamageTaken = 0;
        System.out.println("All statistics have been reset.");
    }

    public String getStatsSummary() {
        return String.format("Battle Statistics:%nRank: %s%nTotal Battles: %d%nWins: %d | Losses: %d%nWin Rate: %.1f%%%nTotal Damage Dealt: %d%nTotal Damage Taken: %d%nAverage Damage/Battle: %.1f",
                getRank(), totalBattles, totalWins, totalLosses, getWinRate(), totalDamageDealt, totalDamageTaken, getAverageDamagePerBattle());
    }

    @Override
    public String toString() {
        return String.format("PlayerStats[battles=%d, wins=%d, losses=%d, winRate=%.1f%%]", totalBattles, totalWins, totalLosses, getWinRate());
    }
}
