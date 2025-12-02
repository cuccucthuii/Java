package com.example.ss01_sx2.BT1;

import java.util.Scanner;

public class BT2_numerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nhap vao A: ");
        int firstNumber = sc.nextInt();
        System.out.println("Nhap vao B: ");
        int secondNumber = sc.nextInt();

        int sum = firstNumber+secondNumber;
        int sub = firstNumber-secondNumber;
        int mul = firstNumber*secondNumber;
        int div = firstNumber/secondNumber;
        int rem = firstNumber%secondNumber;

        System.out.println("Ket Qua");
        System.out.println("First Number = "+firstNumber);
        System.out.println("Second Number = "+secondNumber);
        System.out.println("Sum = "+sum);
        System.out.println("Sub Number = "+sub);
        System.out.println("Mul Number = "+mul);
        System.out.println("Div Number = "+div);
        System.out.println("Rem Number = "+rem);


    }
}
