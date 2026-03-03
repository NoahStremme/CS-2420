import java.util.ArrayList;
import java.util.Collections;

/**
 * Class sorts a given list of values using quick sort. In order to do this quick sort utilizes a
 * pivot to partition correctly through the list.
 *
 * @author Noah Stremme and Dakota Potter
 * @version 10/2/2024
 */
public class QuickSorter<E extends Comparable<? super E>> implements Sorter<E> {

    private final PivotChooser<E> chooser;

    /**
     * Constructor method for QuickSorter
     *
     * @param chooser - the given PivotChooser used to find the pivot
     */
    public QuickSorter(PivotChooser<E> chooser) {
        this.chooser = chooser;
    }

    @Override
    public void sort(ArrayList<E> list) {
        quickSort(list, 0, list.size() - 1);
    }

    /**
     * Recursively sorts a segment of an array list using the quick sort algorithm. This method
     * partitions the segment around a pivot point specified by a pivot selection strategy and
     * then is recursively called on the partitions.
     *
     * @param list The list of elements to be sorted.
     * @param low The starting index of the segment to be sorted.
     * @param high The ending index of the segment to be sorted.
     * */
    private void quickSort(ArrayList<E> list, int low, int high) {
        if (low < high) {
            int pivotIndex = chooser.getPivotIndex(list, low, high);
            int partitionIndex = partition(list, low, high, pivotIndex);
            quickSort(list, low, partitionIndex - 1);
            quickSort(list, partitionIndex + 1, high);
        }
    }

    /**
     * Partitions a segment of the array list around a pivot such that elements less than or
     * equal to the pivot are on the left, and elements greater than the pivot are on the right.
     *
     * @param list The list of generic elements to be sorted.
     * @param low The starting index of the segment to be partitioned.
     * @param high The ending index of the segment to be partitioned.
     * @param pivotIndex The pivot element around which to partition the list.
     * @return The index of the pivot after partitioning.
     * */
    private static <E extends Comparable<? super E>> int partition(ArrayList<E> list, int low, int high, int pivotIndex) {
        E pivotValue = list.get(pivotIndex);
        Collections.swap(list, pivotIndex, high);
        int storeIndex = low;
        for (int i = low; i < high; i++) {
            if (list.get(i).compareTo(pivotValue) <= 0) {
                Collections.swap(list, i, storeIndex);
                storeIndex++;
            }
        }
        Collections.swap(list, storeIndex, high);
        return storeIndex;
    }
}
