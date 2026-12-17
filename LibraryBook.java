class LibraryBook {
    public static int totalBooks = 0;

    public String isbn;
    public String title;
    public String author;

    static {
        System.out.println("Library book management system is ready.");
    }

    public LibraryBook(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    public void displayDetails() {
        System.out.println("ISBN: " + isbn
                + ", Title: " + title
                + ", Author: " + author);
    }
}

public class LibraryDemo {
    public static void main(String[] args) {
        LibraryBook book1 = new LibraryBook("978-0134685991", "Effective Java", "Joshua Bloch");
        LibraryBook book2 = new LibraryBook("978-0596009205", "Head First Java", "Kathy Sierra");
        LibraryBook book3 = new LibraryBook("978-0132350884", "Clean Code", "Robert C. Martin");

        book1.displayDetails();
        book2.displayDetails();
        book3.displayDetails();

        System.out.println("Total books: " + LibraryBook.totalBooks);
    }
}