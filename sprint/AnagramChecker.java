package sprint;

public class AnagramChecker {
    public static boolean areAnagrams(String inputOne, String inputTwo){
		if (inputOne == null || inputTwo == null) {
			return false;
		}
		String normalizedInputOne = inputOne.replaceAll("[^a-zA-Z]", "").toLowerCase();
		String normalizedInputTwo = inputTwo.replaceAll("[^a-zA-Z]", "").toLowerCase();

		if (normalizedInputOne.length() != normalizedInputTwo.length()) {
			return false;
		}

		char[] charArrayOne = normalizedInputOne.toCharArray();
		char[] charArrayTwo = normalizedInputTwo.toCharArray();

		java.util.Arrays.sort(charArrayOne);
		java.util.Arrays.sort(charArrayTwo);

		return java.util.Arrays.equals(charArrayOne, charArrayTwo);
	}
}