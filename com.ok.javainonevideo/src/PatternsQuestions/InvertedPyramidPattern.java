package PatternsQuestions;

import java.util.Scanner;

/*
* 3. Inverted Pyramid Star Pattern ⭐⭐⭐
Problem Statement:
Write a program that takes an integer n as input and prints an inverted pyramid pattern of stars. The first row should have the maximum number of stars, and each subsequent row should have 2 fewer stars.
Input Format:

Single integer n (1 ≤ n ≤ 15)

Output Format:

Print an inverted pyramid with n rows

Example 1:
Input: 4
Output:
*******
 *****
  ***
   *
* */
public class InvertedPyramidPattern {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        for(int i = n ; i >= 1 ; i--){
            for(int s = i; s < n; s++){
                System.out.print(" ");
            }
            for(int j = 1; j <= 2 * i - 1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
