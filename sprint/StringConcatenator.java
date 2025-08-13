package sprint;

public class StringConcatenator {
	public String concatenate(String... strings) {
		StringBuilder resultConcat = new StringBuilder();
		for (String str : strings) {
			resultConcat.append(str);
		}
		return resultConcat.toString();
	}
}
