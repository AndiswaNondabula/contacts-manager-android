package com.example.contacts;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Contact implements Serializable {
    public String name, cellNumber;
    public int iconIndex;


    public Contact(String name,  String cellNumber, int iconIndex){
        this.name = name;
        this.cellNumber = cellNumber;
        this.iconIndex = iconIndex;
    }

    //I generated dummy data from DeepSeek
    public static List<Contact> getContact() {
        List<Contact> contacts = new ArrayList<>();

        contacts.add(new Contact("Thabo", "0824567892", 8));
        contacts.add(new Contact("Lindiwe","0739123456", 1));
        contacts.add(new Contact("Fatima", "0739123456", 3));
        contacts.add(new Contact("Johan", "0728912345", 4));
        contacts.add(new Contact("Zinhle","0721849201",2 ));
        contacts.add(new Contact("Sipho", "0712345678", 7));
        contacts.add(new Contact("Priscilla", "0823456789", 9));
        contacts.add(new Contact("Michael", "0718392746", 5));
        contacts.add(new Contact("Lerato", "0822749102", 6));
        contacts.add(new Contact("Nosipho", "083 901 2345", 10));
        return contacts;
    }
}
