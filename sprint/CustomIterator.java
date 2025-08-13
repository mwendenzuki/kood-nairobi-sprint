package sprint;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class CustomIterator implements Iterator<Integer> {

    private List<Integer> data;
    private int currentIndex;

    public CustomIterator(List<Integer> data) {
        this.data = data;
        this.currentIndex = 0;
    }

    @Override
    public boolean hasNext() {
        return currentIndex < data.size();
    }

    @Override
    public Integer next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more elements in the list.");
        }
        return data.get(currentIndex++);
    }
}