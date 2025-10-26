package com.example.qlsdt;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.example.qlsdt.Crud.Crud;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText txtsearch;


    Crud crud;
    List<QLSDT> contacts;
    ContactAdapter contactAdapter;
    ListView listView;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mainactivity1);


        crud = new Crud(this);
        txtsearch = findViewById(R.id.txtsearch);
        ImageButton btnAdd;
        contacts=crud.getcontacts();
        listView=findViewById(R.id.list);


        if (contacts == null) contacts = new ArrayList<>();


        contactAdapter=new ContactAdapter(this,contacts);




        listView.setAdapter(contactAdapter);
        listView.setOnItemClickListener((parent, view, position, id) ->
        {
            QLSDT sdt=contacts.get(position);

            Intent intent=new Intent(MainActivity.this,DetailActivity.class);
            intent.putExtra("id",sdt.getId());
            startActivity(intent);

        });







    }





}
