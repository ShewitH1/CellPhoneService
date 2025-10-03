package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        CELLPHONE phone = new CELLPHONE();

        Scanner scnr = new Scanner(System.in);
        System.out.print("What is the serial number?");
        int serial_number = scnr.nextInt();
        phone.setSerialNumber(serial_number);
        scnr.nextLine();


        System.out.print("What model is the phone?");
        String model = scnr.nextLine();
        phone.setModel(model);

        System.out.print("Who is the carrier?");
        String carrier = scnr.nextLine();
        phone.setCarrier(carrier);

        System.out.print("What is the phone number?");
        String phone_number = scnr.nextLine();
        phone.setPhoneNumber(phone_number);

        System.out.print("Who is the owner of the phone?");
        String owner = scnr.nextLine();
        phone.setOwner(owner);

        System.out.println();

        System.out.println("---------Step 1--------");

        System.out.println("Serial Number: " + phone.getSerialNumber());
        System.out.println("Model: " + phone.getModel());
        System.out.println("Carrier: " + phone.getCarrier());
        System.out.println("Phone Number: " + phone.getPhoneNumber());
        System.out.println("Owner: " + phone.getOwner());

        System.out.println();
        System.out.println("---------Step 2--------");
        phone.dial("855-555-2222");


        System.out.println();
        System.out.println("---------Step 3--------");
        display(phone);

        phone.dial(phone.getPhoneNumber());



        System.out.println();
        System.out.println("---------Step 4--------");

        CELLPHONE phone2 = new CELLPHONE(3243242, "Samsung", "T-Mobile", "222-222-2222", "Matt");

        display(phone2);

        System.out.println();
        System.out.println("---------Step 5: dial new phone one another--------");

        phone.dial(phone2.getPhoneNumber());
        phone2.dial(phone.getPhoneNumber());


        System.out.println();
        System.out.println("---------Step 6: Overloading dial method --------");

        phone2.dial(phone);







    }

    // Part-tep 3
    public static void display(CELLPHONE cellPhone){
        System.out.println("---------------------");
        System.out.println("Cell Phone [SN: " + cellPhone.getSerialNumber() + "]");
        System.out.println("    Owner: " + cellPhone.getOwner());
        System.out.println("    Model: " + cellPhone.getModel());
        System.out.println("    Number: " + cellPhone.getPhoneNumber() );

    }
}
