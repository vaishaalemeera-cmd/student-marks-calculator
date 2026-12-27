public class FullTimeEmployee extends Employee {
    private final double salary;
    public FullTimeEmployee(String id, String name, double salary) { super(id, name); this.salary = salary; }
    @Override public double monthlyPay() { return salary; }
}