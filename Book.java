public class Book {

    // Fields (State)
    public String isbn;
    public String title;
    public String author;
    public double price;
    public int publicationYear;

    // Parameterized Constructor
    public Book(String isbn, String title, String author, double price, int publicationYear) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
        this.publicationYear = publicationYear;
    }

    // Default Constructor
    public Book() {
        this("000-0-0000-0000-0", "Unknown", "Unknown", 0.0, 1990);
    }

    // Methods (Behaviors)
    // Get book details
    public String getDetails() {
        return String.format("[%s] %s by %s (%d) - %.1f", isbn, title, author, publicationYear, price);
    }

    // Update book price (only if positive)
    public void updatePrice(double newPrice) {
        if (newPrice >= 0) {
            price = newPrice;
        }
    }

    // Compare with another book
    public boolean isSameBook(Book otherBook) {
        return otherBook != null && isbn.equals(otherBook.isbn);
    }

}
