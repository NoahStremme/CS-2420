package assign02;

import java.util.GregorianCalendar;

/**
 * This class represents a library book, which extends the Book class
 * and includes additional information about the patron and due date.
 * 
 * @author Noah Stremme
 * @version August 29, 2024
 */
public class LibraryBook extends Book {
    
    private int patron;
    private GregorianCalendar dueDate;

    /**
     * Creates a library book from the given ISBN, author, title, patron, and due date.
     * 
     * @param isbn - unique id for this book
     * @param authorSurname - last name for this book's author
     * @param authorOtherName - rest of name for this book's author
     * @param title - title for this book
     * @param patron - patron for this library book
     * @param dueDate - due date for this library book
     */
    public LibraryBook(long isbn, String authorSurname, String authorOtherName, String title, int patron, GregorianCalendar dueDate) {
        super(isbn, authorSurname, authorOtherName, title);
        this.patron = patron;
        this.dueDate = dueDate;
    }

    /**
     * Creates a library book from the given ISBN, author, and title.
     * 
     * @param isbn - unique id for this book
     * @param authorSurname - last name for this book's author
     * @param authorOtherName - rest of name for this book's author
     * @param title - title for this book
     */
    public LibraryBook(long isbn, String authorSurname, String authorOtherName, String title) {
        super(isbn, authorSurname, authorOtherName, title);
        this.patron = -1; // Default value
        this.dueDate = null; // Default value
    }

    /**
     * Gets the patron of the library book.
     * 
     * @return patron of the library book
     */
    public int getPatron() {
        return this.patron;
    }

    /**
     * Gets due date of library book.
     * 
     * @return due date of this library book
     */
    public GregorianCalendar getDueDate() {
        return this.dueDate;
    }

    /**
     * Checks out library book to a patron with a due date.
     * 
     * @param patron - the patron checking out the book
     * @param dueDate - the due date for the book
     */
    public void checkOut(int patron, GregorianCalendar dueDate) {
        this.patron = patron;
        this.dueDate = dueDate;
    }

    /**
     * Checks in library book, making it available for others.
     */
    public void checkIn() {
        this.patron = -1; // Reset patron to indicate no patron
        this.dueDate = null; // Reset due date to indicate no due date
    }
}