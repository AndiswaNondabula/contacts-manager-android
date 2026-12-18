package com.example.contacts;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.List;

public class ContactsListActivity extends AppCompatActivity {

    private List<Contact> contacts;
    private ContactsAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_contacts_list);

        RecyclerView lstContact = findViewById(R.id.lstContacts);
        ContactManager.getInstance().loadContacts(this);
        contacts = ContactManager.getInstance().getContacts();

        adapter = new ContactsAdapter(ContactManager.getInstance().getContacts());
        lstContact.setAdapter(adapter);

        RecyclerView.LayoutManager layoutManager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
        lstContact.setLayoutManager(layoutManager);
    }

    @Override
    protected void onResume(){
        super.onResume();
        if(adapter!= null){
            adapter.notifyDataSetChanged();
        }
    }

    public void onAddContact(android.view.View view){
        Intent intent = new Intent(this, ContactActivity.class);
        startActivity(intent);
    }
}