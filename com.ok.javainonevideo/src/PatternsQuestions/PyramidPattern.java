package PatternsQuestions;

import java.util.Scanner;

/*
* 2. Pyramid Star Pattern ⭐⭐⭐
Problem Statement:
Write a program that takes an integer n as input and prints a pyramid pattern of stars. The pyramid should have n rows, with the first row having 1 star, second row having 3 stars, and so on.
Input Format:

Single integer n (1 ≤ n ≤ 15)

Output Format:

Print a pyramid with n rows, each row centered with appropriate spaces

Example 1:
Input: 4
Output:
   *
  ***
 *****
*******
*
* */
public class PyramidPattern {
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

    }

}
