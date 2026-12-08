package com.university.hr.domain.model;

import java.util.Objects;

public final class BonusBalance extends ValueObject {
    private final int points;

    public BonusBalance(int points) {
        if (points < 0) {
            throw new IllegalArgumentException("Bonus balance cannot be negative");
        }
        this.points = points;
    }

    public static BonusBalance zero() {
        return new BonusBalance(0);
    }

    public static BonusBalance of(int points) {
        return new BonusBalance(points);
    }

    public BonusBalance add(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount to add must be positive");
        }
        return new BonusBalance(this.points + amount);
    }

    public BonusBalance subtract(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount to subtract must be positive");
        }
        if (this.points < amount) {
            throw new IllegalStateException("Insufficient bonus balance: " + this.points + " < " + amount);
        }
        return new BonusBalance(this.points - amount);
    }

    public int getPoints() {
        return points;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        BonusBalance that = (BonusBalance) o;
        return points == that.points;
    }

    @Override
    public int hashCode() {
        return Objects.hash(points);
    }

    @Override
    public String toString() {
        return points + " pts";
    }
}
