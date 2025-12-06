public class Book {
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isIssued = false; // Initially not issued
    }

    // Getters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }

    // Issue book
    public void issueBook() { isIssued = true; }

    // Return book
    public void returnBook() { isIssued = false; }
}
