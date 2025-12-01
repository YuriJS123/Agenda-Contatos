package com.example.redzapp.ui.contacts;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.redzapp.R;
import com.example.redzapp.dao.ContactDAO;
import com.example.redzapp.models.ContactModel;

public class AddContactActivity extends AppCompatActivity {

    EditText edtName, edtPhonePersonal, edtPhoneWork, edtEmailPersonal, edtEmailWork,
            edtLinkedin, edtFacebook, edtTelegram, edtDescription;
    Button btnSave;

    ContactDAO dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_contact);

        dao = new ContactDAO(this);

        edtName = findViewById(R.id.edtName);
        edtPhonePersonal = findViewById(R.id.edtPhonePersonal);
        edtPhoneWork = findViewById(R.id.edtPhoneWork);
        edtEmailPersonal = findViewById(R.id.edtEmailPersonal);
        edtEmailWork = findViewById(R.id.edtEmailWork);
        edtLinkedin = findViewById(R.id.edtLinkedin);
        edtFacebook = findViewById(R.id.edtFacebook);
        edtTelegram = findViewById(R.id.edtTelegram);
        edtDescription = findViewById(R.id.edtDescription);

        btnSave = findViewById(R.id.btnSave);
        btnSave.setOnClickListener(v -> save());
    }

    private void save() {

        // ====== VALIDAÇÃO DOS CAMPOS OBRIGATÓRIOS ======
        if (isEmpty(edtName, "Informe o nome")) return;
        if (isEmpty(edtPhonePersonal, "Informe o telefone pessoal")) return;
        if (isEmpty(edtEmailPersonal, "Informe o e-mail pessoal")) return;

        // ====== SE PASSOU NA VALIDAÇÃO, CRIA O OBJETO ======
        ContactModel c = new ContactModel(
                edtName.getText().toString(),
                edtPhonePersonal.getText().toString(),
                edtPhoneWork.getText().toString(),
                edtEmailPersonal.getText().toString(),
                edtEmailWork.getText().toString(),
                edtLinkedin.getText().toString(),
                edtFacebook.getText().toString(),
                edtTelegram.getText().toString(),
                edtDescription.getText().toString()
        );

        dao.addContact(c);
        Toast.makeText(this, "Contato salvo!", Toast.LENGTH_SHORT).show();
        finish();
    }

    // Método auxiliar para validação
    private boolean isEmpty(EditText edt, String errorMsg) {
        if (edt.getText().toString().trim().isEmpty()) {
            edt.setError(errorMsg);
            edt.requestFocus();
            return true;
        }
        return false;
    }
}
