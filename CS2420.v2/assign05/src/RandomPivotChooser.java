import java.util.ArrayList;
import java.util.Random;

/**
 * Finds a random pivot to be used in quick sort.
 *
 * @author Noah Stremme and Dakota Potter
 * @version 10/2/2024
 **/

public class RandomPivotChooser <E extends Comparable<? super E>> implements PivotChooser<E> {

    /**
     * Selects a random element within the range [left, right] (inclusive) as the pivot point to
     * be used in the quick sort algorithm.
     *
     * @param leftIndex the starting index from the given range.
     * @param rightIndex the ending index from the given range.
     * @return the index of a randomly selected element within the specified range.
     **/

    @Override
    public int getPivotIndex(ArrayList<E> list, int leftIndex, int rightIndex) {
        Random rng = new Random();
        return rng.nextInt(rightIndex - leftIndex) + leftIndex;
    }
}
