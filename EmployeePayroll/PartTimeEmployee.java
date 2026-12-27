public class PartTimeEmployee extends Employee {
    private final double hours, rate;
    public PartTimeEmployee(String id, String name, double hours, double rate) { super(id, name); this.hours = hours; this.rate = rate; }
    @Override public double monthlyPay() { return hours * rate; }
}