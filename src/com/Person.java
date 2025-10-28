package com;


public class Person {
    
    protected String name;
    protected String country;
    protected int yearsInUS;
    protected boolean criminalRecord;

    
    public Person(String name, String country, int yearsInUS, boolean criminalRecord) {
        this.name = name;
        this.country = country;
        this.yearsInUS = yearsInUS;
        this.criminalRecord = criminalRecord;
    }

 
    public double getRiskFactor() {
        double risk = 10; // base risk
        if (yearsInUS < 2) risk += 20;
        if (criminalRecord) risk += 40;
        return risk;
    }


    @Override
    public String toString() {
        return "Name: " + name + "\nCountry: " + country +
               "\nYears in U.S.: " + yearsInUS +
               "\nCriminal Record: " + (criminalRecord ? "Yes" : "No");
    }
}
