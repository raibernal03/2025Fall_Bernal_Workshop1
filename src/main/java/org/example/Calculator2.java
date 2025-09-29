package org.example;

import java.util.Scanner;
/*
Term  (Years)	   Small Deposit (< $10k)	    Medium ($10k–$50k)	   Large ($50k+)
----------------------------------------------------------------------------------------
0.25 yr (3 mo)            3.50%	                      3.60%	               3.70%
0.5 yr (6 mo)	          3.75%	                      3.85%	               3.95%
    1 yr	              4.75%	                      4.85%	               5.00%
    2 yrs	              4.50%	                      4.60%	               4.75%
    3 yrs	              4.25%	                      4.35%	               4.50%
    5 yrs	              4.00%	                      4.10%	               4.25%
    */
public class Calculator2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nWELCOME TO FUTURE VALUE CALCULATOR\n");
        //Get deposit
        System.out.print("Deposit amount --> $");
        double deposit = scanner.nextDouble();

        //time will be in years
        System.out.print("Number of years --> ");
        int time = scanner.nextInt();

        System.out.print("Interest rate --> ");
        double interest = scanner.nextDouble();

        /*//Number of years
        System.out.println("Choose a term");
        System.out.println("----------------------");
        System.out.println("\t 1) 3 mo");
        System.out.println("\t 2) 6 mo");
        System.out.println("\t 3) 1 yr 🔥");
        System.out.println("\t 4) 2 yr");
        System.out.println("\t 5) 3 yr");
        System.out.println("\t 6) 5 yr");
        System.out.print("-->");
        int choice = scanner.nextInt();

        //Get interest rate based on time and deposit

        switch (choice) {
            case 1:
                time = .25;
                if (deposit < 10000) {
                    interest = 3.50;
                } else if (deposit >= 10000 && deposit <= 50000) {
                    interest = 3.60;
                } else if (deposit > 50000) {
                    interest = 3.70;
                } else {
                    System.out.println("Invalid deposit value");
                    return;
                }
                break;
            case 2:
                time = .5;
                if (deposit < 10000) {
                    interest = 3.75;
                } else if (deposit >= 10000 && deposit <= 50000) {
                    interest = 3.85;
                } else if (deposit > 50000) {
                    interest = 3.95;
                } else {
                    System.out.println("Invalid deposit value");
                    return;
                }
                break;
            case 3:
                time = 1;
                if (deposit < 10000) {
                    interest = 4.75;
                } else if (deposit >= 10000 && deposit <= 50000) {
                    interest = 4.85;
                } else if (deposit > 50000) {
                    interest = 5.00;
                } else {
                    System.out.println("Invalid deposit value");
                    return;
                }
                break;
            case 4:
                time = 2;
                if (deposit < 10000) {
                    interest = 4.50;
                } else if (deposit >= 10000 && deposit <= 50000) {
                    interest = 4.60;
                } else if (deposit > 50000) {
                    interest = 4.75;
                } else {
                    System.out.println("Invalid deposit value");
                    return;
                }
                break;
            case 5:
                time = 3;
                if (deposit < 10000) {
                    interest = 4.25;
                } else if (deposit >= 10000 && deposit <= 50000) {
                    interest = 4.35;
                } else if (deposit > 50000) {
                    interest = 4.50;
                } else {
                    System.out.println("Invalid deposit value");
                    return;
                }
                break;
            case 6:
                time = 5;
                if (deposit < 10000) {
                    interest = 4.00;
                } else if (deposit >= 10000 && deposit <= 50000) {
                    interest = 4.10;
                } else if (deposit > 50000) {
                    interest = 4.25;
                } else {
                    System.out.println("Invalid deposit value");
                    return;
                }
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }*/

        //exponent 365 * t
        double exponent = 365 * time;

        //interest % -> decimal
        double interestDecimal = interest / 100;

        double inside = 1 + (interestDecimal / 365);

        //FV = P × (1 + (r / 365) )^(365 × t)

        double fv = deposit * (Math.pow(inside, exponent));

        double interestEarned = fv - deposit;


        System.out.printf("\nAmount deposited --> $%.2f\n", deposit);
        System.out.printf("Interest rate earn --> %.2f%%\n", interest);
        System.out.printf("Term Length --> %d(y)\n", time);
        System.out.printf("Ending balance after %d year(s) --> $%.2f\n", time, fv);
        System.out.printf("Interest Earned --> $%.2f", interestEarned);





    }
}
