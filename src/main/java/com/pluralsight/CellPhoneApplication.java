package com.pluralsight;
import java.util.*;
/*Prompts user for telephone information and displays information in organized format*/
public class CellPhoneApplication {
    //Prompts the user with a message and returns the text the user enters
    static Scanner scanner = new Scanner(System.in);

    public static String promptForString(String text){
        System.out.print(text);
        return scanner.nextLine();
    }
    //Prompts the user with a message and returns the integer user enters.
    public static int promptForInt(String text){
        System.out.print(text);
        return Integer.parseInt(scanner.nextLine());
    }
    /*Prompts user for phone information and creates a CellPhone object, and
    * displays the formatted phone information.*/
    public static void main(String[] args){
        CellPhone c1 = new CellPhone(0,"","","","");
        c1.setSerialNumber(promptForInt("What is the serial number? "));
        c1.setModel(promptForString("What model is the phone? "));
        c1.setCarrier(promptForString("Who is the carrier? "));
        c1.setPhoneNumber(promptForString("What is your phone number? "));
        c1.setOwner(promptForString("Who is the owner of the phone? "));

        //Used the getters to display the cellphone information.
        System.out.println("---Cellphone Information---");
        System.out.println("Serial Number: " + c1.getSerialNumber());
        System.out.println("Model: " + c1.getModel());
        System.out.println("Carrier: " + c1.getCarrier());
        System.out.println("Phone Number: " + c1.getPhoneNumber());
        System.out.println("Owner: " + c1.getOwner());
        
        //Uses the toString method to display cellphone information.
        System.out.print(c1);
    }
}
