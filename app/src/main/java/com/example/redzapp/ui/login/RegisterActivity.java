package com.example.redzapp.ui.login;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.redzapp.R;
import com.example.redzapp.ui.contacts.ContactsListActivity;

import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class RegisterActivity extends AppCompatActivity {

    EditText edtName, edtEmail, edtSenha;
    Button btnRegister, btnBackLogin;

    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");
    OkHttpClient client = new OkHttpClient();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        edtName = findViewById(R.id.edtNome);
        edtEmail = findViewById(R.id.edtEmail);
        edtSenha = findViewById(R.id.edtSenha);

        btnRegister = findViewById(R.id.btnRegister);
        btnBackLogin = findViewById(R.id.btnBackLogin);

        btnRegister.setOnClickListener(v -> registerUser());

        // 🔙 VOLTAR PARA LOGIN
        btnBackLogin.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void registerUser() {

        String name = edtName.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String senha = edtSenha.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty() || senha.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            JSONObject json = new JSONObject();
            json.put("nome", name);
            json.put("email", email);
            json.put("senha", senha);

            RequestBody body = RequestBody.create(json.toString(), JSON);

            Request request = new Request.Builder()
                    .url("http://26.143.48.172:3000/register")
                    .post(body)
                    .build();

            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    Log.e("REGISTER_ERROR", "Falha na requisição", e);
                    runOnUiThread(() ->
                            Toast.makeText(RegisterActivity.this, "Erro ao conectar ao servidor", Toast.LENGTH_SHORT).show()
                    );
                }

                @Override
                public void onResponse(Call call, Response response) throws IOException {
                    String responseData = response.body().string();

                    if (!response.isSuccessful()) {
                        Log.e("REGISTER_ERROR", responseData);
                        runOnUiThread(() ->
                                Toast.makeText(RegisterActivity.this, "Erro ao registrar", Toast.LENGTH_SHORT).show()
                        );
                        return;
                    }

                    Log.d("REGISTER_SUCCESS", responseData);

                    try {
                        JSONObject json = new JSONObject(responseData);
                        String jwt = json.getString("JWT");
                        String refresh = json.getString("refresh");

                        SharedPreferences prefs = getSharedPreferences("AUTH", MODE_PRIVATE);
                        SharedPreferences.Editor editor = prefs.edit();
                        editor.putString("JWT", jwt);
                        editor.putString("REFRESH", refresh);
                        editor.apply();

                        runOnUiThread(() -> {
                            Intent intent = new Intent(RegisterActivity.this, ContactsListActivity.class);
                            startActivity(intent);
                            finish();
                        });

                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.e("REGISTER_PARSE", "Erro ao ler JSON");
                    }
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, "Erro inesperado", Toast.LENGTH_SHORT).show();
        }
    }
}
