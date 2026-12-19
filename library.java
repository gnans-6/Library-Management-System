import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class library {

    // Add Book
    public void addBook(book newBook) {

        String sql = "INSERT INTO books (book_id, title, author, is_available) VALUES (?, ?, ?, ?)";

        try (Connection con = dbconnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setInt(1, newBook.getBookId());
                pst.setString(2, newBook.getTitle());
                pst.setString(3, newBook.getAuthor());
                pst.setBoolean(4, newBook.isAvailable());

                pst.executeUpdate();

                System.out.println("Book added successfully!");

            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                System.out.println("Book ID already exists!");
            } else {
                System.out.println("Error adding book: " + e.getMessage());
            }

        }

    }


    // View All Books
    public void viewBooks() {

        String sql = "SELECT * FROM books";

        try (Connection con = dbconnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql);
                 ResultSet rs = pst.executeQuery()) {

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("\nBook ID: " + rs.getInt("book_id"));
                    System.out.println("Title: " + rs.getString("title"));
                    System.out.println("Author: " + rs.getString("author"));
                    System.out.println("Available: " + rs.getBoolean("is_available"));

                    System.out.println("--------------------");

                }

                if (!found) {
                    System.out.println("No books available!");
                }

            }

        } catch (SQLException e) {

            System.out.println("Error viewing books: " + e.getMessage());

        }

    }


    // Search Book
    public void searchBook(int bookId) {

        String sql = "SELECT * FROM books WHERE book_id = ?";

        try (Connection con = dbconnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setInt(1, bookId);

                try (ResultSet rs = pst.executeQuery()) {

                    if (rs.next()) {

                        System.out.println("\n--- Book Found ---");

                        System.out.println("Book ID: " + rs.getInt("book_id"));
                        System.out.println("Title: " + rs.getString("title"));
                        System.out.println("Author: " + rs.getString("author"));
                        System.out.println("Available: " + rs.getBoolean("is_available"));

                    } else {

                        System.out.println("Book Not Found!");

                    }

                }

            }

        } catch (SQLException e) {

            System.out.println("Error searching book: " + e.getMessage());

        }

    }


    // Update Book
    public void updateBook(int bookId, String newTitle, String newAuthor) {

        String sql = "UPDATE books SET title = ?, author = ? WHERE book_id = ?";

        try (Connection con = dbconnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, newTitle);
                pst.setString(2, newAuthor);
                pst.setInt(3, bookId);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    System.out.println("Book updated successfully!");
                } else {
                    System.out.println("Book Not Found!");
                }

            }

        } catch (SQLException e) {

            System.out.println("Error updating book: " + e.getMessage());

        }

    }


    // Delete Book
    public void deleteBook(int bookId) {

        String sql = "DELETE FROM books WHERE book_id = ?";

        try (Connection con = dbconnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setInt(1, bookId);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    System.out.println("Book deleted successfully!");
                } else {
                    System.out.println("Book Not Found!");
                }

            }

        } catch (SQLException e) {

            System.out.println("Error deleting book: " + e.getMessage());

        }

    }


    // Issue Book
    public void issueBook(int bookId) {

        String sql = "UPDATE books SET is_available = FALSE WHERE book_id = ? AND is_available = TRUE";

        try (Connection con = dbconnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setInt(1, bookId);

                int rows = pst.executeUpdate();

                if (rows > 0) {

                    System.out.println("Book issued successfully!");

                } else {

                    Boolean available = getAvailability(con, bookId);

                    if (available == null) {
                        System.out.println("Book Not Found!");
                    } else {
                        System.out.println("Book is already issued!");
                    }

                }

            }

        } catch (SQLException e) {

            System.out.println("Error issuing book: " + e.getMessage());

        }

    }


    // Return Book
    public void returnBook(int bookId) {

        String sql = "UPDATE books SET is_available = TRUE WHERE book_id = ? AND is_available = FALSE";

        try (Connection con = dbconnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setInt(1, bookId);

                int rows = pst.executeUpdate();

                if (rows > 0) {

                    System.out.println("Book returned successfully!");

                } else {

                    Boolean available = getAvailability(con, bookId);

                    if (available == null) {
                        System.out.println("Book Not Found!");
                    } else {
                        System.out.println("Book is already available!");
                    }

                }

            }

        } catch (SQLException e) {

            System.out.println("Error returning book: " + e.getMessage());

        }

    }


    // Check Book Availability
    private Boolean getAvailability(Connection con, int bookId) throws SQLException {

        String sql = "SELECT is_available FROM books WHERE book_id = ?";

        try (PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, bookId);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {
                    return rs.getBoolean("is_available");
                }

                return null;

            }

        }

    }

}