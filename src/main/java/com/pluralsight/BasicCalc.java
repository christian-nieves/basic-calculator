package com.pluralsight;

import java.util.Scanner;

public class BasicCalc {
    public static void main(String[] args) {

        Scanner myScanner = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        float firstNumber = myScanner.nextFloat();

        System.out.println("Enter the second number: ");
        float secondNumber = myScanner.nextFloat();
        myScanner.nextLine();

        System.out.println("Possible Calculations:");
        System.out.println("(A)dd");
        System.out.println("(S)ubtract");
        System.out.println("(M)ultiply");
        System.out.println("(D)ivide");

        System.out.println(" ");

        System.out.println("Please select an option: ");
        String calculation = myScanner.nextLine();

        float total = firstNumber * secondNumber;

        System.out.println(firstNumber + " * " + secondNumber + " = " + total);

        myScanner.close();







    }
}
