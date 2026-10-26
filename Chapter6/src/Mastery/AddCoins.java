/*

  Program:AddCoins.java
  Date: October 26 2026


  Purpose:  Create an AddCoins application that prompts the user for the number of pennies, nickels, dimes, and quarters, and then displays their total dollar amount.



 */
package Mastery;

import java.util.Scanner;

public class AddCoins {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("--- Coin Calculator ---");
        
        System.out.print("Enter number of quarters: ");
        int q = scanner.nextInt();
        
        System.out.print("Enter number of dimes: ");
        int d = scanner.nextInt();
        
        System.out.print("Enter number of nickels: ");
        int n = scanner.nextInt();
        
        System.out.print("Enter number of pennies: ");
        int p = scanner.nextInt();
        
        // Calling the method to get the formatted string
        String finalTotal = getDollarAmount(p, n, d, q);
        
        System.out.println();
        System.out.println("Total: " + finalTotal);
        
        scanner.close();
    }

    public static String getDollarAmount(int pennies, int nickels, int dimes, int quarters) {
        // Calculate total cents first
        int totalCents = (quarters * 25) + (dimes * 10) + (nickels * 5) + pennies;
        
        // Divide by 100.0 to keep the decimal places
        double dollars = totalCents / 100.0;
        
        // This forces Java to always show 2 decimal places (so $0.50 instead of $0.5)
        String formattedDollars = String.format("%.2f", dollars);
        
        String result = "$" + formattedDollars;
        
        return result;
    }
}

/* Screen Dump
 
 --- Coin Calculator ---
Enter number of quarters: 3
Enter number of dimes: 2
Enter number of nickels: 1
Enter number of pennies: 8

Total: $1.08
 
 --- Coin Calculator ---
Enter number of quarters: 500
Enter number of dimes: 250
Enter number of nickels: 100
Enter number of pennies: 50

Total: $155.50

 */
