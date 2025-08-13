package sprint;
import java.util.ArrayList;
import java.util.List;

public class ArrayModifier {
	public static List<Double> removeElementsBetween(List<Double> list, int index1, int index2) {
		if(list == null || list.isEmpty() || list.size() < 1){
			return new ArrayList<>();
		}

		int fromIndex = Math.min(index1, index2);
        int toIndex = Math.max(index1, index2);

		if(fromIndex < 0 || toIndex > list.size()){
			return new ArrayList<>();
		}

		list.subList(fromIndex, toIndex).clear();

		return list;
    }
}