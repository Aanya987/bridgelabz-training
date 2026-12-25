package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

public class DoubleOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = input.nextDouble();
        System.out.print("Enter b: ");
        double b = input.nextDouble();
        System.out.print("Enter c: ");
        double c = input.nextDouble();

        double firstResult = a + b * c;
        double secondResult = a * b + c;
        double thirdResult = c + a / b;
        double fourthResult = a % b + c;

        System.out.println("The results of Double Operations are " + firstResult + ", "
                + secondResult + ", " + thirdResult + " and " + fourthResult);
        input.close();
    }
}

