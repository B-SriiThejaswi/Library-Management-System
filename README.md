Library Management System

The Library Management System is a console-based Java application developed to manage books in a library efficiently. The system allows users to add books, issue and return books, search books by author or title, and sort books alphabetically. This project demonstrates the use of core Java concepts such as Object-Oriented Programming, collections, exception handling and multithreading.

Features Implemented

1. Add Book
The system allows the librarian to add new books to the library by entering the book ID, title, author, and whether the book is an eBook or a physical book.
•	If the book is an eBook, the file size is also captured.
•	The book details are stored in an ArrayList<Book> collection.
•	Each book object maintains its availability status using a boolean flag.
•	Input validation ensures that duplicate book IDs are not added.
This feature demonstrates object creation, collections, Scanner input, and conditional logic. 

2. Issue Book
The issue book functionality allows a user to issue a book using its unique Book ID.
•	The system searches for the book in the collection.
•	If the book is available, it is marked as issued.
•	If the book is already issued, the system prevents re-issuing.
•	A concurrent issue simulation is implemented using multi-threading to demonstrate how real-world systems handle simultaneous access.
This feature demonstrates loops, conditional checks, thread usage, and synchronization concepts.

3. Return Book
This feature allows a user to return an issued book back to the library.
•	The system checks whether the entered Book ID exists.
•	If the book was issued, it is marked as available again.
•	If the book was not issued, a proper message is displayed.
•	Book counts are automatically updated after return.
This ensures data consistency and demonstrates state management in objects.

4. Show All Books
The “Show All Books” option displays complete information of all books stored in the system.
•	Book ID, title, author, availability, and file size (for eBooks) are displayed.
•	The system dynamically calculates:
o	Total number of books
o	Number of issued books
o	Number of available books
This feature demonstrates iteration over collections, formatted output, and basic arithmetic operations.

5. Search Book by Author
Users can search books using partial or full author names.
•	The search is case-insensitive.
•	Partial matching is supported (e.g., entering er matches Eric etc.).
•	Matching books are displayed instantly.
This demonstrates string handling, search logic, and user-friendly design.

6. Search Book by Title
This feature allows users to search books using book titles.
•	Partial and full title searches are supported.
•	The system ignores case differences to improve usability.
•	All matching books are displayed with full details.
This feature highlights string comparison methods and flexible searching logic.

7. Sort Books by Title
Books can be sorted alphabetically based on their titles.
•	Sorting is performed using Comparator logic.
•	The sorted list is displayed without modifying the original data.
•	Sorting improves readability and organization of records.
This demonstrates sorting algorithms, interfaces, and collection utilities.

8. Exception Handling
The system handles runtime errors gracefully.
•	Invalid menu input (e.g., entering text instead of numbers) is handled using try-catch.
•	The application continues running without crashing.
•	User-friendly error messages are displayed.
This ensures robustness and demonstrates exception handling.

9. Object-Oriented Design
The project follows proper Object-Oriented Programming principles:
•	Encapsulation: Data members are private and accessed using getters/setters.
•	Inheritance: EBook extends the Book class.
•	Polymorphism: Method overriding is used for display functionality.
•	Packages: Code is organized into model, service, util, exception, and app packages.
This improves code maintainability and readability.

10. Menu-Driven Console Application
The application is fully menu-driven and user-friendly.
•	Implemented using switch-case.
•	Runs continuously until the user selects the Exit option.
•	Ensures smooth navigation between features.
This demonstrates control flow, loops, and real-world application structure.

Technologies Used

Programming Language: Java 

Development Tool: Notepad (used for writing and editing Java source code)

Compilation & Execution Environment: Command Prompt / Terminal
(javac used for compilation and java command used for execution)

Java Platform: Java Development Kit (JDK)

Operating System: Windows OS

Documentation Tool: Microsoft Word

<img width="900" height="496" alt="image" src="https://github.com/user-attachments/assets/0807a445-0bd2-4c13-971c-7a8a54354695" />

