package assign04;

import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Arrays;

/**
 * This class provides utility methods for sorting and comparing 
 * Integer values as well as groups of strings.
 * 
 * @author Noah Stremme
 * @version September 19, 2024
 */
public class IntegerStringUtility {
    
    /**
     * Sorts the given array using insertion sort.
     * 
     * @param arr the static array of generic elements
     * @param cmp the comparator object that dictates the sorting.
     * */
    public static <E> void insertionSort(E[] arr, Comparator<? super E> cmp) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            E key = arr[i];
            int j = i - 1;

            while (j >= 0 && cmp.compare(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    /**
     * Finds the maximum element in an array
     * 
     * @param <E> - The generic type of the elements in the array
     * @param arr - The array of elements to search through
     * @param cmp - The comparator object used to determine the order of element
     * @return - The maximum element in the array
     * @throws NoSuchElementException - Throws exception if the arr is empty or null
     */
    public static <E> E findMax(E[] arr, Comparator<? super E> cmp) throws NoSuchElementException{
        if (arr.length == 0 || arr == null) {
            throw new NoSuchElementException("Array is empty");
        }

        E[] copy = arr.clone();
        insertionSort(copy, cmp);
        return copy[copy.length - 1];
    }


    /**
     * Groups similar elements in an array of strings
     * 
     * @param arr - The array of strings
     * @return - A 2D array of strings where each row is a group of similar strings
     */
    public static String[][] getSimilarityGroups(String[] arr) {
        if (arr == null || arr.length == 0) {
            return new String[0][0];
        }

        String[] sorted = arr.clone();
        insertionSort(sorted, new StringSimilarityComparator());

        String[][] groups = new String[sorted.length][];
        int groupIndex = 0;

        for (int i = 0; i < sorted.length; i++) {
            int size = 1;

            while (i + size < sorted.length && new StringSimilarityComparator().compare(sorted[i], sorted[i + size]) == 0) {
                size++;
            }

            groups[groupIndex] = Arrays.copyOfRange(sorted, i, i + size);
            i += size - 1;
            groupIndex++;
        }

        return Arrays.copyOf(groups, groupIndex);
    }

    /**
     * Finds the maximum similarity group in an array
     * 
     * @param arr - The array of integers
     * @return - The maximum similarity group as an array of strings
     * @throws NoSuchElementException - Throws exception if the input array is empty or null
     */
    public static String[] findMaximumSimilarityGroup(int[] arr) throws NoSuchElementException {
        if (arr == null || arr.length == 0) {
            throw new NoSuchElementException("Array is empty");
        }

        String[] stringArr = new String[arr.length];
        for (int i = 0; i < arr.length; i++) {
            stringArr[i] = Integer.toString(arr[i]);
        }

        String[][] similarityGroups = getSimilarityGroups(stringArr);

        return findMax(similarityGroups, new StringSimilarityGroupComparator());
    }

    /** 
    * A comparator that compares strings representing positive int values
    */
    public static class StringNumericalValueComparator implements Comparator<String> {
        @Override
        public int compare(String o1, String o2) {
            
            o1 = removeLeadingZeros(o1);
            o2 = removeLeadingZeros(o2);

            if (o1.length() != o2.length())
                return Integer.compare(o1.length(), o2.length()); 
            
            return o1.compareTo(o2);
        }

        private String removeLeadingZeros(String s) {
            int i = 0;
            while (i < s.length() && s.charAt(i) == '0') {
                i++;
            }
            return s.substring(i);
        }
    }

    /**
     * A comparator that compares strings based on similarity
     */
    public static class StringSimilarityComparator implements Comparator<String> {
        @Override
        public int compare(String o1, String o2) {
            if (o1.length() != o2.length()) {
                return Integer.compare(o1.length(), o2.length());
            }

            Character[] o1Chars = toCharacterArray(o1);
            Character[] o2Chars = toCharacterArray(o2);

            insertionSort(o1Chars, Comparator.naturalOrder());
            insertionSort(o2Chars, Comparator.naturalOrder());

            return Arrays.compare(o1Chars, o2Chars);
        }

        private Character[] toCharacterArray(String s) {
            Character[] charArr = new Character[s.length()];
            for (int i = 0; i < s.length(); i++) {
                charArr[i] = s.charAt(i);
            }
            return charArr;
        }
    }

    /**
     * A comparator that compares groups of similar strings based on their siz and max element
     */
    public static class StringSimilarityGroupComparator implements Comparator<String[]> {
        
        @Override
        public int compare(String[] group1, String[] group2) {
            if (group1.length != group2.length) {
                return Integer.compare(group1.length, group2.length);
            }
    
            String max1 = findMax(group1, new StringNumericalValueComparator());
            String max2 = findMax(group2, new StringNumericalValueComparator());
            return max1.compareTo(max2);
        }
    }
}
