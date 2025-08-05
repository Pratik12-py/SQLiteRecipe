package com.example.sqliterecipe;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Initialize database helper
        MyHelper helper = new MyHelper(this);
        SQLiteDatabase database = helper.getReadableDatabase();

        ContentValues values = new ContentValues();
        values.put("PRICE", 280.00);

        database.update("PRODUCTS", values, "_id = ?", new String[]{"1"});
        database.delete("PRODUCTS", "_id = ?", new String[]{"1"});
        // Query NAME and PRICE from PRODUCTS table
        Cursor cursor = database.rawQuery("SELECT NAME, PRICE FROM PRODUCTS", null);

        StringBuilder stringBuilder = new StringBuilder();

        // Check if data exists
        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(0);
                double price = cursor.getDouble(1);
                stringBuilder.append("NAME: ").append(name)
                        .append(" | PRICE: ₹").append(price)
                        .append("\n");
            } while (cursor.moveToNext());
        } else {
            stringBuilder.append("No data found in PRODUCTS table.");
        }

        // Close cursor and database
        cursor.close();
        database.close();

        // Set result in TextView
        TextView textView = findViewById(R.id.txtData);
        textView.setText(stringBuilder.toString());
    }
}
