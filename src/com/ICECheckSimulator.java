//This is for educational purposes and was randomly picked
//this is my main class

package com;
import java.util.Scanner;


public class ICECheckSimulator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("=== ICE Immigration Law Check ===");

     
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your country: ");
        String country = input.nextLine();

        System.out.print("How many years have you lived in the U.S.? ");
        int years = input.nextInt();

        System.out.print("Do you have a criminal record? (true/false): ");
        boolean criminal = input.nextBoolean();
        input.nextLine(); 

        System.out.print("Enter visa type (Student/Work/Refugee/None): ");
        String visa = input.nextLine();

        System.out.print("Do you currently have a job? (true/false): ");
        boolean job = input.nextBoolean();

        System.out.print("Do you speak English? (true/false): ");
        boolean english = input.nextBoolean();

        Immigrant immigrant = new Immigrant(name, country, years, criminal, visa, job, english);

        System.out.println("\nProcessing your information...\n");
        System.out.println(immigrant);

        String status = immigrant.calculateLegalStatus();
        double risk = immigrant.calculateDeportationRisk();

        System.out.println("\nCurrent Legal Status: " + status);
        System.out.printf("Deportation Risk Score: %.1f%%\n", risk);


        String[] events = {
            "You passed your annual review successfully.",
            "ICE conducted a surprise visit but found no issues.",
            "You were selected for a random interview.",
            "Your paperwork is under further review.",
            "A friendly officer praised your record."
        };
        int randomEvent = (int)(Math.random() * events.length);
        System.out.println("Random ICE Event: " + events[randomEvent]);

        input.close();
    }
}
