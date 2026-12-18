package com.example.contacts;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ContactsAdapter extends RecyclerView.Adapter<ContactViewHolder>{
    private View.OnClickListener onClickListener;
    private final List<Contact> contacts;
    private int expandedPos = -1;


    public ContactsAdapter(List<Contact> contacts){
        this.contacts = contacts;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.contact_card,parent,false);
        ContactViewHolder cvh = new ContactViewHolder(view);
        return cvh;
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        Contact contact = contacts.get(position);
        holder.setContact(contact);
        holder.itemView.setOnClickListener(onClickListener);

        if(position==expandedPos){
            holder.actionButtons.setVisibility(View.VISIBLE);
        }else{
            holder.actionButtons.setVisibility(View.GONE);
        }

        holder.contactCard.setOnClickListener(v->{
            int currPos = holder.getBindingAdapterPosition();
            if(currPos == RecyclerView.NO_POSITION){
                return;
            }

            int oldPos = expandedPos;

            if(expandedPos == currPos){
                expandedPos = -1;
            }else{
                expandedPos=currPos;
            }

            if(oldPos != -1){
                notifyItemChanged(oldPos);
            }
            if(expandedPos!=-1){
                notifyItemChanged(expandedPos);
            }
        });

        holder.btnEdit.setOnClickListener(v->{
            int currPos = holder.getBindingAdapterPosition();

            if(currPos== RecyclerView.NO_POSITION){
                return;
            }

            Intent intent = new Intent(v.getContext(), ContactActivity.class);
            intent.putExtra("position", currPos);
            intent.putExtra("name", contact.name);
            intent.putExtra("number", contact.cellNumber);
            intent.putExtra("iconIndex", contact.iconIndex);
            v.getContext().startActivity(intent);
        });

        holder.btnMessage.setOnClickListener(v-> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("smsto:" + contact.cellNumber));
            v.getContext().startActivity(intent);
        });

        holder.btnDial.setOnClickListener(v->{
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + contact.cellNumber));
            v.getContext().startActivity(intent);
        });
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    @Override
    public int getItemCount() {
        return contacts.size();
    }



    public Contact get(int position){
        return contacts.get(position);
    }

}

class ContactViewHolder extends RecyclerView.ViewHolder{

    public TextView lblName;
    public TextView lblNumber;
    public ImageView imgAvatar;
    public Contact contact;
    public ImageButton btnEdit, btnMessage, btnDial;
    public CardView contactCard;
    public LinearLayout actionButtons;

    public ContactViewHolder(@NonNull View itemView) {
        super(itemView);
        lblName = itemView.findViewById(R.id.lblName);
        lblNumber = itemView.findViewById(R.id.lblNumber);
        imgAvatar = itemView.findViewById(R.id.imgAvatar);
        btnEdit = itemView.findViewById(R.id.btnEdit);
        btnMessage = itemView.findViewById(R.id.btnMessage);
        btnDial = itemView.findViewById(R.id.btnDial);
        contactCard = itemView.findViewById(R.id.contactCard);
        actionButtons = itemView.findViewById(R.id.actionButtons);
    }

    public void setContact(Contact contact) {
        this.contact = contact;

        lblName.setText(contact.name);
        lblNumber.setText(contact.cellNumber);

        if(imgAvatar!= null){
            switch (contact.iconIndex){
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
}
