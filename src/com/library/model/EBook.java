package com.library.model;

public class EBook extends Book {

    private double fileSize;

    public EBook(int id, String title, String author, double fileSize) {
        super(id, title, author);
        this.fileSize = fileSize;
    }

    public double getFileSize() {
        return fileSize;
    }

    // FIX: do NOT break parent logic
    @Override
    public synchronized boolean issueBook() {
        return super.issueBook();
    }

    @Override
    public int borrowDuration() {
        return 7;
    }

    @Override
    public String toString() {
        return super.toString() + " | FILE SIZE: " + fileSize + " MB";
    }
}
