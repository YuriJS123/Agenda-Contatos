package com.example.redzapp.dao;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.redzapp.database.DatabaseHelper;

public class UserDAO {

    private DatabaseHelper dbHelper;

    public UserDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // 🔹 Depois você vai implementar isso
    public boolean login(String email, String senha) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT id FROM users WHERE email = ? AND senha = ?",
                new String[]{email, senha}
        );

        boolean encontrou = cursor.moveToFirst();
        cursor.close();
        return encontrou;
    }
}
