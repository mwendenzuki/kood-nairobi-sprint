package sprint;

public class ArraySorter {
    public double[] sortArray(double[] arr) {
        if(arr == null || arr.length == 0) {
			return new double[0];
		}

		double[] sortedArray = arr.clone();
		for (int i = 0; i < sortedArray.length - 1; i++) {
			for (int j = 0; j < sortedArray.length - i - 1; j++) {
				if (sortedArray[j] > sortedArray[j + 1]) {
					double temp = sortedArray[j];
					sortedArray[j] = sortedArray[j + 1];
					sortedArray[j + 1] = temp;
				}
			}
    }
	return sortedArray;
	}
}