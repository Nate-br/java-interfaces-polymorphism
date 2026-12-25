import java.util.Locale;

abstract class Employee {
    public abstract double calculateSalary();
}

class PermanentEmployee extends Employee {
    private final double monthlySalary;

    PermanentEmployee(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class ContractEmployee extends Employee {
    private final double hourlyRate;
    private final int hoursWorked;

    ContractEmployee(double hourlyRate, int hoursWorked) {
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee employee = new PermanentEmployee(18000);
        System.out.printf(Locale.ROOT, "Permanent: %.2f ETB%n", employee.calculateSalary());

        employee = new ContractEmployee(120, 100);
        System.out.printf(Locale.ROOT, "Contract: %.2f ETB%n", employee.calculateSalary());
    }
}
