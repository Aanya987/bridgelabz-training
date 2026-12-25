package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

public class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weightInPounds = input.nextDouble();
        double weightInKilograms = weightInPounds * 2.2;

        System.out.println("The weight of the person in pound is " + weightInPounds
                + " and in kg is " + weightInKilograms);
        input.close();
    }
}

