package com.example.resepku.ui;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.resepku.R;
import com.example.resepku.util.SessionManager;

public class EditProfileActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPhone, etLocation, etBio;
    private Button btnSave, btnCancel;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        session = new SessionManager(this);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etLocation = findViewById(R.id.etLocation);
        etBio = findViewById(R.id.etBio);
        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        // Isi data lama
        etName.setText(session.getName());
        etEmail.setText(session.getEmail());
        etPhone.setText(session.getPhone());
        etLocation.setText(session.getLocation());
        etBio.setText(session.getBio());

        btnSave.setOnClickListener(v -> {
            session.setName(etName.getText().toString());
            session.setEmail(etEmail.getText().toString());
            session.setPhone(etPhone.getText().toString());
            session.setLocation(etLocation.getText().toString());
            session.setBio(etBio.getText().toString());

            Toast.makeText(this, "Profil berhasil diperbarui", Toast.LENGTH_SHORT).show();
            finish(); // balik ke ProfileFragment
        });

        btnCancel.setOnClickListener(v -> finish());
    }
}
