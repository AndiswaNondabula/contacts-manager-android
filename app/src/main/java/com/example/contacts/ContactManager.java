package com.example.contacts;

import android.content.Context;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class ContactManager {
    private static ContactManager instance;
    private List<Contact> contacts;
    private static final String FILE_NAME = "contacts.dat";

    private ContactManager(){
        contacts = new ArrayList<>();
    }

    public static ContactManager getInstance(){
        if(instance==null){
            instance= new ContactManager();
        }
        return instance;
    }

    public List<Contact> getContacts(){
        return contacts;
    }

    public void addContact(Contact contact){
        contacts.add(contact);
    }

    public void saveContacts(Context context){
        try{
            FileOutputStream fos = context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(contacts);
            oos.close();

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void loadContacts(Context context){
        try{
            FileInputStream fis = context.openFileInput(FILE_NAME);
            ObjectInputStream ois = new ObjectInputStream(fis);
            contacts = (List<Contact>) ois.readObject();
            ois.close();



        }catch(Exception e){
            contacts = Contact.getContact();
            saveContacts(context);
        }
    }
}
