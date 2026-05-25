package com.library.service;

import com.library.exception.InvalidBookException;
import com.library.model.Book;

import java.util.*;

public class LibraryService {

    private Map<Integer, Book> books = new HashMap<>();

    public void addBook(Book book) throws InvalidBookException {
        if (books.containsKey(book.getId())) {
            throw new InvalidBookException("Duplicate Book ID not allowed");
        }
        books.put(book.getId(), book);
    }

    // SINGLE source of truth
    public void issueBook(int bookId) {
        Book book = books.get(bookId);

        if (book == null) {
            System.out.println("Book not found");
            return;
        }

        synchronized (book) {
            if (book.issueBook()) {
                System.out.println("Book issued successfully");
            } else {
                System.out.println("Book already issued");
            }
        }
    }

    public void returnBook(int bookId) {
        Book book = books.get(bookId);

        if (book == null) {
            System.out.println("Book not found");
            return;
        }

        synchronized (book) {
            if (book.returnBook()) {
                System.out.println("Book returned successfully");
            } else {
                System.out.println("Book was not issued");
            }
        }
    }

    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available");
            return;
        }

        int issued = 0;
        int available = 0;

        for (Book book : books.values()) {
            System.out.println(book);
            if (book.isAvailable()) available++;
            else issued++;
        }

        System.out.println("Total Books   : " + books.size());
        System.out.println("Issued Books  : " + issued);
        System.out.println("Available Now : " + available);
    }

    public void searchByAuthor(String author) {
        String key = author.toLowerCase().trim();
        boolean found = false;

        for (Book b : books.values()) {
            if (b.getAuthor().toLowerCase().contains(key)) {
                System.out.println(b);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found matching author: " + author);
        }
    }

    public void searchByTitle(String title) {
        String key = title.toLowerCase().trim();
        boolean found = false;

        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(key)) {
                System.out.println(b);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found matching title: " + title);
        }
    }

    public void sortByTitle() {
        books.values().stream()
                .sorted(Comparator.comparing(Book::getTitle))
                .forEach(System.out::println);
    }
}
