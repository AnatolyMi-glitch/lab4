package com.university.library.domain.model;
import java.util.Objects;
public abstract class Entity<ID> {
    private final ID id;
    protected Entity(ID id) { if (id == null) throw new IllegalArgumentException(); this.id = id; }
    public ID getId() { return id; }
    @Override public boolean equals(Object o) { return this == o || (o != null && getClass() == o.getClass() && Objects.equals(id, ((Entity<?>) o).id)); }
    @Override public int hashCode() { return Objects.hash(id); }
}
