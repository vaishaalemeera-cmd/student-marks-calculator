import java.io.*;
import java.nio.file.*;
import java.util.*;

public class TaskManager {
    public static class Task {
        public final String title;
        public boolean done;
        Task(String title, boolean done) { this.title = title; this.done = done; }
    }
    private final Path file;
    private final List<Task> tasks = new ArrayList<>();
    private String warning = "";

    public TaskManager(Path file) { this.file = file; load(); }
    public List<Task> getTasks() { return tasks; }
    public String getWarning() { return warning; }

    private void load() {
        try {
            int bad = 0;
            for (String line : Files.readAllLines(file)) {
                String[] f = line.split(",", 2);
                if (f.length == 2 && (f[0].equals("true") || f[0].equals("false")) && !f[1].isBlank())
                    tasks.add(new Task(f[1], Boolean.parseBoolean(f[0])));
                else bad++;
            }
            if (bad > 0) {
                Files.copy(file, Path.of(file + ".bak"), StandardCopyOption.REPLACE_EXISTING);
                warning = "Skipped " + bad + " damaged line(s); original kept as " + file + ".bak";
            }
        } catch (NoSuchFileException e) { warning = "No task file yet; starting empty."; }
        catch (IOException e) { warning = "Could not read the task file: " + e.getMessage(); }
    }
    private void save() {
        List<String> lines = new ArrayList<>();
        for (Task t : tasks) lines.add(t.done + "," + t.title);
        try { Files.write(file, lines); }
        catch (IOException e) { throw new InvalidTaskException("Could not save: " + e.getMessage()); }
    }
    public void add(String title) {
        if (title == null || title.isBlank()) throw new InvalidTaskException("Task title cannot be empty.");
        tasks.add(new Task(title.replaceAll("[\\r\\n]+", " ").trim(), false));
        save();
    }
    private void check(int n) {
        if (n < 1 || n > tasks.size()) throw new InvalidTaskException("No task with number " + n + ".");
    }
    public void complete(int n) { check(n); tasks.get(n - 1).done = true; save(); }
    public void delete(int n) { check(n); tasks.remove(n - 1); save(); }
}