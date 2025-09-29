package org.example;

import java.util.Scanner;

public class Calculator1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nWELCOME TO MORTGAGE CALCULATOR");

        //Get principal
        System.out.print("Enter loan amount -> $");
        double principal = scanner.nextDouble();


        //Get years
        System.out.print("Enter loan period (y) -> ");
        int years = scanner.nextInt();

        //get interest rate and turning it to a decimal
        System.out.print("Enter interest rate -> ");
        double interest = scanner.nextDouble() / 100;

      /*  System.out.println("\n Choose the term");
        System.out.println("------------------");
        System.out.println("\t 1) 10-year");
        System.out.println("\t 2) 15-year");
        System.out.println("\t 3) 20-year");
        System.out.println("\t 4) 25-year");
        System.out.println("\t 5) 30-year");
        System.out.print("--> ");
        int termChoice = scanner.nextInt();




        switch (termChoice) {
            case 1:
                years = 10;

                interest = 5.0;
                if (principal < 100000) {
                    break;
                } else if (principal > 100000 && principal <= 150000) {
                    interest = interest + 0.25;
                } else if (principal > 150000 && principal <= 200000) {
                    interest = interest + 0.5;
                } else if (principal > 200000 && principal <= 300000) {
                    interest = interest + 0.75;
                } else {
                    System.out.println("Invalid input");
                    return;
                }
                break;

            case 2:
                years = 15;

                interest = 5.5;


                if (principal < 100000) {
                    break;
                } else if (principal > 100000 && principal <= 150000) {
                    interest = interest + 0.25;
                } else if (principal > 150000 && principal <= 200000) {
                    interest = interest + 0.5;
                } else if (principal > 200000 && principal <= 300000) {
                    interest = interest + 0.75;
                } else {
                    System.out.println("Invalid input");
                    return;
                }
                break;
            case 3:
                years = 20;
                interest = 6.0;

                if (principal < 100000) {
                    break;
                } else if (principal > 100000 && principal <= 150000) {
                    interest = interest + 0.25;
                } else if (principal > 150000 && principal <= 200000) {
                    interest = interest + 0.5;
                } else if (principal > 200000 && principal <= 300000) {
                    interest = interest + 0.75;
                } else {
                    System.out.println("Invalid input");
                    return;
                }
                break;
            case 4:
                years = 25;

                interest = 6.5;

                if (principal < 100000) {
                    break;
                } else if (principal > 100000 && principal <= 150000) {
                    interest = interest + 0.25;
                } else if (principal > 150000 && principal <= 200000) {
                    interest = interest + 0.5;
                } else if (principal > 200000 && principal <= 300000) {
                    interest = interest + 0.75;
                } else {
                    System.out.println("Invalid input");
                    return;
                }
                break;
            case 5:
                years = 30;

                interest = 7;

                if (principal < 100000) {
                    break;
                } else if (principal > 100000 && principal <= 150000) {
                    interest = interest + 0.25;
                } else if (principal > 150000 && principal <= 200000) {
                    interest = interest + 0.5;
                } else if (principal > 200000 && principal <= 300000) {
                    interest = interest + 0.75;
                } else {
                    System.out.println("Invalid input");
                    return;
                }
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }*/



        //M = P × (i * (1 + i )^n / ( (1 + i)^n ) - 1)
        // i = interest /12
        double i = interest / 12;

        //n = years * 12
        int n = years * 12;

        //top = i * (1 + i )^n

        double top = i * (Math.pow(1 + i, n));

        //bottom = ( (1 + i)^n ) - 1
        double bottom = (Math.pow(1 + i, n)) - 1;

        //M = P (top /bottom)
        double monthlyPayments = principal * (top / bottom);

        //Total Interest = (M * n) - principal
        double totalInterest = (monthlyPayments * n) - principal;

        double total = monthlyPayments * n;
        System.out.println("\n\n\t\tPayment Plan:");
        System.out.println("--------------------------");
        System.out.printf("Loan Amount--> $%.2f\n", principal);
        System.out.printf("Interest rate--> %.3f%% \n", interest * 100);
        System.out.printf("Loan Length(years)--> %d \n", years);
        System.out.printf("Monthly Payments--> $%.2f \n", monthlyPayments);
        System.out.printf("Total Interest Accumulated--> $%.2f\n", totalInterest);
        System.out.printf("Actual Total--> $%.2f ", total);



    }
}
