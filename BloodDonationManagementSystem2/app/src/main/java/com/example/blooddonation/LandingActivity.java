package com.example.blooddonation;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LandingActivity extends AppCompatActivity {
    String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        email = getIntent().getStringExtra("email");
        TextView tvWelcome = findViewById(R.id.tvWelcome);
        tvWelcome.setText("Welcome, " + (email == null ? "User" : email));

        findViewById(R.id.cardDonate).setOnClickListener(v -> msg("Donate Blood module coming soon"));
        findViewById(R.id.cardRequest).setOnClickListener(v -> msg("Request Blood module coming soon"));
        findViewById(R.id.cardFind).setOnClickListener(v -> msg("Find Donors module coming soon"));
        findViewById(R.id.cardBanks).setOnClickListener(v -> msg("Blood Banks module coming soon"));

        // IMPLICIT INTENT: dialer kholna
        findViewById(R.id.cardEmergency).setOnClickListener(v -> {
            Intent dial = new Intent(Intent.ACTION_DIAL);
            dial.setData(Uri.parse("tel:1122"));
            startActivity(dial);
        });

        // EXPLICIT INTENT: Profile
        findViewById(R.id.cardProfile).setOnClickListener(v -> {
            Intent i = new Intent(this, ProfileActivity.class);
            i.putExtra("email", email);
            startActivity(i);
        });
    }

    private void msg(String s) {
        Toast.makeText(this, s, Toast.LENGTH_SHORT).show();
    }
}