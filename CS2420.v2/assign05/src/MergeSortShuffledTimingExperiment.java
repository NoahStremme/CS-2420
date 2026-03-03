/**
 * A timing experiment designed to find the run time of MergeSort when given a shuffled ArrayList.
 *
 * @author Noah Stremme and Dakota Potter
 * @version 10/2/2024
 */
public class MergeSortShuffledTimingExperiment extends ArrayListSortTimingExperiment{

    private static String problemSizeDescription = "Merge Sort Shuffled Timing Experiment";
    private static int problemSizeMin = 10000;
    private static int problemSizeCount = 10;
    private static int problemSizeStep = 10000;
    private static int experimentIterationCount = 100;

    /**
     * Constructor to build a sort timing experiment.
     */
    public MergeSortShuffledTimingExperiment() {
        super(problemSizeDescription, problemSizeMin, problemSizeCount, problemSizeStep, experimentIterationCount);
    }

    @Override
    protected void setupExperiment(int problemSize) {
        populateRandomArrayList(problemSize);
    }

    @Override
    protected void runComputation() {
        MergeSorter<Integer> list = new MergeSorter<>(50);
        list.sort(this.list);
    }

    public static void main(String[] args) {
        MergeSortShuffledTimingExperiment experiment = new MergeSortShuffledTimingExperiment();
        experiment.printResults();
    }
}
