package PatternsQuestions;

import java.util.Scanner;
/*
* 1. Square Star Pattern ⭐⭐⭐
Problem Statement:
Write a program that takes an integer n as input and prints a square pattern of stars (*) with side length n.
Input Format:

Single integer n (1 ≤ n ≤ 20)

Output Format:

Print a square of stars with n rows and n columns
Input: 4
Output:
****
****
****
****
* * */
public class SquarePattern {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        for(int i = 0 ; i < n ;i++){
            for(int j =0; j < n; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        scn.close();
    }
}
