package com.library.app;


import com.library.service.LibraryService;
import com.library.model.Book;
import com.library.model.EBook;
import com.library.exception.InvalidBookException;
import com.library.util.NotificationThread;

import java.util.InputMismatchException;
import java.util.Scanner;


public class LibraryApp {

    private static void header() {
        System.out.println("\n========================================");
        System.out.println("        LIBRARY MANAGEMENT SYSTEM");
        System.out.println("========================================");
    }

    private static void menu() {
        System.out.println(" 1. Add Book");
        System.out.println(" 2. Issue Book");
        System.out.println(" 3. Return Book");
        System.out.println(" 4. Show All Books");
        System.out.println(" 5. Search by Author");
        System.out.println(" 6. Search by Title");
        System.out.println(" 7. Sort by Title");
        System.out.println(" 8. Exit");
        System.out.println("----------------------------------------");
        System.out.print("Enter your choice: ");
    }

    
    // Thread to simulate a user issuing a book
    static class UserIssueThread extends Thread {

        private LibraryService service;
        private int bookId;

        public UserIssueThread(LibraryService service, int bookId) {
            this.service = service;
            this.bookId = bookId;
        }

        @Override
        public void run() {
            try {
                service.issueBook(bookId);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        LibraryService service = new LibraryService();

        NotificationThread notification = new NotificationThread();
        notification.start();

        boolean running = true;


        while (running) {
            try {
                header();
                menu();

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Book ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter Title: ");
                        String title = scanner.nextLine();

                        System.out.print("Enter Author: ");
                        String author = scanner.nextLine();

                        System.out.print("Is this an EBook? (yes/no): ");
                        String type = scanner.nextLine().trim().toLowerCase();
                        
                        if (!(type.equals("yes") || type.equals("y") || type.equals("no") || type.equals("n"))) {
                        System.out.println("Invalid input. Please enter yes/y or no/n only.");
                        break;
                        }

                        boolean isEBook = type.equals("yes") || type.equals("y");

                        if (isEBook) {
                            System.out.print("Enter file size: ");
                            double size = scanner.nextDouble();
                            scanner.nextLine();
                            service.addBook(new EBook(id, title, author, size));
                        } else {
                            service.addBook(new Book(id, title, author));
                        }
                        System.out.println("Book added successfully");
                        break;

                    case 2: {
                        System.out.print("Enter Book ID to issue: ");
                        int issueId = scanner.nextInt();
                        scanner.nextLine();

                        Thread user1 = new UserIssueThread(service, issueId);
                        Thread user2 = new UserIssueThread(service, issueId);

                        user1.start();
                        user2.start();

                        try {
                            user1.join();
                            user2.join();
                        } catch (InterruptedException e) {
                            System.out.println("Thread interrupted");
                        }

                        System.out.println("Concurrent issue simulation completed");
                        break;
                    }

                    case 3:
                        System.out.print("Enter Book ID to return: ");
                        service.returnBook(scanner.nextInt());
                        scanner.nextLine();
                        break;

                    case 4:
                        service.showAllBooks();
                        break;
                        
                    case 5:
                        System.out.print("Enter author name: ");
                        service.searchByAuthor(scanner.nextLine());
                        break;

                    case 6:
                        System.out.print("Enter Book title: ");
                        service.searchByTitle(scanner.nextLine());
                        break;

                    case 7:
                        service.sortByTitle();
                        break;

                    case 8:
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();

            } catch (InvalidBookException e) {
                System.out.println(e.getMessage());
                scanner.nextLine();
            } catch (InputMismatchException e) {
                    System.out.println("Invalid input type");
                    scanner.nextLine();
        }
    }
      try {
            notification.join();
        } catch (InterruptedException e) {
            System.out.println("Notification thread interrupted");
        }

        scanner.close();
        System.out.println("Library system exited safely");
    }
}