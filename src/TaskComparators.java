import java.util.Comparator;

public class TaskComparators {
    public static class ByDifficulty implements Comparator<Task> {
        @Override
        public int compare(Task a, Task b) {
            return a.getDifficulty().compareTo(b.getDifficulty());
        }
    }
}
