package com.example.qlsdt;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.qlsdt.Crud.Crud;

import java.util.List;

public class ContactAdapter extends BaseAdapter {
    private List<QLSDT> sdtList;
    private Context context;
    public  ContactAdapter(Context context,List<QLSDT> sdtList){
        this.context=context;
        this.sdtList=sdtList;
    }


    @Override
    public int getCount() {
        return sdtList.size();
    }

    @Override
    public Object getItem(int position) {
        return sdtList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return sdtList.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if(convertView==null){
            convertView=LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contacts,parent,false);



        }
        TextView txtten,txtsdt;
        txtten=convertView.findViewById(R.id.txtten);
        txtsdt=convertView.findViewById(R.id.txtsdt);
        QLSDT sdt=sdtList.get(position);
        txtsdt.setText(sdt.getSdt());
        txtten.setText(sdt.getName());

        return  convertView;

    }
}
