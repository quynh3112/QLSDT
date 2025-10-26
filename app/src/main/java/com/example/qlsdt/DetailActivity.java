package com.example.qlsdt;
import  android.os.Bundle;
import android.view.View;
import  android.widget.*;

import androidx.annotation.Nullable;
import  androidx.appcompat.app.AppCompatActivity;

import com.example.qlsdt.Crud.Crud;


public class DetailActivity extends AppCompatActivity {
    TextView txtten;
    TextView txtsdt;
    TextView txtemail;
    Button btnadd;
    Crud crud;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_addphone);
        crud = new Crud(this);
        txtten = findViewById(R.id.txtten);
        txtsdt = findViewById(R.id.txtsdt);
        txtemail = findViewById(R.id.txtemail);
        btnadd = findViewById(R.id.btnadd);
        ImageView btnback;
        btnback=findViewById(R.id.btnback);

        int contactId = getIntent().getIntExtra("id", -1);
        if (contactId != -1) {

            QLSDT contact = crud.getContactByID(contactId);
            if (contact != null) {
                txtten.setText(contact.getName());
                txtsdt.setText(contact.getSdt());
                txtemail.setText(contact.getEmail());
            }

        }
        btnback.setOnClickListener(v->{
            onBackPressed();
        });
        btnadd.setVisibility(View.GONE);
        txtten.setEnabled(false);
        txtsdt.setEnabled(false);
        txtemail.setEnabled(false);

    }

}

