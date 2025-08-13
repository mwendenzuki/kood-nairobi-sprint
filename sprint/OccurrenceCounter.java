package sprint;

public class OccurrenceCounter {
	public static int countOccurrences(int[] arr, int element, int index) {
		if (arr == null) {
			return 0;
		}
		
		if (index < 0 || index >= arr.length) {
			return 0;
		}
		
		if (index == arr.length) {
			return 0;
		}
		
		int count = (arr[index] == element) ? 1 : 0;
		return count + countOccurrences(arr, element, index + 1);
	}
}