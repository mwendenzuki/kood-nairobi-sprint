package sprint;
import java.util.List;

public class StreamPolice {
	public List<Integer> processNumbers(List<Integer> numbers) {

	return numbers.stream()
		.filter(n -> n >= 0)
		.filter(n -> !(n % 5 == 0 && n % 10 != 0))
		.toList();
	}
}
