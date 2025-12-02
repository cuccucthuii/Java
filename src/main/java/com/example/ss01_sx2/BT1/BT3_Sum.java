package com.example.ss01_sx2.BT1;

import java.util.Scanner;

public class BT3_Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("numerator1: ");
        int numerator1 = sc.nextInt();

        System.out.println("denominator1: ");
        int denominator1 = sc.nextInt();

        System.out.println("numerator2: ");
        int numerator2 = sc.nextInt();

        System.out.println("denominator2: ");
        int denominator2 = sc.nextInt();

        int total1 = (numerator1 * denominator2) +  (denominator1 * numerator2);

        int total2 =  (denominator1 * denominator2);

        System.out.println("total 1 = "+total1);
        System.out.println("total 2 = "+total2);

    }
}
