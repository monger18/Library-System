package org.example;

import org.example.model.Book;
import org.example.model.FacultyUser;
import org.example.model.StudentUser;
import org.example.service.LibraryService;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LibraryService libraryService = new LibraryService();
        Scanner scanner = new Scanner(System.in);
        loadSampleData(libraryService);

        while (true) {
            printMenu();

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        libraryService.displayBook();
                        break;

                    case 2:
                        System.out.print("Enter User ID: ");
                        int userID = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter Book ID: ");
                        int bookID = Integer.parseInt(scanner.nextLine());

                        libraryService.borrowBook(userID, bookID);
                        System.out.println("Book Borrowed successfully!");
                        break;

                    case 3:
                        System.out.print("Enter User ID: ");
                        userID = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter Book ID: ");
                        bookID = Integer.parseInt(scanner.nextLine());

                        libraryService.returnBook(userID, bookID);
                        System.out.println("Book Returned successfully!");
                        break;

                    case 4:
                        System.out.println("Exiting...");
                        scanner.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice.");

                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n =======LIBRARY MENU =======");
        System.out.println("1. View Books");
        System.out.println("2. Borrow Book");
        System.out.println("3. Return Book");
        System.out.println("4. Exit");
        System.out.println("Choose an option: ");
    }

    private static void loadSampleData(LibraryService libraryService) {
        libraryService.addBook(new Book(1, "Java Basics", "James Gosling"));
        libraryService.addBook(new Book(2, "Effective Java", "Joshua Bloch"));

        libraryService.registerUser(new StudentUser(1, "Ravi"));
        libraryService.registerUser(new FacultyUser(2, "Dr. Sharma"));
    }
}