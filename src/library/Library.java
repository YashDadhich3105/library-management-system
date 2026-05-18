package library;

import java.sql.*;
import java.util.Scanner;

public class Library {
    Scanner sc = new Scanner(System.in);

    
    void addBook() {
        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Book ID: ");
            int id = sc.nextInt(); sc.nextLine();

            System.out.print("Enter Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Author: ");
            String author = sc.nextLine();

            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();

            String query = "INSERT INTO books (id, title, author, quantity) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, title);
            ps.setString(3, author);
            ps.setInt(4, qty);

            ps.executeUpdate();
            System.out.println("✅ Book Added!");

        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    
    void viewBooks() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM books")) {

            System.out.println("\n--- Book List ---");
            System.out.println("ID\tTitle\t\tAuthor\t\tQty");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "\t" +
                        rs.getString("title") + "\t\t" +
                        rs.getString("author") + "\t\t" +
                        rs.getInt("quantity")
                );
            }

        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    
    void addUser() {
        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter User ID: ");
            int id = sc.nextInt(); sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            String query = "INSERT INTO users (id, name) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);

            ps.executeUpdate();
            System.out.println("✅ User Added!");

        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    
    void viewUsers() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM users")) {

            System.out.println("\n--- User List ---");
            System.out.println("ID\tName");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "\t" +
                        rs.getString("name")
                );
            }

        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    
    void issueBook() {
        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter User ID: ");
            int userId = sc.nextInt();

            System.out.print("Enter Book ID: ");
            int bookId = sc.nextInt();

            
            PreparedStatement check = con.prepareStatement("SELECT quantity FROM books WHERE id=?");
            check.setInt(1, bookId);
            ResultSet rs = check.executeQuery();

            if (rs.next() && rs.getInt("quantity") > 0) {

                
                PreparedStatement update = con.prepareStatement(
                        "UPDATE books SET quantity = quantity - 1 WHERE id=?");
                update.setInt(1, bookId);
                update.executeUpdate();

                
                PreparedStatement issue = con.prepareStatement(
                        "INSERT INTO issued_books (user_id, book_id) VALUES (?, ?)");
                issue.setInt(1, userId);
                issue.setInt(2, bookId);
                issue.executeUpdate();

                System.out.println("✅ Book Issued!");

            } else {
                System.out.println("❌ Book not available!");
            }

        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage());
        }
    }

    
    void returnBook() {
        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter User ID: ");
            int userId = sc.nextInt();

            System.out.print("Enter Book ID: ");
            int bookId = sc.nextInt();

            
            PreparedStatement delete = con.prepareStatement(
                    "DELETE FROM issued_books WHERE user_id=? AND book_id=?");
            delete.setInt(1, userId);
            delete.setInt(2, bookId);

            int rows = delete.executeUpdate();

            if (rows > 0) {

                
                PreparedStatement update = con.prepareStatement(
                        "UPDATE books SET quantity = quantity + 1 WHERE id=?");
                update.setInt(1, bookId);
                update.executeUpdate();

                System.out.println("✅ Book Returned!");

            } else {
                System.out.println("❌ No record found!");
            }

        } catch (Exception e) {
            System.out.println("❌ " + e.getMessage());
        }
    }
}