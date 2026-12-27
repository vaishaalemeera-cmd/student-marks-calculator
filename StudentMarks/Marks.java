public class Marks {
    static int parse(String s, int subject) {
        int m;
        try { m = Integer.parseInt(s); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("Subject " + subject + " must be a whole number."); }
        if (m < 0 || m > 100) throw new IllegalArgumentException("Subject " + subject + " must be between 0 and 100.");
        return m;
    }
    static String grade(double pct) {
        if (pct >= 90) return "O";
        else if (pct >= 80) return "A+";
        else if (pct >= 70) return "A";
        else if (pct >= 60) return "B+";
        else if (pct >= 50) return "B";
        else return "F";
    }
    public static void main(String[] args) throws Exception {
        Web.start(p -> {
            StringBuilder r = new StringBuilder("REPORT CARD\n");
            int total = 0;
            for (int i = 1; i <= 5; i++) {
                int m = parse(p.getOrDefault("m" + i, ""), i);
                total += m;
                r.append("Subject ").append(i).append(": ").append(m).append("\n");
            }
            double pct = total / 5.0;
            return r + String.format("Total: %d / 500%nPercentage: %.2f%%%nGrade: %s", total, pct, grade(pct));
        });
    }
}