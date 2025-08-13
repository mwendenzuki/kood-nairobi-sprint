package sprint;

import java.util.ArrayList;
import java.util.List;

public class PrimeFinder {
	public static List <Integer> findPrimesUpTo(int limit){
		if (limit < 2) {
			return List.of();
		}

		boolean[] isPrime = new boolean[limit + 1];
		for (int i = 2; i <= limit; i++) {
			isPrime[i] = true;
		}

		for (int i = 2; i * i <= limit; i++) {
			if (isPrime[i]) {
				for (int j = i * i; j <= limit; j += i) {
					isPrime[j] = false;
				}
			}
		}

		List<Integer> primes = new ArrayList<>();
		for (int i = 2; i <= limit; i++) {
			if (isPrime[i]) {
				primes.add(i);
			}
		}

		return primes;

	}
}
