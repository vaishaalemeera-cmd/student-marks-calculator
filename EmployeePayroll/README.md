# Employee Payroll System
## Class design
`Employee` is abstract. `FullTimeEmployee` and `PartTimeEmployee` override `monthlyPay()` (polymorphism).
Employees are kept in an ArrayList (sorting) and a HashMap (search by ID). Data is in `employees.csv`.

Run: `javac Main.java` then `java Main`, and open http://localhost:8080