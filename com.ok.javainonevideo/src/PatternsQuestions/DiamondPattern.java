package PatternsQuestions;

import java.util.Scanner;

/*
* 4. Diamond Star Pattern ⭐⭐
Problem Statement:
Write a program that takes an integer n as input and prints a diamond pattern of stars. The diamond consists of a pyramid followed by an inverted pyramid.
Input Format:

Single integer n (1 ≤ n ≤ 10) - represents the number of rows in the upper half

Output Format:

Print a diamond pattern with 2*n - 1 total rows

Example 1:
Input: 4
Output:
   *
  ***
 *****
*******
 *****
  ***
   *
* */
public class DiamondPattern {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        for(int i = 1 ; i <= n ; i++){
            for(int s = 1; s <= n - i; s++){
                System.out.print(" ");
            }
            for(int j = 1; j <= 2 * i - 1; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i = n - 1; i >= 1 ; i--){
            for(int s = i; s < n ; s++){
                System.out.print(" ");
            }
            for(int j = 1; j <= 2 * i - 1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
