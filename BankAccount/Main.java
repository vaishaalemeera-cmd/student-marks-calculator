import java.math.BigDecimal;
import java.util.*;

public class Main {
    static final Map<String, Account> accounts = new HashMap<>();

    static long paise(String s) { return new BigDecimal(s).movePointRight(2).longValueExact(); }

    static String handle(Map<String,String> p) {
        String id = p.getOrDefault("id", ""), action = p.get("action");
        if (id.isEmpty()) return "Error: enter an account number.";
        if (action.equals("create")) {
            String name = p.getOrDefault("name", "");
            if (name.isEmpty()) return "Error: enter the holder name.";
            if (accounts.containsKey(id)) return "Error: that account already exists.";
            accounts.put(id, "Savings".equals(p.get("type")) ? new SavingsAccount(id, name) : new Account(id, name));
            return "Account " + id + " created for " + name + ".";
        }
        Account a = accounts.get(id);
        if (a == null) return "Error: account not found.";
        if (action.equals("dep")) a.deposit(paise(p.getOrDefault("amt", "")));
        else if (action.equals("wd")) a.withdraw(paise(p.getOrDefault("amt", "")));
        else if (action.equals("interest")) {
            if (!(a instanceof SavingsAccount s)) return "Error: only savings accounts earn interest.";
            s.addInterest();
        } else if (action.equals("hist"))
            return a.getHistory().isEmpty() ? "No transactions yet." : String.join("\n", a.getHistory());
        return a.getHolder() + " (" + a.getNumber() + ")\nBalance: " + Account.rupees(a.getBalancePaise());
    }
    public static void main(String[] args) throws Exception { Web.start(Main::handle); }
}