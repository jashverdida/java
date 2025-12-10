package utils;

/**
 * ============================================================================
 * SIMPLE SORTING ALGORITHMS
 * ============================================================================
 * Sorting = arranging numbers in order (smallest to largest or vice versa)
 * 
 * Why learn different sorts?
 * - Some are fast but complex
 * - Some are slow but easy to understand
 * - Different situations need different algorithms
 * ============================================================================
 */
public class SimpleSorting {

    /**
     * ========================================================================
     * 1. BUBBLE SORT
     * ========================================================================
     * How it works:
     * - Compare two adjacent numbers
     * - If left > right, swap them
     * - Repeat until all numbers are sorted
     * 
     * Why "bubble"? Big numbers "bubble up" to the end
     * 
     * Example: [5, 2, 8, 1]
     * Pass 1: [2, 5, 1, 8] → 8 bubbled to end
     * Pass 2: [2, 1, 5, 8] → 5 bubbled
     * Pass 3: [1, 2, 5, 8] → sorted!
     * 
     * Time: O(n²) - slow for big arrays
     * ========================================================================
     */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        
        // Outer loop: number of passes
        for (int i = 0; i < n - 1; i++) {
            // Inner loop: compare adjacent elements
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    /**
     * ========================================================================
     * 2. SELECTION SORT
     * ========================================================================
     * How it works:
     * - Find the smallest number
     * - Put it at the beginning
     * - Find next smallest
     * - Put it in position 2
     * - Repeat until done
     * 
     * Example: [5, 2, 8, 1]
     * Step 1: Find min (1), swap with first → [1, 2, 8, 5]
     * Step 2: Find min in rest (2), already in place → [1, 2, 8, 5]
     * Step 3: Find min in rest (5), swap → [1, 2, 5, 8]
     * 
     * Time: O(n²) - slow for big arrays
     * ========================================================================
     */
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        
        for (int i = 0; i < n - 1; i++) {
            // Find minimum in remaining array
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            
            // Swap minimum with current position
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    /**
     * ========================================================================
     * 3. INSERTION SORT
     * ========================================================================
     * How it works:
     * - Start with first element (already "sorted")
     * - Take next element
     * - Insert it in correct position in sorted part
     * - Repeat
     * 
     * Like sorting playing cards in your hand!
     * 
     * Example: [5, 2, 8, 1]
     * Start: [5] | 2, 8, 1
     * Step 1: [2, 5] | 8, 1  → inserted 2 before 5
     * Step 2: [2, 5, 8] | 1  → 8 stays at end
     * Step 3: [1, 2, 5, 8]   → inserted 1 at beginning
     * 
     * Time: O(n²) but fast for small/nearly sorted arrays
     * ========================================================================
     */
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            
            // Move elements greater than key one position ahead
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    /**
     * ========================================================================
     * 4. BINARY SEARCH (Requires sorted array!)
     * ========================================================================
     * How it works:
     * - Look at middle element
     * - If target < middle, search left half
     * - If target > middle, search right half
     * - Repeat until found
     * 
     * Example: Search 7 in [1, 3, 5, 7, 9, 11, 13]
     * Step 1: Middle = 7 → Found!
     * 
     * Example: Search 9
     * Step 1: Middle = 7, 9 > 7 → search right [9, 11, 13]
     * Step 2: Middle = 11, 9 < 11 → search left [9]
     * Step 3: Middle = 9 → Found!
     * 
     * Time: O(log n) - VERY FAST!
     * ========================================================================
     */
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            // Found it!
            if (arr[mid] == target) {
                return mid;
            }
            
            // Target is in right half
            if (arr[mid] < target) {
                left = mid + 1;
            }
            // Target is in left half
            else {
                right = mid - 1;
            }
        }
        
        return -1;  // Not found
    }

    // Helper method to print array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
