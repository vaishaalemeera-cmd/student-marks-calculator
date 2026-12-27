public class SavingsAccount extends Account {
    private static final int RATE_PERCENT = 4;
    public SavingsAccount(String number, String holder) { super(number, holder); }
    public void addInterest() { credit(getBalancePaise() * RATE_PERCENT / 100, "Interest"); }
}