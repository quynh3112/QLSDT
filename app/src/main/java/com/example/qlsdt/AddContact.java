package com.example.qlsdt;
import  android.os.Bundle;

import androidx.annotation.Nullable;
import  androidx.appcompat.app.AppCompatActivity;
import android.widget.*;

import com.example.qlsdt.Crud.Crud;

public class AddContact  extends AppCompatActivity{
    TextView txtten;
    TextView txtsdt;
    TextView txtemail;
    ;
    Crud crud;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_addphone);
        crud=new Crud(this);
        txtten=findViewById(R.id.txtten);
        txtsdt=findViewById(R.id.txtsdt);
        txtemail=findViewById(R.id.txtemail);
        ImageView btnback;
        btnback=findViewById(R.id.btnback);
        Button btnadd;
        btnadd=findViewById(R.id.btnadd);
        btnadd.setOnClickListener(v->{

            if (addcontact()){
                onBackPressed();
            }


        });
        btnback.setOnClickListener(v -> {
            onBackPressed();
        });





    }
    public boolean addcontact(){
        String ten=txtten.getText().toString().trim();
        String sdt=txtsdt.getText().toString().trim();
        String email=txtemail.getText().toString().trim();
        if (ten.isEmpty()){
            txtten.setError("Chưa nhập tên");
            return false;

        }
        else if (sdt.isEmpty()){
            txtsdt.setError("Chưa nhập số điện thoại");
            return false;
        }
        else if(crud.ktra(sdt)){
            txtsdt.setError("Số điện thoại đã tồn tại");
            return false;
        }
        else if(sdt.length()==10){
            if(sdt.matches("\\d{10}")){

                try{
                        crud.addPhone(ten, sdt, email);
                        Toast.makeText(this,"Thêm thành công",Toast.LENGTH_SHORT).show();
                        finish();
                        return true;
                    }
                catch (Exception exception) {
                        exception.printStackTrace();
                    }


            }
            else {
                txtsdt.setError("Không phải là số");
                return false;
            }

        }
        else {
            txtsdt.setError("Số điện thoại không hợp lệ");
        }


        return false;
    }

}
