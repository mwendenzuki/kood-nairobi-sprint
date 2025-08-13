package sprint;
import java.util.List;

public class StringToIntConverter {
    public List<Integer> convertStringListToIntList (List <String> list){

		return list.stream()
		.map(Integer :: parseInt)
		.toList();
	}
}