import java.util.*;

class Book {
    int id;
    String title;
    boolean issued = false;

    Book(int id, String title) {
        this.id = id;
        this.title = title;
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        books.add(new Book(1, "Java Programming"));
        books.add(new Book(2, "Python Basics"));
        books.add(new Book(3, "Data Structures"));

        int choice;

        do {
            System.out.println("\n1.View Books");
            System.out.println("2.Issue Book");
            System.out.println("3.Return Book");
            System.out.println("4.Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                for (Book b : books) {
                    System.out.println(
                        b.id + " " + b.title + " - " +
                        (b.issued ? "Issued" : "Available")
                    );
                }
            } else if (choice == 2 || choice == 3) {
                System.out.print("Enter book ID: ");
                int id = sc.nextInt();

                Book selected = null;

                for (Book b : books) {
                    if (b.id == id) {
                        selected = b;
                        break;
                    }
                }

                if (selected == null) {
                    System.out.println("Book not found!");
                } else if (choice == 2) {
                    if (selected.issued) {
                        System.out.println("Already issued!");
                    } else {
                        selected.issued = true;
                        System.out.println("Book issued successfully!");
                    }
                } else {
                    if (!selected.issued) {
                        System.out.println("Book was not issued!");
                    } else {
                        selected.issued = false;
                        System.out.println("Book returned successfully!");
                    }
                }
            } else if (choice == 4) {
                System.out.println("Thank you!");
            } else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
