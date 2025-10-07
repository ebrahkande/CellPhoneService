package com.pluralsight;

// import scanner
import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        // Create a new CellPhone object
        CellPhone myPhone = new CellPhone();

        // Create a Scanner object to get input from the user
        Scanner input = new Scanner(System.in);

        System.out.println("Please enter the following cell phone information:");

        // Ask for serial number and set it
        System.out.print("What is the serial number? ");
        int serialNum = Integer.parseInt(input.nextLine());
        myPhone.setSerialNumber(serialNum);

        // Ask for model and set it
        System.out.print("What model is the phone? ");
        String modelName = input.nextLine();
        myPhone.setModel(modelName);

        // Ask for carrier and set it
        System.out.print("Who is the carrier? ");
        String carrierName = input.nextLine();
        myPhone.setCarrier(carrierName);

        // Ask for phone number and set it
        System.out.print("What is the phone number? ");
        String phoneNum = input.nextLine();
        myPhone.setPhoneNumber(phoneNum);

        // Ask for owner and set it
        System.out.print("Who is the owner of the phone? ");
        String ownerName = input.nextLine();
        myPhone.setOwner(ownerName);

        System.out.println("\n--- Displaying Phone Information ---");

        // Use getter methods to get the information and print it
        System.out.println("Serial Number: " + myPhone.getSerialNumber());
        System.out.println("Model: " + myPhone.getModel());
        System.out.println("Carrier: " + myPhone.getCarrier());
        System.out.println("Phone Number: " + myPhone.getPhoneNumber());
        System.out.println("Owner: " + myPhone.getOwner());

        input.close(); // Close the scanner when done
    }
}
