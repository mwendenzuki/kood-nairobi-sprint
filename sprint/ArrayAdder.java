package sprint;

public class ArrayAdder {
    public static int[] concatArrays(int[] arr1, int[] arr2) {
        int [] addArray = new int[arr1.length + arr2.length];
		for(int i = 0; i < addArray.length; i++ ){
		addArray [i] = (i < arr1.length ? arr1[i] : arr2[i - arr1.length]);
		}
		return addArray;
    }
}
