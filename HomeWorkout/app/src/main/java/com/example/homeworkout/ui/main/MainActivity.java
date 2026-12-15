package com.example.homeworkout.ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.homeworkout.R;
import com.example.homeworkout.data.prefs.UserPrefsManager;
import com.example.homeworkout.ui.onboarding.OnboardingActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        UserPrefsManager prefsManager = new UserPrefsManager(this);
        TextView tvSummary = findViewById(R.id.tvUserSummary);
        tvSummary.setText(prefsManager.getSummaryText());

        findViewById(R.id.btnResetOnboarding).setOnClickListener(v -> {
            prefsManager.resetOnboarding();
            startActivity(new Intent(this, OnboardingActivity.class));
            finish();
        });
    }
}

