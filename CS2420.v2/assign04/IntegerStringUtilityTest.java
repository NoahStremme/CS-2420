package assign04;

import static org.junit.jupiter.api.Assertions.*;
import static assign04.IntegerStringUtility.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import assign04.IntegerStringUtility.StringNumericalValueComparator;
import assign04.IntegerStringUtility.StringSimilarityComparator;
import assign04.IntegerStringUtility.StringSimilarityGroupComparator;

import java.util.NoSuchElementException;
import java.util.Comparator;


/**
 * Test class for methods in the IntegerStringUtility class
 * 
 * @author Noah Stremme
 * @version September 19, 2024
 */
public class IntegerStringUtilityTest {
    
    private StringNumericalValueComparator numericalComparator;
    private StringSimilarityComparator similarityComparator;
    private StringSimilarityGroupComparator groupComparator;


    @BeforeEach
    void setUp() {
        numericalComparator = new StringNumericalValueComparator();
        similarityComparator = new StringSimilarityComparator();
        groupComparator = new StringSimilarityGroupComparator();
    }

    @Test
    void testInsertionSort() {
        Integer[] arr = {256, 3, 98, 12, -1};
        Integer[] sorted = {-1, 3, 12, 98, 256};
        insertionSort(arr, Comparator.naturalOrder());
        assertArrayEquals(sorted, arr);
    }

    @Test
    void testInsertionSortEmpty() {
        String[] arr = {};
        insertionSort(arr, Comparator.naturalOrder());
        assertArrayEquals(new String[] {}, arr);
    }

    @Test
    public void testFindMaxWithIntegers() {
        Integer[] arr = {1, 4, 2, 5, 3};
        Integer max = IntegerStringUtility.findMax(arr, Comparator.naturalOrder());
        assertEquals(5, max);
    }

    @Test
    public void testFindMaxWithStrings() {
        String[] arr = {"caramel", "detention", "apple", "banana"};
        String max = IntegerStringUtility.findMax(arr, Comparator.naturalOrder());
        assertEquals("detention", max);
    }

    @Test
    public void testFindMaxWithEmptyArray() {
        Integer[] arr = {};
        assertThrows(NoSuchElementException.class, () -> {
            IntegerStringUtility.findMax(arr, Comparator.naturalOrder());
        });
    }

    @Test
    public void testCompareEqualStringNumericalValue() {
        assertEquals(0, numericalComparator.compare("0010", "10"));
        assertEquals(0, numericalComparator.compare("000", "0"));
        assertEquals(0, numericalComparator.compare("123", "123"));
    }

    @Test
    public void testCompareDifferentLengthStringNumericalValue() {
        assertTrue(numericalComparator.compare("10", "2") > 0);
        assertTrue(numericalComparator.compare("2", "10") < 0);
        assertTrue(numericalComparator.compare("0003", "20") < 0);
    }

    @Test
    public void testCompareSameLengthStringNumericalValue() {
        assertTrue(numericalComparator.compare("10", "11") < 0);
        assertTrue(numericalComparator.compare("11", "10") > 0);
        assertTrue(numericalComparator.compare("123", "124") < 0);
    }

    @Test
    public void testCompareWithLeadingZeroStringNumericalValue() {
        assertTrue(numericalComparator.compare("0010", "0002") > 0);
        assertTrue(numericalComparator.compare("0002", "0010") < 0);
        assertTrue(numericalComparator.compare("0003", "0003") == 0);
    }

    @Test
    public void testCompareEqualStringSimilarity() {
        assertEquals(0, similarityComparator.compare("abc", "abc"));
    }

    @Test
    public void testCompareDifferentLengthStringSimilarity() {
        assertTrue(similarityComparator.compare("abc", "abcd") < 0);
        assertTrue(similarityComparator.compare("abcd", "abc") > 0);
    }

    @Test
    public void testCompareSameLengthDifferentStringSimilarity() {
        assertTrue(similarityComparator.compare("abc", "abd") < 0);
        assertTrue(similarityComparator.compare("abd", "abc") > 0);
        assertTrue(similarityComparator.compare("123", "124") < 0);
    }

    @Test
    public void testCompareEqualStringArraysGroup() {
        assertEquals(0, groupComparator.compare(new String[]{"abc", "def"}, new String[]{"abc", "def"}));
        assertEquals(0, groupComparator.compare(new String[]{"123", "456"}, new String[]{"123", "456"}));
    }

    @Test
    public void testCompareDifferentLengthStringArraysGroup() {
        assertTrue(groupComparator.compare(new String[]{"abc"}, new String[]{"abc", "def"}) < 0);
        assertTrue(groupComparator.compare(new String[]{"a"}, new String[]{"a", "b"}) < 0);
    }

    @Test
    public void testCompareSameLengthDifferentStringArraysGroup() {
        assertTrue(groupComparator.compare(new String[]{"abc", "def"}, new String[]{"abc", "deg"}) < 0);
        assertTrue(groupComparator.compare(new String[]{"abc", "deg"}, new String[]{"abc", "def"}) > 0);
        assertTrue(groupComparator.compare(new String[]{"123", "456"}, new String[]{"123", "457"}) < 0);
    }

    @Test
    public void testFindMaximumSimilarityGroup() {
        int[] arr = {123, 321, 213, 456, 654, 789};
        String[] expected = {"123", "321", "213"};
        String[] result = IntegerStringUtility.findMaximumSimilarityGroup(arr);
        assertArrayEquals(expected, result);
    }

    @Test
    public void testFindMaximumSimilarityGroupSingleElement() {
        int[] arr = {123};
        String[] expected = {"123"};
        String[] result = IntegerStringUtility.findMaximumSimilarityGroup(arr);
        assertArrayEquals(expected, result);
    }

    @Test
    public void testFindMaximumSimilarityGroupEmptyArray() {
        int[] arr = {};
        assertThrows(NoSuchElementException.class, () -> {
            IntegerStringUtility.findMaximumSimilarityGroup(arr);
        });
    }
}
