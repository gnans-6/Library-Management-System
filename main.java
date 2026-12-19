import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        library library = new library();

        while (true) {

            System.out.println("\n==================================");
            System.out.println("     LIBRARY MANAGEMENT SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");

            System.out.println("==================================");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // Add Book
                case 1:

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    book b = new book(id, title, author);

                    library.addBook(b);

                    break;

                // View All Books
                case 2:

                    System.out.println("\n--- ALL BOOKS ---");

                    library.viewBooks();

                    break;

                // Search Book
                case 3:

                    System.out.print("Enter Book ID to Search: ");
                    int searchId = sc.nextInt();

                    library.searchBook(searchId);

                    break;

                // Update Book
                case 4:

                    System.out.print("Enter Book ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Book Title: ");
                    String newTitle = sc.nextLine();

                    System.out.print("Enter New Author Name: ");
                    String newAuthor = sc.nextLine();

                    library.updateBook(updateId, newTitle, newAuthor);

                    break;

                // Delete Book
                case 5:

                    System.out.print("Enter Book ID to Delete: ");
                    int deleteId = sc.nextInt();

                    library.deleteBook(deleteId);

                    break;

                // Issue Book
                case 6:

                    System.out.print("Enter Book ID to Issue: ");
                    int issueId = sc.nextInt();

                    library.issueBook(issueId);

                    break;

                // Return Book
                case 7:

                    System.out.print("Enter Book ID to Return: ");
                    int returnId = sc.nextInt();

                    library.returnBook(returnId);

                    break;

                // Exit
                case 8:

                    System.out.println("Thank you for using Library Management System!");

                    sc.close();

                    return;

                default:

                    System.out.println("Invalid choice! Please try again.");

            }

        }

    }

}