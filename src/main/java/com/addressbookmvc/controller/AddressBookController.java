package com.addressbookmvc.controller;

import com.addressbookmvc.model.AddressBook;
import com.addressbookmvc.model.Contact;
import com.addressbookmvc.view.AddressBookView;

public class AddressBookController {
    private AddressBook model;
    private AddressBookView view;

    public AddressBookController(AddressBook model, AddressBookView view) {
        this.model = model;
        this.view = view;
    }

    public void addContact(String name, String phone, String email) {
        Contact contact = new Contact(name, phone, email);
        model.addContact(contact);
    }

    public void showContacts() {
        view.displayContacts(model.getContacts());
    }
}
