public class UnitCinverterWithout {

    // Method does BOTH: conversion + formatting (violates SRP)
    public String metersToKilometers(double meters) {
        double result = meters / 1000;   // conversion logic
        return result + " km";           // mixing formatting + logic
    }

    // Another method also mixes conversion + formatting
    public String celsiusToFahrenheit(double celsius) {
        double result = (celsius * 9/5) + 32;
        return result + " °F";
    }

    // Another messy method (different unit)
    public String fahrenheitToCelsius(double fahrenheit) {
        double result = (fahrenheit - 32) * 5/9;
        return result + " °C";
    }
//    another messy methods will be adding based on requirement in this single class
     public static void main(String[] args)
     {
         UnitCinverterWithout unit=new UnitCinverterWithout();
         System.out.println(unit.metersToKilometers(32));
     }
}
