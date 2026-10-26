/*
 
  Program:PerfectIntegers.java
  Date: October 26 2026


  Purpose: Create a PerfectIntegers application that displays all perfect integers up to 100.
 
 
 
 */
package Mastery;

public class PerfectIntegers {

    public static void main(String[] args) {
        System.out.println("--- Perfect Numbers Up To 100 ---");
        
        // Loop through every number from 1 to 100
        for (int i = 1; i <= 100; i++) {
            // Call the boolean method to check the number
            if (isPerfect(i)) {
                System.out.println(i + " is a perfect number!");
            }
        }
    }

    public static boolean isPerfect(int num) {
        // 1 or lower can't be a perfect number
        if (num <= 1) {
            return false;
        }
        
        int sumOfFactors = 0;
        
        // Check every number from 1 up to (but not including) the number itself
        for (int i = 1; i < num; i++) {
            // If the remainder is 0, it means 'i' is a factor
            if (num % i == 0) {
                sumOfFactors = sumOfFactors + i; // add it to our total
            }
        }
        
        // See if the sum matches the original number
        if (sumOfFactors == num) {
            return true;
        } else {
            return false;
        }
    }
}

/* Screen Dump

--- Perfect Numbers Up To 100 ---
6 is a perfect number!
28 is a perfect number!

--- Perfect Numbers Up To 100 ---
6 is a perfect number!
28 is a perfect number!

*/