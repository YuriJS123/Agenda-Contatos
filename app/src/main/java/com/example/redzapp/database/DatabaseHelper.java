package com.example.redzapp.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "redzapp.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_CONTACTS = "contacts";

    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_PHONE_PERSONAL = "phone_personal";
    public static final String COLUMN_PHONE_WORK = "phone_work";
    public static final String COLUMN_EMAIL_PERSONAL = "email_personal";
    public static final String COLUMN_EMAIL_WORK = "email_work";
    public static final String COLUMN_LINKEDIN = "linkedin";
    public static final String COLUMN_FACEBOOK = "facebook";
    public static final String COLUMN_TELEGRAM = "telegram";
    public static final String COLUMN_DESCRIPTION = "description";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String CREATE_TABLE =
                "CREATE TABLE " + TABLE_CONTACTS + " (" +
                        COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COLUMN_NAME + " TEXT, " +
                        COLUMN_PHONE_PERSONAL + " TEXT, " +
                        COLUMN_PHONE_WORK + " TEXT, " +
                        COLUMN_EMAIL_PERSONAL + " TEXT, " +
                        COLUMN_EMAIL_WORK + " TEXT, " +
                        COLUMN_LINKEDIN + " TEXT, " +
                        COLUMN_FACEBOOK + " TEXT, " +
                        COLUMN_TELEGRAM + " TEXT, " +
                        COLUMN_DESCRIPTION + " TEXT" +
                        ");";

        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONTACTS);
        onCreate(db);
    }
}
