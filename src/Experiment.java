import java.io.FileWriter;
import java.io.IOException;

public class Experiment {

    private Sorter sorter = new Sorter();
    private Searcher searcher = new Searcher();

    public long measureSortTime(int[] arr, String type) {
        int[] copy = arr.clone();

        long start = System.nanoTime();

        if (type.equals("basic")) {
            sorter.basicSort(copy);
        } else {
            sorter.advancedSort(copy);
        }

        return System.nanoTime() - start;
    }

    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();
        searcher.search(arr, target);
        return System.nanoTime() - start;
    }

    public void saveResultsToCSV(String filename) {
        int[] sizes = {10, 100, 1000};

        try (FileWriter writer = new FileWriter(filename)) {

            writer.append("Size,BubbleSort,MergeSort,BinarySearch\n");

            for (int size : sizes) {
                int[] arr = sorter.generateRandomArray(size);

                long bubble = measureSortTime(arr, "basic");
                long merge = measureSortTime(arr, "advanced");

                sorter.advancedSort(arr);
                long search = measureSearchTime(arr, arr[size / 2]);

                writer.append(size + "," + bubble + "," + merge + "," + search + "\n");
            }

            System.out.println("CSV created in src/");

        } catch (IOException e) {
            System.out.println("Error writing CSV: " + e.getMessage());
        }
    }

    public void runAllExperiments() {
        saveResultsToCSV("src/results.csv");
    }
}