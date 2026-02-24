import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Add User");
            System.out.println("3. View Books");
            System.out.println("4. View Users");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch(choice) {
                case 1:
                    System.out.print("Enter Book ID: "); int bookId = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Title: "); String title = sc.nextLine();
                    System.out.print("Enter Author: "); String author = sc.nextLine();
                    library.addBook(new Book(bookId, title, author));
                    System.out.println("Book added!");
                    break;
                case 2:
                    System.out.print("Enter User ID: "); int userId = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Name: "); String name = sc.nextLine();
                    library.addUser(new User(userId, name));
                    System.out.println("User added!");
                    break;
                case 3:
                    library.viewBooks();
                    break;
                case 4:
                    library.viewUsers();
                    break;
                case 5:
                    System.out.print("Enter Book ID to issue: "); int issueId = sc.nextInt();
                    library.issueBook(issueId);
                    break;
                case 6:
                    System.out.print("Enter Book ID to return: "); int returnId = sc.nextInt();
                    library.returnBook(returnId);
                    break;
                case 7:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice != 7);
    }
}