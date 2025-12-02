package com.example.ss01_sx2.BT1;

import java.util.Scanner;

public class BT1_circle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap vao ban kinh: ");
        double radius = sc.nextDouble();

        double area = Math.PI * (Math.pow(radius, 2));

        System.out.println("Area of Circle = "+area);
    }
}
