import java.util.*;

public class Account {
    private final String number, holder;
    private long paise;
    private final ArrayList<String> history = new ArrayList<>();

    public Account(String number, String holder) { this.number = number; this.holder = holder; }
    public String getNumber() { return number; }
    public String getHolder() { return holder; }
    public long getBalancePaise() { return paise; }
    public List<String> getHistory() { return Collections.unmodifiableList(history); }

    public static String rupees(long p) { return String.format("Rs %d.%02d", p / 100, p % 100); }

    public void deposit(long amount) { credit(amount, "Deposit"); }
    protected void credit(long amount, String label) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be more than zero.");
        paise += amount;
        history.add(label + " " + rupees(amount) + " | balance " + rupees(paise));
    }
    public void withdraw(long amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be more than zero.");
        if (amount > paise) throw new IllegalArgumentException("Not enough balance.");
        paise -= amount;
        history.add("Withdraw " + rupees(amount) + " | balance " + rupees(paise));
    }
}