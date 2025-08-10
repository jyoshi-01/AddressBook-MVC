package com.addressbookmvc.view;

import com.addressbookmvc.model.Contact;
import java.util.List;

public class AddressBookView {
    public void displayContacts(List<Contact> contacts) {
        System.out.println("------ Address Book ------");
        for (Contact c : contacts) {
            System.out.println(c);
        }
        System.out.println("--------------------------");
    }
}
