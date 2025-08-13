package sprint;

public class ArrayInitializer {
    public static int[] fillArray(int max) {
		if(max < 1){
			return new int[0];
		}

		int [] numArray = new int[max];
		for (int i = 0; i < max; i++) {
			numArray[i] = i + 1;
		}
		
		return numArray;
    }
}