package com;
//this would be my superclass since its my base
public class Person {
    protected String name;
    protected String country;
    protected int yearsInUS;
    protected boolean criminalRecord;

//constructor it assigns values to name, country, yearsInUS, criminalRecord
    public Person(String name, String country, int yearsInUS, boolean criminalRecord) {
        this.name = name;
        this.country = country;
        this.yearsInUS = yearsInUS;
        this.criminalRecord = criminalRecord;
    }

//method this calculates a risk factor. it starts with a base of 10, since citizenships are hard to obtain in america, and the other things vary your chances at getting a citizenship
    public double getRiskFactor() {
        double risk = 10;
        if (yearsInUS < 2) risk += 20;
        if (criminalRecord) risk += 40;
        return risk;
    }

    @Override
    public String toString() {
        return "Name: " + name +
               "\nCountry: " + country +
               "\nYears in U.S.: " + yearsInUS +
               "\nCriminal Record: " + (criminalRecord ? "Yes" : "No");
    }
}
