package com.university.hr.domain.model;

import java.util.Objects;

public final class FullName extends ValueObject {
    private final String lastName;
    private final String firstName;
    private final String middleName;

    public FullName(String lastName, String firstName, String middleName) {
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name cannot be empty");
        }
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name cannot be empty");
        }
        this.lastName = capitalize(lastName.trim());
        this.firstName = capitalize(firstName.trim());
        this.middleName = (middleName != null && !middleName.isBlank())
                ? capitalize(middleName.trim())
                : null;
    }

    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }

    public String getFullName() {
        return middleName != null
                ? lastName + " " + firstName + " " + middleName
                : lastName + " " + firstName;
    }

    private String capitalize(String str) {
        if (str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FullName fullName = (FullName) o;
        return Objects.equals(lastName, fullName.lastName) &&
               Objects.equals(firstName, fullName.firstName) &&
               Objects.equals(middleName, fullName.middleName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lastName, firstName, middleName);
    }

    @Override
    public String toString() {
        return getFullName();
    }
}
