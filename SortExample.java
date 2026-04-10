import java.util.*;

public class SortExample {

    public static void main(String[] args) {

        // Input data
        Integer[] array1 = new Integer[]{12, 13, 24, 10, 3, 6, 90, 70};
        int[] array2 = {2, 6, 3, 5, 1};

        // Apply Quick Sort
        quickSort(array1, 0, array1.length - 1);

        // Print result of Quick Sort
        System.out.println(Arrays.toString(array1));

        // Apply Merge Sort
        mergeSort(array2, array2.length - 1);

        // Print result of Merge Sort
        System.out.println(Arrays.toString(array2));
    }

    public static void quickSort(Integer[] arr, int low, int high) {

        // Check if array is null or empty
        if (arr == null || arr.length == 0) {
            return;
        }

        // Base case (stop condition)
        if (low >= high) {
            return;
        }

        // Select pivot from the middle
        int middle = low + (high - low) / 2;
        int pivot = arr[middle];

        int i = low;
        int j = high;

        // Partitioning process
        while (i <= j) {

            // Find element greater than pivot from left side
            while (arr[i] < pivot) {
                i++;
            }

            // Find element smaller than pivot from right side
            while (arr[j] > pivot) {
                j--;
            }

            // Swap elements if needed
            if (i <= j) {
                swap(arr, i, j);
                i++;
                j--;
            }
        }

        // Recursive call for left part
        if (low < j) {
            quickSort(arr, low, j);
        }

        // Recursive call for right part
        if (high > i) {
            quickSort(arr, i, high);
        }
    }

    public static void swap(Integer[] array, int x, int y) {

        // Swap two elements in the array
        int temp = array[x];
        array[x] = array[y];
        array[y] = temp;
    }

    public static void mergeSort(int[] a, int n) {

        // Base case (array size less than 2)
        if (n < 2) {
            return;
        }

        int mid = n / 2;

        int[] left = new int[mid];
        int[] right = new int[n - mid];

        // Split the array into two halves
        for (int i = 0; i < mid; i++) {
            left[i] = a[i];
        }

        for (int i = mid; i < n; i++) {
            right[i - mid] = a[i];
        }

        // Recursive call for left half
        mergeSort(left, mid);

        // Recursive call for right half
        mergeSort(right, n - mid);

        // Merge the sorted halves
        merge(a, left, right, mid, n - mid);
    }

    public static void merge(int[] a, int[] left, int[] right, int leftSize, int rightSize) {

        int i = 0;
        int j = 0;
        int k = 0;

        // Compare and merge elements
        while (i < leftSize && j < rightSize) {

            if (left[i] <= right[j]) {
                a[k++] = left[i++];
            } else {
                a[k++] = right[j++];
            }
        }

        // Copy remaining elements from left array
        while (i < leftSize) {
            a[k++] = left[i++];
        }

        // Copy remaining elements from right array
        while (j < rightSize) {
            a[k++] = right[j++];
        }
    }

    private static boolean isSorted(int[] x) {

        // Check if array is sorted
        for (int i = 0; i < x.length - 1; i++) {

            if (x[i] > x[i + 1]) {
                return false;
            }
        }

        return true;
    }
}