package sprint;

public class Chunks {

    public static int search(int[] sortedArray, int target) {
        if (sortedArray == null || sortedArray.length == 0) {
            return 0;
        }
        return recursiveSearch(sortedArray, target, 0, sortedArray.length - 1, 0);
    }

    private static int recursiveSearch(int[] arr, int target, int low, int high, int steps) {
        if (low > high) {
            return steps;
        }

        steps++; 

        int mid = (low + high) / 2;
        if ((high - low + 1) % 2 == 0) {
            mid = (low + high - 1) / 2;
        }

        if (arr[mid] == target) {
            return steps;
        } else if (arr[mid] > target) {
            return recursiveSearch(arr, target, low, mid - 1, steps);
        } else {
            return recursiveSearch(arr, target, mid + 1, high, steps);
        }
    }
}


