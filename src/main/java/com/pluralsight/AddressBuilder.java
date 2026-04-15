package com.pluralsight;
import java.util.*;
public class AddressBuilder {
    static Scanner scanner = new Scanner(System.in);
    public static String promptForString(String text){
        System.out.print(text);
        return scanner.nextLine();
    }
    public static void main(String[] args){
        System.out.println("Please provide the following information: ");
        StringBuilder billingAddress = new StringBuilder();
        StringBuilder shippingAddress = new StringBuilder();

        String name = promptForString("Full name: ");

        billingAddress.append(promptForString("Billing street: ") + "\n");
        billingAddress.append(promptForString("Billing city: ") + " ");
        billingAddress.append(promptForString("Billing state: ") + ", ");
        billingAddress.append(promptForString("Billing zip: ") + "\n");

        shippingAddress.append(promptForString("Shipping street: ") + "\n");
        shippingAddress.append(promptForString("Shipping city: ") + " ");
        shippingAddress.append(promptForString("Shipping state: ") + ", ");
        shippingAddress.append(promptForString("Shipping zip: ") + "\n");

        System.out.println("\n" + name + "\n");
        System.out.println("Billing Address:\n" + billingAddress);
        System.out.println("Shipping Address:\n" + shippingAddress);

    }
}
