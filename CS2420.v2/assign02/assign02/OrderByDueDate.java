package assign02;

import java.util.Comparator;

/**
 * This class defines a custom comparison for library books, using due date.
 * 
 * @author CS 2420 course staff
 * @version August 29, 2024
 */
public class OrderByDueDate<Type> implements Comparator<LibraryBookGeneric<Type>> {

    /**
     * Compares two library books, using due date.
     * 
     * @return positive integer if the first library book's due date is later, 
     *         negative integer if the first library book's due date is earlier,
     *         0 if the due dates are the same
     */
    public int compare(LibraryBookGeneric<Type> firstBook, LibraryBookGeneric<Type> secondBook) {
        if (firstBook.getDueDate().before(secondBook.getDueDate()))
            return -1;
        if (firstBook.getDueDate().after(secondBook.getDueDate()))
            return 1;
        return 0;
    }
}