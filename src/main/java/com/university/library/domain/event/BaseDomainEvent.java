package com.university.library.domain.event;
import java.time.Instant; import java.util.UUID;
public abstract class BaseDomainEvent implements DomainEvent {
    private final UUID eventId = UUID.randomUUID();
    private final Instant occurredOn = Instant.now();
    @Override public UUID getEventId() { return eventId; }
    @Override public Instant getOccurredOn() { return occurredOn; }
}
