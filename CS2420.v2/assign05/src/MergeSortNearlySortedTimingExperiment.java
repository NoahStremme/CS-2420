/**
 * A timing experiment designed to find the run time of MergeSort when given a nearly sorted ArrayList.
 *
 * @author Noah Stremme and Dakota Potter
 * @version 10/2/2024
 */
public class MergeSortNearlySortedTimingExperiment extends ArrayListSortTimingExperiment{

    private static String problemSizeDescription = "Merge Sort Nearly Sorted Timing Experiment";
    private static int problemSizeMin = 10000;
    private static int problemSizeCount = 10;
    private static int problemSizeStep = 10000;
    private static int experimentIterationCount = 100;

    /**
     * Constructor to build a sort timing experiment.
     */
    public MergeSortNearlySortedTimingExperiment() {
        super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);
    }

    @Override
    protected void setupExperiment(int problemSize) {
        populateNearlyAscendingArrayList(problemSize);
    }

    @Override
    protected void runComputation() {
        MergeSorter<Integer> list = new MergeSorter<>(50);
        list.sort(this.list);
    }

    public static void main(String[] args) {
        MergeSortNearlySortedTimingExperiment experiment = new MergeSortNearlySortedTimingExperiment();
        experiment.printResults();
    }
}
