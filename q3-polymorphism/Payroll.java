/*
Name: Basky Somaila
Student ID: 22484674
Question 3: Polymorphism
*/

public class Payroll {

    public static double totalPayroll(Employee[] staff) {

        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return hourly.getName() + " worked "
                    + hourly.getHoursWorked() + " hours.";
        }

        if (e instanceof CommissionEmployee commission) {
            return commission.getName() + " made sales of GHS "
                    + commission.getSalesTotal();
        }

        return e.getName() + " is on a fixed amount.";
    }
}