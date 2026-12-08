package com.university.library.domain.model;
import com.university.library.domain.event.BaseDomainEvent;
import java.util.Objects;
public class Reader extends AggregateRoot<String> {
    private final FullName fullName;
    private ReaderCategory category;
    private boolean active = true;
    private int activeLoansCount = 0;
    private Reader(String ticketNumber, FullName fullName, ReaderCategory category) {
        super(ticketNumber);
        this.fullName = Objects.requireNonNull(fullName);
        this.category = Objects.requireNonNull(category);
        registerEvent(new ReaderRegisteredEvent(ticketNumber));
    }
    public static Reader register(String ticketNumber, FullName fullName, ReaderCategory category) {
        if (ticketNumber == null || ticketNumber.length() < 5) throw new IllegalArgumentException();
        return new Reader(ticketNumber, fullName, category);
    }
    public void issueBook() {
        if (!active || activeLoansCount >= category.getMaxBooks()) throw new IllegalStateException();
        activeLoansCount++;
    }
    public void deactivate(String reason) {
        if (!active || activeLoansCount > 0) throw new IllegalStateException();
        this.active = false;
    }
    public int getActiveLoansCount() { return activeLoansCount; }
    public boolean isActive() { return active; }
    public static class ReaderRegisteredEvent extends BaseDomainEvent {
        private final String ticketNumber;
        public ReaderRegisteredEvent(String ticketNumber) { this.ticketNumber = ticketNumber; }
        @Override public String getEventType() { return "ReaderRegistered"; }
    }
}
