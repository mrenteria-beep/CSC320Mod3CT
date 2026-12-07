package withholding;

import java.util.Scanner;

public class WeeklyTaxWithholding {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the customer's weekly income: $");
        double weeklyIncome = input.nextDouble();

        double taxRate;

        if (weeklyIncome < 500) {
            taxRate = 0.10;
        } else if (weeklyIncome >= 500 && weeklyIncome < 1500) {
            taxRate = 0.15;
        } else if (weeklyIncome >= 1500 && weeklyIncome < 2500) {
            taxRate = 0.20;
        } else {
            taxRate = 0.30;
        }

        double withholding = weeklyIncome * taxRate;
        double takeHomePay = weeklyIncome - withholding;

        System.out.printf("%nWeekly income: $%.2f%n", weeklyIncome);
        System.out.printf("Tax rate: %.0f%%%n", taxRate * 100);
        System.out.printf("Tax withholding: $%.2f%n", withholding);
        System.out.printf("Income after withholding: $%.2f%n", takeHomePay);

        input.close();
    }
}