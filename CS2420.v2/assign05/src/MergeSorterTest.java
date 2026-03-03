import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
class MergeSorterTest {

    @Test
    public void testMergesort() {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5));
        ArrayList<Integer> sortedList = new ArrayList<>(list);
        Collections.sort(sortedList);
        MergeSorter<Integer> sort = new MergeSorter<>(2);
        sort.sort(list);
        assertEquals(sortedList, list);
    }
  
}