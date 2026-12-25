package com.capgemini.training.programmingelement.level1;

public class EarthVolume {
    public static void main(String[] args) {
        double radiusKm = 6378;
        double volumeKm = (4.0 / 3.0) * Math.PI * radiusKm * radiusKm * radiusKm;
        double milesPerKm = 1.6;
        double radiusMiles = radiusKm / milesPerKm;
        double volumeMiles = (4.0 / 3.0) * Math.PI * radiusMiles * radiusMiles * radiusMiles;

        System.out.println("The volume of earth in cubic kilometers is " + volumeKm
                + " and cubic miles is " + volumeMiles);
    }
}

