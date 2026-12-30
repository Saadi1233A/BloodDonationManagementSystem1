package com.example.blooddonation;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    EditText etName, etEmail, etPhone, etPassword, etConfirm;
    Spinner spBlood;
    RadioGroup rgGender;
    CheckBox cbTerms;
    Button btnRegister;
    TextView tvLogin;
    String selectedBlood = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        etConfirm = findViewById(R.id.etConfirm);
        spBlood = findViewById(R.id.spBlood);
        rgGender = findViewById(R.id.rgGender);
        cbTerms = findViewById(R.id.cbTerms);
        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);

        // Spinner ko strings.xml ke array se bharo
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.blood_groups, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spBlood.setAdapter(adapter);

        // EVENT: Spinner selection
        spBlood.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedBlood = position == 0 ? "" : parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        // EVENT: Button click with validation
        btnRegister.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String pass = etPassword.getText().toString();
            String confirm = etConfirm.getText().toString();

            if (name.isEmpty()) { etName.setError("Name required"); return; }
            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) { etEmail.setError("Invalid email"); return; }
            if (phone.length() < 10) { etPhone.setError("Invalid phone"); return; }
            if (selectedBlood.isEmpty()) { Toast.makeText(this, "Select blood group", Toast.LENGTH_SHORT).show(); return; }
            if (rgGender.getCheckedRadioButtonId() == -1) { Toast.makeText(this, "Select gender", Toast.LENGTH_SHORT).show(); return; }
            if (pass.length() < 6) { etPassword.setError("Min 6 characters"); return; }
            if (!pass.equals(confirm)) { etConfirm.setError("Passwords do not match"); return; }
            if (!cbTerms.isChecked()) { Toast.makeText(this, "Accept terms first", Toast.LENGTH_SHORT).show(); return; }

            Toast.makeText(this, "Registered Successfully", Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        tvLogin.setOnClickListener(v -> finish());
    }
}