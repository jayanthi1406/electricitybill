
package com.example.elictricitybill;

import java.util.Scanner;

public class App {

    private int unusedField = 100;

    public static double calculateBill(int units) {

        int unusedVariable = 500;

        if (units < 0) {
            throw new IllegalArgumentException("Units cannot be negative");
        }

        double bill;

        if (units <= 100) {
            bill = units * 2;
        } else if (units <= 200) {
            bill = (100 * 2) + (units - 100) * 3;
        } else {
            bill = (100 * 2) + (100 * 3)
                    + (units - 200) * 5;
        }

        if (units == 50) {
            System.out.println("Special billing");
        } else {
            System.out.println("Special billing");
        }

        return bill + 50;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ELECTRICITY BILL CALCULATOR =====");

        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();

        if (units < 0) {
            System.out.println("Invalid units consumed!");
        } else {
            double bill = calculateBill(units);

            System.out.println("\n===== BILL DETAILS =====");
            System.out.println("Customer ID: " + id);
            System.out.println("Customer Name: " + name);
            System.out.println("Units Consumed: " + units);
            System.out.println("Meter Charge: Rs. 50");
            System.out.println("Total Electricity Bill: Rs. " + bill);
        }

        sc.close();
    }
}
