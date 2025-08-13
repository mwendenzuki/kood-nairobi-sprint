package sprint;
import java.util.*;

public class Transformer {
    public static int[] transform(int[] input) {
        if (input == null || input.length == 0) {
            return new int[0];
        }

        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for (int num : input) {
            set.add(num);
        }

        List<Integer> list = new ArrayList<>(set);
        list.sort(Collections.reverseOrder());

        for (int i = 2; i < list.size(); i += 3) {
            list.set(i, list.get(i - 1) + list.get(i - 2));
        }

        Collections.reverse(list);

        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}

