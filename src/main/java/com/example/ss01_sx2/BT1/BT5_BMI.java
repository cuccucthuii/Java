package com.example.ss01_sx2.BT1;

import java.util.Scanner;

public class BT5_BMI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap vao can nang: ");
        float weight = sc.nextFloat();

        System.out.println("Nhap vao chieu cao: ");
        float height = sc.nextFloat();

        float bmi = weight / (height * height);

        System.out.println("MBI = " + bmi);
    }
}
