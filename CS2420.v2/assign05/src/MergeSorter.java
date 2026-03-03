import java.util.ArrayList;


/**
 * Class sorts a given list of values with merge sort until the threshold value is reached, switching the sorting
 * method to insertion sort.
 *
 * @author Noah Stremme and Dakota Potter
 * @version 10/2/2024
 */
public class MergeSorter<E extends Comparable<? super E>> implements Sorter<E> {
    int threshold = 10;

    /**
     * Constructor Method for MergeSorter
     *
     * @param threshold - the given value that decides when to switch from merge sort to insertion sort
     * @throws IllegalArgumentException - exception thrown when the threshold is not positive
     */
    public MergeSorter(int threshold) throws IllegalArgumentException {
        if (threshold <= 0) {
            throw new IllegalArgumentException("Threshold must be positive.");
        }
        this.threshold = threshold;
    }

    @Override //Driver Method
    public void sort(ArrayList<E> list) {
        ArrayList<E> temp = new ArrayList<E>(list);
        mergeRecursive(list, temp, 0, list.size() - 1);
    }


    /**
     * Recursively sorts a segment of an array list using the merge sort algorithm. This method
     * splits the list into two halves, recursively sorts each half, and then merges the halves
     * back together. A temporary list is used to assign elements into. This method switches to
     * the insertion sort algorithm when the list reaches a certain threshold.
     *
     * @param list The list to be sorted.
     * @param temp The temporary, pre allocated list which elements will be sorted into.
     * @param low The starting index from which elements will be sorted.
     * @param high The ending index from which elements will be sorted.
     * */
    private void mergeRecursive(ArrayList<E> list, ArrayList<E> temp, int low, int high) {
        if (high - low + 1 <= threshold) {
            insertionSort(list, low, high);
        }
        else if (low < high) {
            int mid = (low + high) / 2;
            mergeRecursive(list, temp, low, mid);
            mergeRecursive(list, temp, mid + 1, high);
            merge(list, temp, low, mid, high);
        }
    }

    /**
     * Merges two sorted segments of an array list into a single, sorted segment. This method
     * assumes that the segments [begin, mid] and [mid + 1, end] are already sorted and merges
     * them into a single, sorted segment in the original list.
     *
     * @param list The list to be sorted.
     * @param temp The temporary, pre allocated list which elements will be sorted into.
     * @param low The starting index from which elements will be sorted.
     * @param mid The middle index representing the halfway point between being and end.
     * @param high The ending index from which elements will be sorted.
     * */
    private void merge(ArrayList<E> list, ArrayList<E> temp, int low, int mid, int high) {
        for (int i = low; i <= high; i++) {
            temp.set(i, list.get(i));
        }

        int i = low;
        int j = mid + 1;
        int k = low;

        while (i <= mid && j <= high) {
            if (temp.get(i).compareTo(temp.get(j)) <= 0){
                list.set(k, temp.get(i));
                i++;
            }
            else {
                list.set(k, temp.get(j));
                j++;
            }
            k++;
        }

        while (i <= mid) {
            list.set(k, temp.get(i));
            k++;
            i++;
        }

    }

    /**
     * Implementation for the insertion sort algorithm for a list containing generic elements
     * based on beginning and ending indices.
     *
     * @param list the list containing generic elements to be sorted.
     * @param low the beginning index from which elements in the list will be compared.
     * @param high the ending index from which elements in the list will be compared.
     * */
    private void insertionSort(ArrayList<E> list, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            E key = list.get(i);
            int j = i - 1;
            while (j >= low && list.get(j).compareTo(key) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }
}
