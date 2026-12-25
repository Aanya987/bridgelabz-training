package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

public class TravelComputationInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter traveller name: ");
        String name = input.nextLine();
        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();
        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();
        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        System.out.print("Enter distance from starting city to via city in miles: ");
        double distanceFromToVia = input.nextDouble();
        System.out.print("Enter distance from via city to destination in miles: ");
        double distanceViaToFinalCity = input.nextDouble();
        System.out.print("Enter first travel time in hours: ");
        int firstHours = input.nextInt();
        System.out.print("Enter first travel time in minutes: ");
        int firstMinutes = input.nextInt();
        System.out.print("Enter second travel time in hours: ");
        int secondHours = input.nextInt();
        System.out.print("Enter second travel time in minutes: ");
        int secondMinutes = input.nextInt();

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTimeMinutes = firstHours * 60 + firstMinutes + secondHours * 60 + secondMinutes;
        int totalHours = totalTimeMinutes / 60;
        int remainingMinutes = totalTimeMinutes % 60;

        System.out.println(name + " travelled from " + fromCity + " to " + toCity + " via " + viaCity
                + ". Total distance is " + totalDistance + " miles and total time is "
                + totalHours + " hours " + remainingMinutes + " minutes.");
        input.close();
    }
}

