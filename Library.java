import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    // Add Book
    public void addBook(Book book) { books.add(book); }

    // Add Member
    public void addMember(Member member) { members.add(member); }

    // Display Books
    public void displayBooks() {
        System.out.println("\nBooks in Library:");
        for (Book book : books) {
            String status = book.isIssued() ? "Issued" : "Available";
            System.out.println("Title: " + book.getTitle() + ", Author: " + book.getAuthor() + ", Status: " + status);
        }
    }

    // Display Members
    public void displayMembers() {
        System.out.println("\nLibrary Members:");
        for (Member member : members) {
            System.out.println("ID: " + member.getMemberId() + ", Name: " + member.getName());
        }
    }

    // Issue Book
    public void issueBook(String bookTitle) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(bookTitle)) {
                if (!book.isIssued()) {
                    book.issueBook();
                    System.out.println("Book issued successfully!");
                    return;
                } else {
                    System.out.println("Book is already issued.");
                    return;
                }
            }
        }
        System.out.println("Book not found.");
    }

    // Return Book
    public void returnBook(String bookTitle) {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(bookTitle)) {
                if (book.isIssued()) {
                    book.returnBook();
                    System.out.println("Book returned successfully!");
                    return;
                } else {
                    System.out.println("Book was not issued.");
                    return;
                }
            }
        }
        System.out.println("Book not found.");
    }
}
