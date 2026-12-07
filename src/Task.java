public class Task {
    private int id;
    private String title;
    private boolean completed;

    public Task(int id, String title) {
        this.id = id;
        this.title = title;
        this.completed = false;
    }
    public Task(int id, String title, boolean completed) {
    this.id = id;
    this.title = title;
    this.completed = completed;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public boolean isCompleted() { return completed; }

    public void setTitle(String title) { this.title = title; }
    public void markCompleted() { this.completed = true; }

    @Override
    public String toString() {
        return id + ". [" + (completed ? "x" : " ") + "] " + title;
    }
}