/*
Name: Basky Somaila
Student ID: 22484674
Question 3: Polymorphism
*/

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama Mensah", "EMP001", 3500.0),

            new HourlyEmployee("Kofi Asante", "EMP002", 20.0, 180),

            new CommissionEmployee("Akosua Boateng", "EMP003",
                    2000.0, 10000.0, 0.05),

            new Intern("Yaw Osei", "EMP004")
        };

        System.out.println("=== STAFF PAYROLL TEST ===");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.printf("10%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n=== EMPLOYEE DESCRIPTIONS ===");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}