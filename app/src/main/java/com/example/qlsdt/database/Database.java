package com.example.qlsdt.database;
import android.content.Context;
import  android.database.sqlite.SQLiteDatabase;
import  android.database.sqlite.SQLiteOpenHelper;

public class Database extends SQLiteOpenHelper {
    private static final String Database_name="qlsdt.db";
    private static final int Database_version=2;
    private static final String Table_name="Solienhe";
    private static final String TABLE_CREATE =
            "CREATE TABLE " + Table_name + " (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL, " +
                    "sdt TEXT NOT NULL, " +
                    "email TEXT" +
                    ");";





    public Database(Context context) {
        super(context,Database_name,null,Database_version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLE_CREATE);
        db.execSQL("INSERT INTO " + Table_name + " (name, sdt, email) VALUES ('Nguyễn Tuyết Mai', '0983451199', 'mai@gmail.com')");
        db.execSQL("INSERT INTO " + Table_name + " (name, sdt, email) VALUES (' Tuyết Mai', '0983451190', 'mai@gmail.com')");


    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + Table_name);
            onCreate(db);


    }
}
