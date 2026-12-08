package com.university.library.domain.model;
import java.util.Objects;
public final class FullName extends ValueObject {
    private final String lastName, firstName, middleName;
    public FullName(String lastName, String firstName, String middleName) {
        if (lastName == null || lastName.isBlank() || firstName == null || firstName.isBlank()) throw new IllegalArgumentException();
        this.lastName = lastName.trim(); this.firstName = firstName.trim(); this.middleName = middleName;
    }
    @Override public boolean equals(Object o) { return this == o || (o != null && getClass() == o.getClass() && Objects.equals(lastName, ((FullName) o).lastName) && Objects.equals(firstName, ((FullName) o).firstName) && Objects.equals(middleName, ((FullName) o).middleName)); }
    @Override public int hashCode() { return Objects.hash(lastName, firstName, middleName); }
}
