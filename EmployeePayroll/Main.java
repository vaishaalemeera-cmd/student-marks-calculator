import java.nio.file.*;
import java.util.*;

public class Main {
    static final List<Employee> list = new ArrayList<>();
    static final Map<String, Employee> byId = new HashMap<>();

    static void load(String file) throws Exception {
        for (String line : Files.readAllLines(Path.of(file))) {
            try {
                String[] f = line.split(",");
                Employee e = f[2].equals("FULL")
                    ? new FullTimeEmployee(f[0], f[1], Double.parseDouble(f[3]))
                    : new PartTimeEmployee(f[0], f[1], Double.parseDouble(f[3]), Double.parseDouble(f[4]));
                if (byId.putIfAbsent(e.getId(), e) == null) list.add(e);
            } catch (RuntimeException ex) { System.out.println("Skipped bad line: " + line); }
        }
    }
    static String print(List<Employee> l) {
        StringBuilder s = new StringBuilder();
        for (Employee e : l) s.append(e).append("\n");
        return s.toString();
    }
    static String handle(Map<String,String> p) {
        List<Employee> copy = new ArrayList<>(list);
        switch (p.get("action")) {
            case "name": copy.sort(Comparator.comparing(Employee::getName)); return print(copy);
            case "pay": copy.sort(Comparator.comparingDouble(Employee::monthlyPay).reversed()); return print(copy);
            case "search":
                Employee e = byId.get(p.getOrDefault("id", "").toUpperCase());
                return e == null ? "Employee not found." : e.toString();
            default:
                double total = copy.stream().mapToDouble(Employee::monthlyPay).sum();
                return print(copy) + String.format("%nEmployees: %d%nTotal monthly payroll: Rs %.2f", copy.size(), total);
        }
    }
    public static void main(String[] args) throws Exception {
        load("employees.csv");
        Web.start(Main::handle);
    }
}