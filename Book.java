public class Book {
    private String title;
    private String author;
    private int bookId;
    private boolean isIssued;

    // Constructor
    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    // Getters
    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }

    // Setters
    public void setIssued(boolean issued) { isIssued = issued; }

    // Display Book Info
    public void displayBook() {
        System.out.println("ID: " + bookId + " | Title: " + title + " | Author: " + author + " | Issued: " + isIssued);
    }
}