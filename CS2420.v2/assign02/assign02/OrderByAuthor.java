package assign02;

import java.util.Comparator;

/**
 * This class defines a custom comparison for library books, using author surname.
 * If the author surnames are the same, the comparison is done using the book title.
 * 
 * @author Noah Stremme
 * @version August 29, 2024
 */
public class OrderByAuthor<Type> implements Comparator<LibraryBookGeneric<Type>> {

    /**
     * Compares two library books, using author surname.
     * If the author surnames are the same, the comparison is done using the book title.
     * 
     * @return negative integer if the first library book's author surname is lexicographically smaller,
     *         positive integer if the first library book's author surname is lexicographically larger,
     *         0 if the author surnames are the same and the book titles are the same.
     */
    public int compare(LibraryBookGeneric<Type> firstBook, LibraryBookGeneric<Type> secondBook) {
        String author1 = firstBook.getAuthorSurname();
        String author2 = secondBook.getAuthorSurname();
        
        for (int i = 0; i < Math.min(author1.length(), author2.length()); i++) {
            if (author1.charAt(i) < author2.charAt(i))
                return -1;
            if (author1.charAt(i) > author2.charAt(i))
                return 1;
        }
        
        if (author1.length() < author2.length())
            return -1;
        if (author1.length() > author2.length())
            return 1;
        
        return 0;
    }
}