import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class QuickSorterTest {

    @Test
    void quickSortMedianOfThree() {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5));
        ArrayList<Integer> sortedList = new ArrayList<>(list);
        Collections.sort(sortedList);
        PivotChooser<Integer> MedianOfThreePivotChooser = new MedianOfThreePivotChooser<>();
        QuickSorter<Integer> sort = new QuickSorter<>(MedianOfThreePivotChooser);
        sort.sort(list);
        assertEquals(sortedList, list);
    }

    @Test
    void quickSortRandom() {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5));
        ArrayList<Integer> sortedList = new ArrayList<>(list);
        Collections.sort(sortedList);
        PivotChooser<Integer> RandomPivotChooser = new RandomPivotChooser<>();
//        System.out.println(RandomPivotChooser.getPivotIndex(list, 0, sortedList.size()));
        QuickSorter<Integer> sort = new QuickSorter<>(RandomPivotChooser);
        sort.sort(list);
        assertEquals(sortedList, list);
    }

    @Test
    void quickSortFirstPivot() {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5));
        ArrayList<Integer> sortedList = new ArrayList<>(list);
        Collections.sort(sortedList);
        PivotChooser<Integer> FirstPivotChooser = new FirstPivotChooser<>();
//        System.out.println(FirstPivotChooser.getPivotIndex(list, 0, sortedList.size()));
        QuickSorter<Integer> sort = new QuickSorter<>(FirstPivotChooser);
        sort.sort(list);
        assertEquals(sortedList, list);
    }
}