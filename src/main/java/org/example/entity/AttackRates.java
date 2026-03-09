package org.example.entity;

public enum AttackRates {
    HIBERNATING(10),
    BULLY(20),
    BLOODTHIRSTY(30),
    CHILL_KILLER(40),
    MANIAC(50),
    VIGILANTE(60),
    WARMONGER(70),
    GENOCIDAL(80),
    APOCALYPTIC(100);

    private int attackRate;

    AttackRates(int attackRate) {
        this.attackRate = attackRate;
    }

    public int getAttackRate() {
        return attackRate;
    }
}
