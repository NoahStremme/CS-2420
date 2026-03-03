/**
 * A timing experiment designed to find the run time of QuickSort when given a descending ArrayList.
 *
 * @author Noah Stremme and Dakota Potter
 * @version 10/2/2024
 */
public class QuickSortDescendingTimingExperiment extends ArrayListSortTimingExperiment {

    protected static PivotChooser pivot = new MedianOfThreePivotChooser();

    private static String problemSizeDescription = "Quick Sort Descending Timing Experiment";
    private static int problemSizeMin = 10000;
    private static int problemSizeCount = 10;
    private static int problemSizeStep = 10000;
    private static int experimentIterationCount = 100;

    /**
     * Constructor to build a sort timing experiment.
     */
    public QuickSortDescendingTimingExperiment() {
        super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);
    }

    @Override
    protected void setupExperiment(int problemSize) {
        populateDescendingArrayList(problemSize);
    }

    @Override
    protected void runComputation() {
        QuickSorter<Integer> list = new QuickSorter<>(pivot);
        list.sort(this.list);
    }

    public static void main(String[] args) {
        QuickSortDescendingTimingExperiment experiment = new QuickSortDescendingTimingExperiment();
        experiment.printResults();
    }
}
