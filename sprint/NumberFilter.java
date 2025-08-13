package sprint;

import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class NumberFilter {
    private List<Integer> numbers;
    public NumberFilter(int count, long seed) {
        this.numbers = generateRandomNumbers(count, seed);
    }

    private List<Integer> generateRandomNumbers(int count, long seed) {
        Random rand = new Random(seed);
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            int num = rand.nextInt(2001) - 1000; // range [-1000, 1000]
            list.add(num);
        }
        return list;
    }

    public List<Integer> getAllPrimeNumbers() {
        List<Integer> primes = new ArrayList<>();
        for (int num : numbers) {
            if (isPrime(num)) {
                primes.add(num);
            }
        }
        return primes;
    }

    private boolean isPrime(int num) {
        if (num <= 1) return false;
        if (num == 2) return true;
        if (num % 2 == 0) return false;
        int sqrt = (int) Math.sqrt(num);
        for (int i = 3; i <= sqrt; i += 2) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public List<Integer> getDivisibleBy3ButNot5() {
        List<Integer> result = new ArrayList<>();
        for (int num : numbers) {
            if (num % 3 == 0 && num % 5 != 0) {
                result.add(num);
            }
        }
        return result;
    }

    public List<Integer> getSortedRemainingNumbers() {
        List<Integer> result = new ArrayList<>();
        for (int num : numbers) {
            if (num % 3 != 0 && num % 5 != 0) {
                result.add(num);
            }
        }
       
        for (int i = 0; i < result.size() - 1; i++) {
            for (int j = i + 1; j < result.size(); j++) {
                if (result.get(i) < result.get(j)) {
                    int temp = result.get(i);
                    result.set(i, result.get(j));
                    result.set(j, temp);
                }
            }
        }
        return result;
    }

    public double computeAverageOfRemainingNumbers() {
        List<Integer> remaining = getSortedRemainingNumbers();
        if (remaining.isEmpty()) return 0;
        double sum = 0;
        for (int num : remaining) {
            sum += num;
        }
        return sum / remaining.size();
    }
}
