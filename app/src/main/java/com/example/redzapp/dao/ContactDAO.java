package com.example.redzapp.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.redzapp.database.DatabaseHelper;
import com.example.redzapp.models.ContactModel;

import java.util.ArrayList;
import java.util.List;

public class ContactDAO {

    private DatabaseHelper dbHelper;

    public ContactDAO(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    // Adicionar contato
    public long addContact(ContactModel contact) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(DatabaseHelper.COLUMN_NAME, contact.getName());
        values.put(DatabaseHelper.COLUMN_PHONE_PERSONAL, contact.getPhonePersonal());
        values.put(DatabaseHelper.COLUMN_PHONE_WORK, contact.getPhoneWork());
        values.put(DatabaseHelper.COLUMN_EMAIL_PERSONAL, contact.getEmailPersonal());
        values.put(DatabaseHelper.COLUMN_EMAIL_WORK, contact.getEmailWork());
        values.put(DatabaseHelper.COLUMN_LINKEDIN, contact.getLinkedin());
        values.put(DatabaseHelper.COLUMN_FACEBOOK, contact.getFacebook());
        values.put(DatabaseHelper.COLUMN_TELEGRAM, contact.getTelegram());
        values.put(DatabaseHelper.COLUMN_DESCRIPTION, contact.getDescription());

        return db.insert(DatabaseHelper.TABLE_CONTACTS, null, values);
    }

    // Atualizar
    public int updateContact(ContactModel contact) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(DatabaseHelper.COLUMN_NAME, contact.getName());
        values.put(DatabaseHelper.COLUMN_PHONE_PERSONAL, contact.getPhonePersonal());
        values.put(DatabaseHelper.COLUMN_PHONE_WORK, contact.getPhoneWork());
        values.put(DatabaseHelper.COLUMN_EMAIL_PERSONAL, contact.getEmailPersonal());
        values.put(DatabaseHelper.COLUMN_EMAIL_WORK, contact.getEmailWork());
        values.put(DatabaseHelper.COLUMN_LINKEDIN, contact.getLinkedin());
        values.put(DatabaseHelper.COLUMN_FACEBOOK, contact.getFacebook());
        values.put(DatabaseHelper.COLUMN_TELEGRAM, contact.getTelegram());
        values.put(DatabaseHelper.COLUMN_DESCRIPTION, contact.getDescription());

        return db.update(
                DatabaseHelper.TABLE_CONTACTS,
                values,
                "_id = ?",
                new String[]{String.valueOf(contact.getId())}
        );
    }

    // Deletar
    public int deleteContact(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        return db.delete(
                DatabaseHelper.TABLE_CONTACTS,
                "_id = ?",
                new String[]{String.valueOf(id)}
        );
    }

    // Listar contatos
    public List<ContactModel> getAllContacts() {
        List<ContactModel> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor c = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_CONTACTS, null);

        if (c.moveToFirst()) {
            do {
                ContactModel contact = new ContactModel();

                contact.setId(c.getInt(0));
                contact.setName(c.getString(1));
                contact.setPhonePersonal(c.getString(2));
                contact.setPhoneWork(c.getString(3));
                contact.setEmailPersonal(c.getString(4));
                contact.setEmailWork(c.getString(5));
                contact.setLinkedin(c.getString(6));
                contact.setFacebook(c.getString(7));
                contact.setTelegram(c.getString(8));
                contact.setDescription(c.getString(9));

                list.add(contact);

            } while (c.moveToNext());
        }

        c.close();
        return list;
    }
}
