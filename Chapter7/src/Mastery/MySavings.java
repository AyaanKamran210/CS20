/*

Program: MySaving.java
Date: November 30 2026


Purpose: Create a MySavings application that displays a menu of choices for entering pennies, nickels, dimes, and quarters into a piggy bank and then prompts the user to make a selection. 



 */
package Mastery;

import java.util.Scanner;

import java.text.NumberFormat;

public class MySavings {

    public static void main(String[] args) {
        PiggyBank bank = new PiggyBank();
        Scanner input = new Scanner(System.in);
        NumberFormat money = NumberFormat.getCurrencyInstance();
        int choice;

        do {
            System.out.println("1. Show total in bank.");
            System.out.println("2. Add a penny.");
            System.out.println("3. Add a nickel.");
            System.out.println("4. Add a dime.");
            System.out.println("5. Add a quarter.");
            System.out.println("6. Take money out of bank.");
            System.out.println("Enter 0 to quit");
            System.out.print("Enter you choice: ");
            choice = input.nextInt();

            if (choice == 1) {
                System.out.println(money.format(bank.getTotal()));
            } else if (choice == 2) {
                bank.addPenny();
            } else if (choice == 3) {
                bank.addNickel();
            } else if (choice == 4) {
                bank.addDime();
            } else if (choice == 5) {
                bank.addQuarter();
            } else if (choice == 6) {
                bank.takeOutMoney();
            }
        } while (choice != 0);

        input.close();
    }
}
