import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Task {
    String title;
    boolean done;

    Task(String title) {
        this.title = title;
        this.done = false;
    }
}

public class TaskManager {
    public static void main(String[] args) {
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task("Learn Java"));
        tasks.add(new Task("Learn Collections"));

        // помечаем первую задачу выполненной
        tasks.get(0).done = true;

        // удаляем выполненные задачи
        Iterator<Task> it = tasks.iterator();
        while (it.hasNext()) {
            if (it.next().done) {
                it.remove();
            }
        }

        tasks.forEach(t -> System.out.println(t.title));
    }
}
