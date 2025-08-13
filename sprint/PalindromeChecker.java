package sprint;

public class PalindromeChecker {
    public static boolean isPalindrome(String checkInput){
		if (checkInput == null) {
			return false;
		}

		if(checkInput.isEmpty()){
			return true;
		}
		
		String cleanedInput = checkInput.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
		int left = 0;
		int right = cleanedInput.length() - 1;

		while (left < right) {
			if (cleanedInput.charAt(left) != cleanedInput.charAt(right)) {
				return false;
			}
			left++;
			right--;
		}
		return true;
	}
}