// Name: Sodojie Morrin Damekie  ID: 22481020  Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Owusu", "S001", 4000),
            new HourlyEmployee("Yaw Boateng", "H002", 20, 170),
            new CommissionEmployee("Efua Asante", "C003", 1500, 20000, 0.05),
            new Intern("Kwame Mensah", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}