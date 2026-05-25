package com.library.model;

import java.util.Objects;

public class Book implements Borrowable {

    protected static int totalBooks = 0;

    private int id;
    private String title;
    private String author;
    private boolean available;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title.toUpperCase();
        this.author = author;
        this.available = true;
        totalBooks++;
    }

    // thread-safe issue
    public synchronized boolean issueBook() {
        if (!available) {
            return false;
        }
        available = false;
        return true;
    }

    // thread-safe return
    public synchronized boolean returnBook() {
        if (available) {
            return false;
        }
        available = true;
        return true;
    }

    @Override
    public int borrowDuration() {
        return 14;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }

    @Override
    public String toString() {
        return String.format(
            "ID:%d | TITLE:%s | AUTHOR:%s | AVAILABLE:%s",
            id, title, author, available ? "YES" : "NO"
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return id == book.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
