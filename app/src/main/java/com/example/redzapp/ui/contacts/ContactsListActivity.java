package com.example.redzapp.ui.contacts;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.redzapp.R;
import com.example.redzapp.dao.ContactDAO;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class ContactsListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ContactDAO dao;
    private ContactsAdapter adapter;
    private FloatingActionButton fabAdd;
    private ImageButton btnBack; // seta de voltar

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts_list);

        dao = new ContactDAO(this);

        recyclerView = findViewById(R.id.recyclerContacts);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fabAdd = findViewById(R.id.fabAddContact);
        fabAdd.setOnClickListener(v ->
                startActivity(new Intent(this, AddContactActivity.class))
        );

        // Configura a seta de voltar
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            // Limpa tokens e usuário atual (logout)
            getSharedPreferences("user_prefs", MODE_PRIVATE).edit()
                    .remove("jwt_token")
                    .remove("refresh_token")
                    .remove("current_user")
                    .apply();

            // Volta para LoginActivity
            Intent intent = new Intent(ContactsListActivity.this, com.example.redzapp.ui.login.LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        List<com.example.redzapp.models.ContactModel> list = dao.getAllContacts();
        adapter = new ContactsAdapter(list, this);
        recyclerView.setAdapter(adapter);
    }
}
