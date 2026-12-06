import java.util.Scanner;

public class LibraryBookSystem {

    static int[] bookIDs = {104, 101, 103, 102};

    static String[] bookNames = {
        "Java",
        "Database",
        "Networking",
        "Programming"
    };

    static int count = 4;

    // Display all books
    static void displayBooks() {
        System.out.println("\n--- Available Books ---");

        if (count == 0) {
            System.out.println("No books available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(
                "Book ID: " + bookIDs[i]
                + " | Book Name: " + bookNames[i]
            );
        }
    }

    // Add a new book
    static void addBook(Scanner sc) {

        if (count == bookIDs.length) {
            System.out.println("Book storage is full.");
            return;
        }

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (searchBook(id) != -1) {
            System.out.println("This Book ID already exists.");
            return;
        }

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        bookIDs[count] = id;
        bookNames[count] = name;
        count++;

        System.out.println("Book added successfully.");
    }

    // Linear Search
    static int searchBook(int id) {

        for (int i = 0; i < count; i++) {
            if (bookIDs[i] == id) {
                return i;
            }
        }

        return -1;
    }

    // Search and display a book
    static void findBook(Scanner sc) {

        System.out.print("Enter Book ID to search: ");
        int id = sc.nextInt();

        int index = searchBook(id);

        if (index != -1) {
            System.out.println("Book Found!");
            System.out.println("Book ID: " + bookIDs[index]);
            System.out.println("Book Name: " + bookNames[index]);
        } else {
            System.out.println("Book not found.");
        }
    }

    // Bubble Sort
    static void sortBooks() {

        for (int i = 0; i < count - 1; i++) {

            for (int j = 0; j < count - i - 1; j++) {

                if (bookIDs[j] > bookIDs[j + 1]) {

                    int tempID = bookIDs[j];
                    bookIDs[j] = bookIDs[j + 1];
                    bookIDs[j + 1] = tempID;

                    String tempName = bookNames[j];
                    bookNames[j] = bookNames[j + 1];
                    bookNames[j + 1] = tempName;
                }
            }
        }

        System.out.println("Books sorted by ID successfully.");
        displayBooks();
    }

    // Recursion: Count books
    static int countBooks(int n) {

        if (n == 0) {
            return 0;
        }

        return 1 + countBooks(n - 1);
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== LIBRARY BOOK SYSTEM =====");
            System.out.println("1. Display All Books");
            System.out.println("2. Add a Book");
            System.out.println("3. Search a Book");
            System.out.println("4. Sort Books by ID");
            System.out.println("5. Count Total Books (Recursion)");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayBooks();
                    break;

                case 2:
                    addBook(sc);
                    break;

                case 3:
                    findBook(sc);
                    break;

                case 4:
                    sortBooks();
                    break;

                case 5:
                    System.out.println(
                        "Total number of books: "
                        + countBooks(count)
                    );
                    break;

                case 6:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}