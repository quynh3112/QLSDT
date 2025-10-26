package com.example.qlsdt.Crud;

import android.content.Context;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.qlsdt.QLSDT;
import com.example.qlsdt.database.Database;

import java.util.ArrayList;
import java.util.List;
public class Crud{
    private Database data;
    private static final String Table_name="Solienhe";
    public Crud (Context context){
        data=new Database(context);
    }
    public  void addPhone(String name,String sdt,String email){
        SQLiteDatabase db=data.getWritableDatabase();
        ContentValues values=new ContentValues();
        values.put("name",name);
        values.put("sdt",sdt);
        values.put("email",email);
        db.insert(Table_name,null,values);
        db.close();
    }
    public void edit(int id,String name,String sdt, String email){
        SQLiteDatabase db=data.getWritableDatabase();
        ContentValues values=new ContentValues();
        values.put("name",name);
        values.put("sdt",sdt);
        values.put("email",email);
        db.update(Table_name,values,"id=?",new String[]{String.valueOf(id)});
        db.close();
        
    }
    public List<QLSDT> search(String key) {
        List<QLSDT> list = new ArrayList<>();
        SQLiteDatabase db = data.getReadableDatabase();

        Cursor cursor;
        if (key == null || key.isEmpty()) {
            cursor = db.rawQuery("SELECT * FROM " + Table_name, null);
        } else {
            cursor = db.rawQuery(
                    "SELECT * FROM " + Table_name + " WHERE name LIKE ?",
                    new String[]{"%" + key + "%"}
            );
        }

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String sdt = cursor.getString(cursor.getColumnIndexOrThrow("sdt"));
                String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));

                list.add(new QLSDT(id, name, sdt,email));
            } while (cursor.moveToNext());
        }

        cursor.close();
        return list;
    }

    public List<QLSDT> getcontacts(){
        List <QLSDT> contacts=new ArrayList<>();
        SQLiteDatabase db=data.getReadableDatabase();
        Cursor cursor=db.rawQuery("SELECT * FROM "+ Table_name,null);
        if(cursor.moveToFirst()){
            do{
                int id=cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                String name=cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String sdt=cursor.getString(cursor.getColumnIndexOrThrow("sdt"));
                String email=cursor.getString(cursor.getColumnIndexOrThrow("email"));

                contacts.add(new QLSDT(id,name,sdt,email));


            }
            while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return contacts;

    }
    public boolean ktra(String sdt){
        SQLiteDatabase db=data.getReadableDatabase();
        Cursor cursor=db.rawQuery("Select 1 from "+ Table_name + " where sdt = ?",
                new String[]{sdt.trim()});
        boolean exists=false;
        if (cursor != null) {
            exists = cursor.getCount() > 0;
            cursor.close();
        }

        db.close();
        return exists;


    }
    public QLSDT getContactByID(int id){
        QLSDT contact=null;
        SQLiteDatabase db=data.getReadableDatabase();
        Cursor cursor=db.rawQuery("Select * from "+ Table_name + " Where id =? ",
                new String[]{String.valueOf(id)});
        if (cursor.moveToFirst()) {
            String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
            String sdt = cursor.getString(cursor.getColumnIndexOrThrow("sdt"));
            String email = cursor.getString(cursor.getColumnIndexOrThrow("email"));
            contact = new QLSDT(id, name, sdt, email);
        }
        cursor.close();
        db.close();
        return contact;


    }
    public void deleteContact(int id){
        SQLiteDatabase db=data.getWritableDatabase();
        db.delete(Table_name,"id = ?",new String[]{String.valueOf(id)});
        db.close();

    }





}
