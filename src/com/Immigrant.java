package com;
import java.util.Random;
//subclass because it extends person

 
public class Immigrant extends Person {
  
    private String visaType;
    private boolean hasJob;
    private boolean speaksEnglish;

 //this is my constructor
 //it calls super to set base info for person. it sets visaType, hasJob, and speaksEnglish. this will help you understand your overall immigration profile and understand your likelihood of a cititzen acceptance. (again this is not about immigration deportation itself, but about citizen acceptance rate.)
    public Immigrant(String name, String country, int yearsInUS, boolean criminalRecord, 
                     String visaType, boolean hasJob, boolean speaksEnglish) {
        super(name, country, yearsInUS, criminalRecord);
        this.visaType = visaType;
        this.hasJob = hasJob;
        this.speaksEnglish = speaksEnglish;
    }

//method that uses if/else that checks on visaType, yearsInUS, speaksEnglish, hasJob and then it will return one of the strings (ex:  "Elligible for greeen card application.")
  
    public String calculateLegalStatus() {
        if (visaType.equalsIgnoreCase("None")) {
            if (yearsInUS > 5 && speaksEnglish) {
                return "Eligible for Green Card Application";
            } else {
                return "Illegal Resident";
            }
        } else if (visaType.equalsIgnoreCase("Student") && yearsInUS > 6) {
            return "Visa Expired";
        } else if (visaType.equalsIgnoreCase("Work") && !hasJob) {
            return "Work Visa Invalid";
        } else {
            return "Legal Resident";
        }
    }


    public double calculateDeportationRisk() {
        Random rand = new Random();
        double baseRisk = super.getRiskFactor();
        double randomFactor = rand.nextDouble() * 20; 
        double englishBonus = speaksEnglish ? -10 : 10;
        double jobBonus = hasJob ? -15 : 5;

        double totalRisk = Math.max(0, Math.min(100, baseRisk + randomFactor + englishBonus + jobBonus));
        return totalRisk;
    }

    
    public String toString() {
        return super.toString() +
               "\nVisa Type: " + visaType +
               "\nHas Job: " + (hasJob ? "Yes" : "No") +
               "\nSpeaks English: " + (speaksEnglish ? "Yes" : "No");
    }
}
