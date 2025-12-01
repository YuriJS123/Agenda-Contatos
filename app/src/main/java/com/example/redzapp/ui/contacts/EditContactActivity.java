package com.example.redzapp.ui.contacts;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.redzapp.R;
import com.example.redzapp.dao.ContactDAO;
import com.example.redzapp.models.ContactModel;

public class EditContactActivity extends AppCompatActivity {

    EditText edtName, edtPhonePersonal, edtPhoneWork, edtEmailPersonal, edtEmailWork,
            edtLinkedin, edtFacebook, edtTelegram, edtDescription;
    Button btnSave, btnDelete;

    ContactDAO dao;
    ContactModel contact;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        dao = new ContactDAO(this);

        int id = getIntent().getIntExtra("id", -1);

        // Busca o contato pelo ID
        for (ContactModel c : dao.getAllContacts()) {
            if (c.getId() == id) {
                contact = c;
                break;
            }
        }

        // Referência aos campos
        edtName = findViewById(R.id.edtName);
        edtPhonePersonal = findViewById(R.id.edtPhonePersonal);
        edtPhoneWork = findViewById(R.id.edtPhoneWork);
        edtEmailPersonal = findViewById(R.id.edtEmailPersonal);
        edtEmailWork = findViewById(R.id.edtEmailWork);
        edtLinkedin = findViewById(R.id.edtLinkedin);
        edtFacebook = findViewById(R.id.edtFacebook);
        edtTelegram = findViewById(R.id.edtTelegram);
        edtDescription = findViewById(R.id.edtDescription);

        // Preenche os campos com os dados do contato
        if (contact != null) {
            edtName.setText(contact.getName());
            edtPhonePersonal.setText(contact.getPhonePersonal());
            edtPhoneWork.setText(contact.getPhoneWork());
            edtEmailPersonal.setText(contact.getEmailPersonal());
            edtEmailWork.setText(contact.getEmailWork());
            edtLinkedin.setText(contact.getLinkedin());
            edtFacebook.setText(contact.getFacebook());
            edtTelegram.setText(contact.getTelegram());
            edtDescription.setText(contact.getDescription());
        }

        // Botão Atualizar
        btnSave = findViewById(R.id.btnSave);
        btnSave.setText("Atualizar");
        btnSave.setBackgroundColor(Color.parseColor("#6D28D9")); // Roxo
        btnSave.setTextColor(Color.WHITE);
        btnSave.setOnClickListener(v -> update());

// Botão Excluir
        btnDelete = new Button(this);
        btnDelete.setText("Excluir");
        btnDelete.setBackgroundColor(Color.parseColor("#DC2626")); // Vermelho
        btnDelete.setTextColor(Color.WHITE);

// Define tamanho e centraliza
        LinearLayout.LayoutParams deleteParams = new LinearLayout.LayoutParams(
                (int) (200 * getResources().getDisplayMetrics().density), // largura 200dp
                (int) (50 * getResources().getDisplayMetrics().density)   // altura 50dp
        );
        deleteParams.gravity = android.view.Gravity.CENTER; // centraliza horizontalmente
        deleteParams.setMargins(0, 20, 0, 0); // margem superior de 20dp
        btnDelete.setLayoutParams(deleteParams);

// Adiciona botão Excluir abaixo dos campos
        LinearLayout parentLayout = (LinearLayout) edtName.getParent();
        parentLayout.addView(btnDelete);
        btnDelete.setOnClickListener(v -> delete());


    }

    private void update() {
        if (contact == null) return;

        // Atualiza os campos do contato
        contact.setName(edtName.getText().toString());
        contact.setPhonePersonal(edtPhonePersonal.getText().toString());
        contact.setPhoneWork(edtPhoneWork.getText().toString());
        contact.setEmailPersonal(edtEmailPersonal.getText().toString());
        contact.setEmailWork(edtEmailWork.getText().toString());
        contact.setLinkedin(edtLinkedin.getText().toString());
        contact.setFacebook(edtFacebook.getText().toString());
        contact.setTelegram(edtTelegram.getText().toString());
        contact.setDescription(edtDescription.getText().toString());

        dao.updateContact(contact);
        Toast.makeText(this, "Contato atualizado!", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void delete() {
        if (contact == null) return;

        dao.deleteContact(contact.getId());
        Toast.makeText(this, "Contato excluído!", Toast.LENGTH_SHORT).show();
        finish();
    }
}
