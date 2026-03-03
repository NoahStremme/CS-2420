package lab01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiffUtilTest {

    @Test
    public void testAllSameNum() {
        int arr[] = new int[] { 3, 3, 3 };
        assertEquals(0, DiffUtil.findSmallestDiff(arr));
    }

    @Test
    public void testNegAndPos() {
        int arr[] = new int[] { 52, 4, -8, 0, -17 };
        assertEquals(4, DiffUtil.findSmallestDiff(arr));
    }

    @Test
    public void testTooSmallArray() {
        int arr[] = new int[0];
        assertThrows(IllegalArgumentException.class, () -> { DiffUtil.findSmallestDiff(arr); });
    }

    @Test
    public void testLargeNumbers() {
        int arr[] = new int[] { 1000, 5324, 2421, 64335, 10000 };
        assertEquals(1421, DiffUtil.findSmallestDiff(arr));
    }
}