package com.example.resepku.util;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF = "resepku.pref";

    // Key utk field
    private static final String KEY_NAME     = "NAME";
    private static final String KEY_EMAIL    = "EMAIL";
    private static final String KEY_PHONE    = "PHONE";
    private static final String KEY_LOCATION = "LOCATION";
    private static final String KEY_BIO      = "BIO";

    private final SharedPreferences sp;

    public SessionManager(Context ctx) {
        sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    // login awal (hanya name & email, sisanya bisa null dulu)
    public void login(String name, String email){
        sp.edit()
                .putString(KEY_NAME, name)
                .putString(KEY_EMAIL, email)
                .apply();
    }

    // Cek login
    public boolean isLoggedIn() {
        return sp.contains(KEY_EMAIL);
    }

    // Getter
    public String getName()     { return sp.getString(KEY_NAME, "Pengguna"); }
    public String getEmail()    { return sp.getString(KEY_EMAIL, ""); }
    public String getPhone()    { return sp.getString(KEY_PHONE, ""); }
    public String getLocation() { return sp.getString(KEY_LOCATION, ""); }
    public String getBio()      { return sp.getString(KEY_BIO, ""); }

    // Setter
    public void setName(String name) {
        sp.edit().putString(KEY_NAME, name).apply();
    }
    public void setEmail(String email) {
        sp.edit().putString(KEY_EMAIL, email).apply();
    }
    public void setPhone(String phone) {
        sp.edit().putString(KEY_PHONE, phone).apply();
    }
    public void setLocation(String location) {
        sp.edit().putString(KEY_LOCATION, location).apply();
    }
    public void setBio(String bio) {
        sp.edit().putString(KEY_BIO, bio).apply();
    }

    // logout
    public void logout(){
        sp.edit().clear().apply();
    }
}
