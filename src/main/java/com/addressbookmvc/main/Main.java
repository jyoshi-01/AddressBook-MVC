package com.addressbookmvc.main;

import com.addressbookmvc.controller.AddressBookController;
import com.addressbookmvc.model.AddressBook;
import com.addressbookmvc.view.AddressBookView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AddressBook model = new AddressBook();
        AddressBookView view = new AddressBookView();
        AddressBookController controller = new AddressBookController(model, view);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of contacts to add: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for contact " + (i + 1) + ":");

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Phone: ");
            String phone = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            controller.addContact(name, phone, email);
        }

        System.out.println("\nContacts in Address Book:");
        controller.showContacts();

        sc.close();
    }
}
