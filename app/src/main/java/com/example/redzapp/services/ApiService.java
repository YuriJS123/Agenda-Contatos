package com.example.redzapp.services;

import okhttp3.*;

public class ApiService {

    private static final String BASE_URL = "http://26.143.48.172:3000";
    private static final OkHttpClient client = new OkHttpClient();

    // ---------- LOGIN ----------
    public static Call login(String email, String senha) {
        RequestBody body = new FormBody.Builder()
                .add("email", email)
                .add("senha", senha)
                .build();

        Request request = new Request.Builder()
                .url(BASE_URL + "/login")
                .post(body)
                .build();

        return client.newCall(request);
    }

    // ---------- CADASTRAR ----------
    public static Call cadastrar(String email, String senha, String nome) {
        RequestBody body = new FormBody.Builder()
                .add("email", email)
                .add("senha", senha)
                .add("nome", nome)
                .build();

        Request request = new Request.Builder()
                .url(BASE_URL + "/cadastrar")
                .post(body)
                .build();

        return client.newCall(request);
    }

    // ---------- REQUISIÇÃO COM TOKEN ----------
    public static Call requisicaoProtegida(String token) {
        Request request = new Request.Builder()
                .url(BASE_URL + "/dados")
                .addHeader("Authorization", "Bearer " + token)
                .build();

        return client.newCall(request);
    }
}
