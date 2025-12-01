package com.example.redzapp.auth;

import android.content.Context;
import android.content.SharedPreferences;

public class AuthManager {

    private static final String PREF_NAME = "LOGIN_PREFS";
    private static final String KEY_TOKEN = "token";
    private static final String KEY_EXPIRATION = "expiration";

    public static void salvarLogin(Context ctx, String token, long expiresInSeconds) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        long expirationTimeMillis = System.currentTimeMillis() + (expiresInSeconds * 1000);

        editor.putString(KEY_TOKEN, token);
        editor.putLong(KEY_EXPIRATION, expirationTimeMillis);
        editor.apply();
    }

    public static String getToken(Context ctx) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getString(KEY_TOKEN, null);
    }

    public static boolean isLoginExpirado(Context ctx) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        long expiration = prefs.getLong(KEY_EXPIRATION, 0);

        return System.currentTimeMillis() > expiration;
    }

    public static void logout(Context ctx) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().clear().apply();
    }
}
