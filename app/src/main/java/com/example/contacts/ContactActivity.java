package com.example.contacts;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class ContactActivity extends AppCompatActivity {
    Contact contact;
    TextView txtName, txtNumber;
    FloatingActionButton btnDial;
    String name="";
    String number ="";
    int index =0;
    int editPos = -1;
    ImageView imgAvatar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_contact);

        txtName = findViewById(R.id.txtName);
        txtNumber = findViewById(R.id.txtNumber);
        imgAvatar = findViewById(R.id.imgAvatar);

        Intent intent = getIntent();

        if(intent.hasExtra("position")){
            editPos = intent.getIntExtra("position", -1);
            name = intent.getStringExtra("name");
            number = intent.getStringExtra("number");
            index = intent.getIntExtra("iconIndex", 0);

            txtName.setText(name);
            txtNumber.setText(number);
            setAvatarImage();

        }else{
            index = 0;
            setAvatarImage();
        }
    }


    public void onSaveContact(View view) {

        name = txtName.getText().toString();
        number = txtNumber.getText().toString();;

        if(editPos==-1){
            contact = new Contact(name, number, index);
            ContactManager.getInstance().addContact(contact);

        }else{
            contact = ContactManager.getInstance().getContacts().get(editPos);
            contact.name = name;
            contact.cellNumber = number;
            contact.iconIndex = index;
        }
         ContactManager.getInstance().saveContacts(this);

        Toast.makeText(this, "Contact Saved", Toast.LENGTH_LONG).show();
        finish();
    }

    public void onDialContact(View view) {
        number = txtNumber.getText().toString();
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + number));
        startActivity(intent);
    }

    public void onChangeImage(View view) {
        index++;
        if(index>9){
            index = 0;
        }

        setAvatarImage();
    }

    private void setAvatarImage() {

        switch (index) {

            case 0:
                imgAvatar.setImageResource(R.drawable.avatar_01);
                break;
            case 1:
                imgAvatar.setImageResource(R.drawable.avatar_02);
                break;
            case 2:
                imgAvatar.setImageResource(R.drawable.avatar_03);
                break;
            case 3:
                imgAvatar.setImageResource(R.drawable.avatar_04);
                break;
            case 4:
                imgAvatar.setImageResource(R.drawable.avatar_05);
                break;
            case 5:
                imgAvatar.setImageResource(R.drawable.avatar_06);
                break;
            case 6:
                imgAvatar.setImageResource(R.drawable.avatar_07);
                break;
            case 7:
                imgAvatar.setImageResource(R.drawable.avatar_08);
                break;
            case 8:
                imgAvatar.setImageResource(R.drawable.avatar_09);
                break;
            case 9:
                imgAvatar.setImageResource(R.drawable.avatar_10);
                break;
            default:
                imgAvatar.setImageResource(R.drawable.avatar_pokemon);
        }
    }


}