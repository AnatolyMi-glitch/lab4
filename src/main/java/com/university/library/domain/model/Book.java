package com.university.library.domain.model;
public class Book extends Entity<String> {
    private final String title, author;
    private boolean available = true;
    public Book(String isbn, String title, String author) { super(isbn); this.title = title; this.author = author; }
    public void borrow() { if (!available) throw new IllegalStateException(); this.available = false; }
    public void returnBack() { this.available = true; }
    public boolean isAvailable() { return available; }
}
