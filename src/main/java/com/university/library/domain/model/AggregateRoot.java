package com.university.library.domain.model;
import com.university.library.domain.event.DomainEvent;
import java.util.*;
public abstract class AggregateRoot<ID> extends Entity<ID> {
    private final List<DomainEvent> domainEvents = new ArrayList<>();
    protected AggregateRoot(ID id) { super(id); }
    protected void registerEvent(DomainEvent event) { domainEvents.add(event); }
    public List<DomainEvent> getDomainEvents() { return Collections.unmodifiableList(domainEvents); }
    public void clearEvents() { domainEvents.clear(); }
}
