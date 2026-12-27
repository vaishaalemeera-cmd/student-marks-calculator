public abstract class Employee {
    private final String id, name;
    protected Employee(String id, String name) { this.id = id; this.name = name; }
    public String getId() { return id; }
    public String getName() { return name; }
    public abstract double monthlyPay();
    @Override public String toString() { return String.format("%s  %-10s Rs %.2f", id, name, monthlyPay()); }
}