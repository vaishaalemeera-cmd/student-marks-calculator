import java.nio.file.Path;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {
        TaskManager m = new TaskManager(Path.of("tasks.csv"));
        System.out.println(m.getWarning());
        Web.start((Map<String,String> p) -> {
            String a = p.get("action");
            if (a.equals("add")) m.add(p.get("title"));
            else if (a.equals("done")) m.complete(Integer.parseInt(p.getOrDefault("num", "")));
            else if (a.equals("del")) m.delete(Integer.parseInt(p.getOrDefault("num", "")));
            StringBuilder s = new StringBuilder(m.getWarning() + "\n");
            int i = 1;
            for (TaskManager.Task t : m.getTasks()) s.append(i++).append(t.done ? ". [x] " : ". [ ] ").append(t.title).append("\n");
            return s.toString();
        });
    }
}