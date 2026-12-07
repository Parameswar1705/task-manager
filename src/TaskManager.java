import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;

public class TaskManager {
    private ArrayList<Task> tasks = new ArrayList<>();
    private int nextId = 1;
    private static final Path FILE = Paths.get("tasks.txt");

    public TaskManager() {
        load();
    }

    public void addTask(String title) {
        tasks.add(new Task(nextId++, title));
        save();
    }

    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }
        for (Task t : tasks) {
            System.out.println(t);
        }
    }

    public boolean completeTask(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.markCompleted();
                save();
                return true;
            }
        }
        return false;
    }

    public boolean deleteTask(int id) {
        boolean removed = tasks.removeIf(t -> t.getId() == id);
        if (removed) save();
        return removed;
    }

    private void save() {
        ArrayList<String> lines = new ArrayList<>();
        for (Task t : tasks) {
            lines.add(t.getId() + "|" + t.isCompleted() + "|" + t.getTitle());
        }
        try {
            Files.write(FILE, lines);
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }
    }

    private void load() {
        if (!Files.exists(FILE)) return;
        try {
            for (String line : Files.readAllLines(FILE)) {
                String[] p = line.split("\\|", 3);
                int id = Integer.parseInt(p[0]);
                tasks.add(new Task(id, p[2], Boolean.parseBoolean(p[1])));
                nextId = Math.max(nextId, id + 1);
            }
        } catch (IOException e) {
            System.out.println("Could not load: " + e.getMessage());
        }
    }
}
