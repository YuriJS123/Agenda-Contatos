package com.example.redzapp.ui.login;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.redzapp.R;
import com.example.redzapp.ui.contacts.ContactsListActivity;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class LoginActivity extends AppCompatActivity {

    EditText edtEmail, edtSenha;
    Button btnLogin, btnRegistrar;

    OkHttpClient client = new OkHttpClient();
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");

    // ⚠️ Sempre coloque "/" no final para evitar erros
    String BASE_URL = "http://26.143.48.172:3000";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        edtEmail = findViewById(R.id.edtEmail);
        edtSenha = findViewById(R.id.edtSenha);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        btnLogin.setOnClickListener(v -> fazerLogin());

        btnRegistrar.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });
    }

    private void fazerLogin() {
        String email = edtEmail.getText().toString().trim();
        String senha = edtSenha.getText().toString().trim();

        if (email.isEmpty() || senha.isEmpty()) {
            Toast.makeText(this, "Preencha email e senha", Toast.LENGTH_SHORT).show();
            return;
        }

        JSONObject json = new JSONObject();
        try {
            json.put("email", email);
            json.put("senha", senha);
        } catch (JSONException e) {
            Toast.makeText(this, "Erro ao montar JSON", Toast.LENGTH_SHORT).show();
            return;
        }

        RequestBody body = RequestBody.create(json.toString(), JSON);

        Request request = new Request.Builder()
                .url(BASE_URL + "/login")
                .post(body)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                runOnUiThread(() ->
                        Toast.makeText(LoginActivity.this,
                                "Erro ao conectar ao servidor",
                                Toast.LENGTH_SHORT).show()
                );
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {

                String respStr = response.body().string();

                // Caso o backend retorne DOCTYPE ou HTML → erro visível
                if (respStr.startsWith("<!DOCTYPE")) {
                    runOnUiThread(() ->
                            Toast.makeText(LoginActivity.this,
                                    "Erro no servidor (HTML recebido). Corrija o backend.",
                                    Toast.LENGTH_LONG).show()
                    );
                    Log.e("LOGIN_ERROR", "HTML recebido em vez de JSON:\n" + respStr);
                    return;
                }

                if (response.code() == 200) {
                    try {
                        JSONObject respJson = new JSONObject(respStr);

                        String token = respJson.optString("token", "");
                        String refresh = respJson.optString("refresh", "");

                        if (token.isEmpty()) {
                            runOnUiThread(() ->
                                    Toast.makeText(LoginActivity.this,
                                            "Token inválido recebido", Toast.LENGTH_SHORT).show()
                            );
                            return;
                        }

                        Log.d("LOGIN", "TOKEN: " + token);
                        Log.d("LOGIN", "REFRESH: " + refresh);

                        // ------------------------------
                        // DECODIFICAR O JWT COM SEGURANÇA
                        // ------------------------------
                        try {
                            String payloadBase64 = token.split("\\.")[1];
                            String decoded = new String(
                                    Base64.decode(payloadBase64, Base64.DEFAULT),
                                    StandardCharsets.UTF_8
                            );
                            Log.d("JWT_PAYLOAD", decoded);
                        } catch (Exception e) {
                            Log.e("JWT", "Erro ao decodificar JWT");
                        }

                        // SALVAR NO CELULAR
                        SharedPreferences prefs = getSharedPreferences("AUTH", MODE_PRIVATE);
                        prefs.edit()
                                .putString("token", token)
                                .putString("refresh", refresh)
                                .apply();

                        runOnUiThread(() -> {
                            Toast.makeText(LoginActivity.this, "Login realizado!", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(LoginActivity.this, ContactsListActivity.class));
                            finish();
                        });

                    } catch (JSONException e) {
                        runOnUiThread(() ->
                                Toast.makeText(LoginActivity.this,
                                        "Erro ao interpretar resposta",
                                        Toast.LENGTH_SHORT).show()
                        );
                    }

                } else {
                    runOnUiThread(() ->
                            Toast.makeText(LoginActivity.this,
                                    "Erro: " + respStr,
                                    Toast.LENGTH_SHORT).show()
                    );
                    Log.e("LOGIN_FAIL", respStr);
                }
            }
        });
    }
}
