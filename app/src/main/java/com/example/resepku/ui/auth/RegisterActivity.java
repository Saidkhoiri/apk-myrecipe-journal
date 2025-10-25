package com.example.resepku.ui.auth;

import android.os.Bundle;
import android.text.InputType;
import android.view.MotionEvent;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.resepku.R;
import com.example.resepku.data.User;
import com.example.resepku.data.AppDatabase;

public class RegisterActivity extends AppCompatActivity {
    boolean hidden1 = true;
    boolean hidden2 = true;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_register);

        EditText etNama = findViewById(R.id.etNama);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPass = findViewById(R.id.etPass);
        EditText etPass2 = findViewById(R.id.etPass2);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView tvMasuk = findViewById(R.id.tvMasuk);

        // 👁 Show/hide untuk etPass
        etPass.setOnTouchListener((v, event) -> {
            final int DRAWABLE_RIGHT = 2;
            if (event.getAction() == MotionEvent.ACTION_UP) {
                if (event.getRawX() >= (etPass.getRight() - etPass.getCompoundDrawables()[DRAWABLE_RIGHT].getBounds().width())) {
                    hidden1 = !hidden1;
                    if (hidden1) {
                        etPass.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                        etPass.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_lock, 0, R.drawable.ic_visibility, 0);
                    } else {
                        etPass.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                        etPass.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_lock, 0, R.drawable.ic_visibility_off, 0);
                    }
                    etPass.setSelection(etPass.getText().length());
                    return true;
                }
            }
            return false;
        });

        // 👁 Show/hide untuk etPass2
        etPass2.setOnTouchListener((v, event) -> {
            final int DRAWABLE_RIGHT = 2;
            if (event.getAction() == MotionEvent.ACTION_UP) {
                if (event.getRawX() >= (etPass2.getRight() - etPass2.getCompoundDrawables()[DRAWABLE_RIGHT].getBounds().width())) {
                    hidden2 = !hidden2;
                    if (hidden2) {
                        etPass2.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                        etPass2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_lock, 0, R.drawable.ic_visibility, 0);
                    } else {
                        etPass2.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                        etPass2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.ic_lock, 0, R.drawable.ic_visibility_off, 0);
                    }
                    etPass2.setSelection(etPass2.getText().length());
                    return true;
                }
            }
            return false;
        });

        // 🔹 Tombol Register
        btnRegister.setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String pass  = etPass.getText().toString().trim();
            String pass2 = etPass2.getText().toString().trim();

            if (nama.isEmpty() || email.isEmpty() || pass.length() < 8 || !pass.equals(pass2)) {
                Toast.makeText(this, "Cek kembali data pendaftaran", Toast.LENGTH_SHORT).show();
                return;
            }

            // Simpan ke database
            User user = new User();
            user.name = nama;
            user.email = email;
            user.password = pass;

            AppDatabase db = AppDatabase.get(this);
            db.userDao().insert(user);

            Toast.makeText(this, "Registrasi berhasil. Silakan login.", Toast.LENGTH_SHORT).show();
            finish();
        });

        tvMasuk.setOnClickListener(v -> finish());
    }
}
