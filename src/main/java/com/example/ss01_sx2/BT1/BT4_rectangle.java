package com.example.ss01_sx2.BT1;

import java.util.Scanner;

public class BT4_rectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Width: ");
        float width = sc.nextFloat();
        System.out.println("Height: ");
        float height = sc.nextFloat();

        float area = width*height;
        float perimeter = 2*(width+height);

        System.out.println("Area = "+area);
        System.out.println("Perimeter = "+perimeter);
    }
}
