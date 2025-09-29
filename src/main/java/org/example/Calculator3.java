package org.example;

import java.util.Scanner;

public class Calculator3 {
    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);
        System.out.println("\nWELCOME TO PRESENT VALUE CALCULATOR\n");
        //Enter monthly payouts wanted
        System.out.print("Estimated monthly payout? $");
        double c = scanner.nextDouble();

        System.out.print("Interest rate? ");
        //Interest rate
        double interestRate = scanner.nextDouble() / 100;

        //how many years
        System.out.print("How many years?: ");
        int n = scanner.nextInt();

        double top = 1-(Math.pow(1+(interestRate/12), -n * 12));
        double pv = c * ((top)/(interestRate/12));

        System.out.printf("\n\nMonthly payout: $%.2f\n", c);
        System.out.printf("Year of payout: %d\n", n);
        System.out.printf("Interest earned: %.2f%%\n", interestRate * 100);
        System.out.printf("Due today : $%.2f\n", pv);



    }
}
