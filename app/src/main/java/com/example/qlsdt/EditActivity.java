package com.example.qlsdt;
import  android.os.Bundle;
import android.view.View;
import  android.widget.*;

import androidx.annotation.Nullable;
import  androidx.appcompat.app.AppCompatActivity;

import com.example.qlsdt.Crud.Crud;

public class EditActivity  extends AppCompatActivity{
    Crud crud;
    EditText txtten;
    EditText txtsdt;
    EditText txtemail;
    Button btnadd;
    ImageView btnback;
    int contactId;

    protected void onCreate(@Nullable Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addphone);
        crud=new Crud(this);
        txtten=findViewById(R.id.txtten);
        txtsdt=findViewById(R.id.txtsdt);
        txtemail=findViewById(R.id.txtemail);
        btnadd=findViewById(R.id.btnadd);
        btnback=findViewById(R.id.btnback);
        contactId=getIntent().getIntExtra("contact_id",-1);
        if(contactId!=-1){
            QLSDT contact=crud.getContactByID(contactId);
            txtten.setText(contact.getName());
            txtsdt.setText(contact.getSdt());
            txtemail.setText(contact.getEmail());
        }
        btnadd.setOnClickListener(v->{
            edit();

        });
        btnback.setOnClickListener(v->{
            onBackPressed();
        });
        txtten.setEnabled(true);
        txtten.setFocusable(true);
        txtten.setFocusableInTouchMode(true);

        txtsdt.setEnabled(true);
        txtsdt.setFocusable(true);
        txtsdt.setFocusableInTouchMode(true);

        txtemail.setEnabled(true);
        txtemail.setFocusable(true);
        txtemail.setFocusableInTouchMode(true);

        btnadd.setVisibility(View.VISIBLE);
        btnadd.setText("Lưu");

    }
    public void  edit(){
        String ten=txtten.getText().toString().trim();
        String sdt=txtsdt.getText().toString().trim();
        String email=txtemail.getText().toString().trim();
        if (ten.isEmpty()){
            txtten.setError("Chưa nhập tên");
            return;

        }
        if (sdt.isEmpty()){
            txtsdt.setError("Chưa nhập số điện thoại");
            return;
        }


        if(sdt.length()==10){
            if(sdt.matches("\\d{10}")){

                try{
                    crud.edit(contactId,ten, sdt, email);
                    Toast.makeText(this,"Sửa thành công",Toast.LENGTH_SHORT).show();
                    finish();
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }


            }
        }
    }
}
