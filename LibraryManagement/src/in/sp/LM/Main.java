package in.sp.LM;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook(new Book("Java Basics", "James Gosling"));
        library.addBook(new Book("OOP Concepts", "Bjarne Stroustrup"));

        User user1 = new User("Adarsh", 101);

        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n1. Show Books\n2. Issue Book\n3. Return Book\n4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> library.showBooks();
                case 2 -> {
                    System.out.print("Enter book title to issue: ");
                    String t = sc.nextLine();
                    library.issueBook(t);
                }
                case 3 -> {
                    System.out.print("Enter book title to return: ");
                    String t = sc.nextLine();
                    library.returnBook(t);
                }
                case 4 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 4);

        sc.close();
    }
}
