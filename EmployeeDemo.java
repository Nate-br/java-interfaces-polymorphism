// Base class
abstract class Employee {
    protected double rate;

    Employee(double rate) {
        this.rate = rate;
    }

    abstract double calculateSalary();
}

class PermanentEmployee extends Employee {
    PermanentEmployee(double monthlySalary) {
        super(monthlySalary);
    }

    double calculateSalary() {
        return rate;
    }
}

class ContractEmployee extends Employee {
    private int hours;

    ContractEmployee(double hourlyRate, int hours) {
        super(hourlyRate);
        this.hours = hours;
    }

    double calculateSalary() {
        return rate * hours;
    }
}

public class EmployeeDemo {
    public static void main(String args[]) {
        Employee e;

        e = new PermanentEmployee(18000);
        System.out.println("Permanent: " + e.calculateSalary() + " ETB");

        e = new ContractEmployee(120, 100);
        System.out.println("Contract: " + e.calculateSalary() + " ETB");
    }
}
