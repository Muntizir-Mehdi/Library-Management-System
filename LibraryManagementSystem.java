import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;
    boolean isIssued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    void display() {
        System.out.println("ID: " + id + " | Title: " + title + " | Author: " + author + " | Status: " + (isIssued ? "Issued" : "Available"));
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();
        books.add(new Book(1, "Clean Code", "Robert Martin"));
        books.add(new Book(2, "Java Complete Reference", "Herbert Schildt"));

        int choice;
        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter Book ID: ");
                int id = sc.nextInt(); sc.nextLine();
                System.out.print("Enter Title: ");
                String title = sc.nextLine();
                System.out.print("Enter Author: ");
                String author = sc.nextLine();
                books.add(new Book(id, title, author));
                System.out.println("Book Added Successfully!");
            } else if (choice == 2) {
                for (Book b : books) b.display();
            } else if (choice == 3) {
                System.out.print("Enter Title to Search: ");
                String search = sc.nextLine();
                for (Book b : books) {
                    if (b.title.toLowerCase().contains(search.toLowerCase())) b.display();
                }
            } else if (choice == 4) {
                System.out.print("Enter Book ID to Issue: ");
                int id = sc.nextInt();
                for (Book b : books) {
                    if (b.id == id) {
                        if (!b.isIssued) { b.isIssued = true; System.out.println("Book Issued!"); }
                        else System.out.println("Already Issued!");
                    }
                }
            } else if (choice == 5) {
                System.out.print("Enter Book ID to Return: ");
                int id = sc.nextInt();
                for (Book b : books) {
                    if (b.id == id) { b.isIssued = false; System.out.println("Book Returned!"); }
                }
            }
        } while (choice != 6);
        System.out.println("Thanks for using Library System!");
        sc.close();
    }
    }
