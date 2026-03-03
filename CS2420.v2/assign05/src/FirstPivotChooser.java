import java.util.ArrayList;

/**
 * Class that implements PivotChooser to return the first index value as the pivot
 *
 * @author Noah Stremme and Dakota Potter
 * @version 10/2/2024
 */
public class FirstPivotChooser <E extends Comparable<? super E>> implements PivotChooser<E> {

    /**
     * Returns the first index value as the pivot
     *
     * @param list - list containing a portion to be sorted
     * @param leftIndex - position of first item in the sublist to be sorted
     * @param rightIndex - position of the last item in the sublist to be sorted
     * @return - the left index value
     */
    @Override
    public int getPivotIndex(ArrayList<E> list, int leftIndex, int rightIndex) {
        return leftIndex;
    }
}
