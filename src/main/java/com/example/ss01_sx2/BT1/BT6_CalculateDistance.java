package com.example.ss01_sx2.BT1;

import java.util.Scanner;

public class BT6_CalculateDistance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhập vào vận tốc trung bình: ");
        float speed = sc.nextFloat();

        System.out.println("Nhập vào thời gian: ");
        float time = sc.nextFloat();

        double distance = speed*time;

        System.out.println("Quãng đường đi được là: "+ distance);

    }
}
