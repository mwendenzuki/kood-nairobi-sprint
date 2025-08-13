package sprint;

import java.util.ArrayList;
import java.util.List;

public class Combinations {
	public List<String> combN(int n) {
        List<String> combinations = new ArrayList<>();
        if (n <= 0) {
            return combinations;
        }

        generateCombinations("", 0, n, combinations);
        return combinations;
    }
    private void generateCombinations(String currentCombination, int startDigit, int remainingDigits, List<String> combinations) {
        if (remainingDigits == 0) {
            combinations.add(currentCombination);
            return;
        }

        for (int digit = startDigit; digit <= 9 - remainingDigits + 1; digit++) {
            generateCombinations(currentCombination + digit, digit + 1, remainingDigits - 1, combinations);
        }
    }
}