package com.example.blooddonation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        TextView tvEmail = findViewById(R.id.tvEmail);
        EditText etNew = findViewById(R.id.etNewPass);
        EditText etConfirm = findViewById(R.id.etConfirm);
        Button btnReset = findViewById(R.id.btnReset);

        String email = getIntent().getStringExtra("email");
        tvEmail.setText("For: " + email);

        btnReset.setOnClickListener(v -> {
            String p1 = etNew.getText().toString();
            String p2 = etConfirm.getText().toString();
            if (p1.length() < 6) { etNew.setError("Min 6 characters"); return; }
            if (!p1.equals(p2)) { etConfirm.setError("Passwords do not match"); return; }

            Toast.makeText(this, "Password changed successfully", Toast.LENGTH_SHORT).show();
            Intent i = new Intent(this, LoginActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
        });
    }
}