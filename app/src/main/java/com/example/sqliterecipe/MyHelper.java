package com.example.sqliterecipe;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class MyHelper extends SQLiteOpenHelper {

    private static final String dbname = "mydb";
    private static final int version = 1;

    public MyHelper(Context context) {
        super(context, dbname, null, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE PRODUCTS(_id INTEGER PRIMARY KEY AUTOINCREMENT, NAME TEXT, DESCRIPTION TEXT, PRICE REAL)";
        db.execSQL(sql);

        // Use db directly to insert data
        insertData(db, "jam", "fruit jam", 300.50);
        insertData(db, "bread", "brown bread", 30.00);
        insertData(db, "Corn Flakes", "Flakes", 380.00);
    }

    // Accept db as parameter to avoid recursive calls
    private void insertData(SQLiteDatabase db, String name, String description, double price) {
        ContentValues values = new ContentValues();
        values.put("NAME", name);
        values.put("DESCRIPTION", description);
        values.put("PRICE", price);
        db.insert("PRODUCTS", null, values);  // ✅ FIXED table name and avoided recursion
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Upgrade logic here (if needed)
    }
}
