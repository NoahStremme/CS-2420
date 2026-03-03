package assign04;

import static assign04.IntegerStringUtility.insertionSort;

import java.util.Comparator;

public class InsertionSortWorstCaseTimingExperiment extends ArraySortTimingExperiment {

    private Comparator<Integer> cmp;

    public InsertionSortWorstCaseTimingExperiment( String problemSizeDescription, int problemSizeMin,
            int problemSizeCount, int problemSizeStep, int experimentIterationCount) {

        super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);

        this.cmp = Comparator.reverseOrder();
    }

    @Override
    protected void setupExperiment(int problemSize) {
        populateDescendingArray(problemSize);
    }

    @Override
    protected void runComputation() {
        insertionSort(array, cmp);
    }

    public static void main(String[] args) {
        String description = "Insertion Sort Worst Case Timing Experiment";
        int problemSizeMin = 10000;
        int problemSizeCount = 200;
        int problemSizeStep = 10000;
        int experimentIterationCount = 50;

        InsertionSortWorstCaseTimingExperiment experiment = new InsertionSortWorstCaseTimingExperiment(
            description, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);

        experiment.printResults();
    }
}