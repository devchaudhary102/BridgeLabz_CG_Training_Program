package Day_01;
import java.util.Scanner;

public class day_1_problem_1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Annual Taxable Income: Rs ");
        double income = sc.nextDouble();

        double tax = 0;

        if (income > 1200000) {
            tax = tax + (income - 1200000) * 0.15;
            tax = tax + 500000 * 0.10;
            tax = tax + 400000 * 0.05;
        }
        else if (income > 700000) {
            tax = tax + (income - 700000) * 0.10;
            tax = tax + 400000 * 0.05;
        }
        else if (income > 300000) {
            tax = tax + (income - 300000) * 0.05;
        }

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double takeHome = income - totalTax;

        System.out.printf("Base Tax : Rs %.2f%n", tax);
        System.out.printf("Cess (4%%) : Rs %.2f%n", cess);
        System.out.printf("Total Tax : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home : Rs %.2f%n", takeHome);

        sc.close();
    }
}