import java.util.ArrayList;

/**
 * Selects the median value of the first, middle, and last elements of the list as the pivot
 * point to be used in the quick sort algorithm. The aim here is to consider the distribution
 * of the values at the beginning, middle, and end of the given range, reducing the
 * likelihood of worst-case performance.
 *
 * @author Noah Stremme and Dakota Potter
 * @version 10/2/2024
 * */

public class MedianOfThreePivotChooser <E extends Comparable<? super E>> implements PivotChooser<E> {

    /**
     * Finds the median value of the first, middle, and last elements of the list as the pivot point.
     *
     * @param list - list containing a portion to be sorted
     * @param leftIndex - position of first item in the sublist to be sorted
     * @param rightIndex - position of the last item in the sublist to be sorted
     * @return - the chosen pivot
     */
    @Override
    public int getPivotIndex(ArrayList<E> list, int leftIndex, int rightIndex) {
        int mid = leftIndex + (rightIndex - leftIndex) / 2;
        E beginValue = list.get(leftIndex), midValue = list.get(mid), endValue = list.get(rightIndex);

        // Compare begin, mid, and end values to determine median value
        if (beginValue.compareTo(midValue) < 0) {
            if (midValue.compareTo(endValue) < 0) {
                return mid;  // midValue is the median
            } else if (beginValue.compareTo(endValue) < 0) {
                return rightIndex;  // endValue is the median
            } else {
                return leftIndex;  // beginValue is the median
            }
        } else {
            if (beginValue.compareTo(endValue) < 0) {
                return leftIndex;  // beginValue is the median
            } else if (midValue.compareTo(endValue) < 0) {
                return rightIndex;  // endValue is the median
            } else {
                return mid;  // midValue is the median
            }
        }
    }
}

