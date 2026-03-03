/**
 * A timing experiment designed to find the run time of MergeSort when given a descending ArrayList.
 *
 * @author Noah Stremme and Dakota Potter
 * @version 10/2/2024
 */

public class MergeSortDescendingTimingExperiment extends ArrayListSortTimingExperiment{

    private static String problemSizeDescription = "Merge Sort Descending Timing Experiment";
    private static int problemSizeMin = 10000;
    private static int problemSizeCount = 30;
    private static int problemSizeStep = 10000;
    private static int experimentIterationCount = 100;

    /**
     * Constructor to build a sort timing experiment.
     */
    public MergeSortDescendingTimingExperiment() {
        super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);
    }

    @Override
    protected void setupExperiment(int problemSize) {
        populateDescendingArrayList(problemSize);
    }

    @Override
    protected void runComputation() {
        MergeSorter<Integer> list = new MergeSorter<>(1000);
        list.sort(array);
    }

    public static void main(String[] args) {
        MergeSortDescendingTimingExperiment experiment = new MergeSortDescendingTimingExperiment();
        experiment.printResults();
    }
}
