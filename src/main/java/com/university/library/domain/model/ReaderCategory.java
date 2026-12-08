package com.university.library.domain.model;
public enum ReaderCategory {
    STUDENT(5, 14), TEACHER(10, 30), EXTERNAL(3, 7);
    private final int maxBooks, loanPeriodDays;
    ReaderCategory(int maxBooks, int loanPeriodDays) { this.maxBooks = maxBooks; this.loanPeriodDays = loanPeriodDays; }
    public int getMaxBooks() { return maxBooks; }
    public int getLoanPeriodDays() { return loanPeriodDays; }
}
