package com.pluralsight;

import java.util.Scanner;

public class payRollCalculator{
    public static void main(String[] args) {

        Scanner userInput = new Scanner(System.in);
        System.out.print("What is your name?");
        String name = userInput.nextLine();

        System.out.print("How many hours did you work?");
        float hoursWorked = userInput.nextFloat();

        System.out.print("What is your pay rate?");
        float payRate = userInput.nextFloat();

        float grossPay = hoursWorked * payRate;

        System.out.println("Payroll Summary");
        System.out.println("Employee Name: " + name);
        System.out.println("Total Gross Pay: $" + grossPay);
    }
}
