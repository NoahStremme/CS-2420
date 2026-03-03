package assign03;

import java.util.Comparator;
import java.util.NoSuchElementException;

public class SortedArrayList<E> implements SortedList<E> {

    private E[] array;
    private int size;
    private Comparator<? super E> comparator;

    @SuppressWarnings("unchecked")
    public SortedArrayList() {
        this.array = (E[]) new Object[10];
        this.size = 0;
        this.comparator = null;
    }

    @SuppressWarnings("unchecked")
    public SortedArrayList(Comparator<? super E> comparator) {
        this.array = (E[]) new Object[10];
        this.size = 0;
        this.comparator = comparator;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void clear() {
        this.array = (E[]) new Object[10];
        this.size = 0;
    }

    @Override
    public boolean contains(E element) {
        return binarySearch(element) >= 0;
    }

    @Override
    public int countEntries(Object target) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'countEntries'");
    }

    @Override
    public void insert(Object element) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'insert'");
    }

    @Override
    public boolean isEmpty() {
        if (this.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override
    public E max() throws NoSuchElementException {
        if (this.isEmpty()) {
            throw new NoSuchElementException("This sorted array list is empty.");
        }

        return array[size() - 1];
    }

    @Override
    public E median() throws NoSuchElementException {
        if (this.isEmpty()) {
            throw new NoSuchElementException("This sorted array list is empty.");
        }

        return array[(int) Math.ceil((double) size() / 2)];
    }

    @Override
    public E min() throws NoSuchElementException {
        if (this.isEmpty()) {
            throw new NoSuchElementException("This sorted array list is empty.");
        }

        return array[0];
    }

    @Override
    public int size() {
        return this.size();
    }

    @Override
    public Object[] toArray() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'toArray'");
    }

    private int binarySearch(E target) {

        int low = 0;
        int high = size - 1;

        while(low <= high) {
            int mid = low + (high - low) / 2;

            int cmp = compare(array[mid], target);

            if (cmp == 0) {
                return mid;
            }
            else if (cmp < 0) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }
        return -1 * (low + 1);
    }
    
    @SuppressWarnings("unchecked")
    private int compare(E o1, E o2) {
        if (comparator != null) {
            return comparator.compare(o1, o2);
        }
        else {
            return ((Comparable<? super E>) o1).compareTo(o2);
        }
    }
}
