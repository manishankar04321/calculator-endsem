import java.util.Scanner;

public class SalaryCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        System.out.print("Enter Allowances: ");
        double allowance = sc.nextDouble();

        double net = basic + allowance;

        System.out.println("Net Salary: " + net);
        sc.close();
    }
}