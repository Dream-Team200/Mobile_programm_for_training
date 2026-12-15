package com.example.homeworkout.ui.onboarding;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;
import com.example.homeworkout.R;
import com.example.homeworkout.data.prefs.UserPrefsManager;
import com.example.homeworkout.ui.main.MainActivity;
import com.google.android.material.button.MaterialButton;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private ProgressBar progressBar;
    private MaterialButton btnNext;
    private ImageButton btnBack;
    private OnboardingViewModel viewModel;
    private UserPrefsManager prefsManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prefsManager = new UserPrefsManager(this);

        if (prefsManager.isOnboardingDone()) {
            openMainScreen();
            return;
        }

        setContentView(R.layout.activity_onboarding);

        viewModel = new ViewModelProvider(this).get(OnboardingViewModel.class);
        viewPager = findViewById(R.id.viewPagerOnboarding);
        progressBar = findViewById(R.id.progressOnboarding);
        btnNext = findViewById(R.id.btnNext);
        btnBack = findViewById(R.id.btnBack);

        OnboardingAdapter adapter = new OnboardingAdapter(this);
        viewPager.setAdapter(adapter);
        viewPager.setUserInputEnabled(false);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                progressBar.setProgress(position + 1);
                btnBack.setVisibility(position == 0 ? View.INVISIBLE : View.VISIBLE);
                btnNext.setText(position == adapter.getItemCount() - 1 ? "Получить мой план" : "Далее");
            }
        });

        btnNext.setOnClickListener(v -> {
            int current = viewPager.getCurrentItem();
            if (current < adapter.getItemCount() - 1) {
                viewPager.setCurrentItem(current + 1, true);
            } else {
                finishOnboarding();
            }
        });

        btnBack.setOnClickListener(v -> {
            int current = viewPager.getCurrentItem();
            if (current > 0) viewPager.setCurrentItem(current - 1, true);
        });

        findViewById(R.id.tvSkip).setOnClickListener(v -> finishOnboarding());
    }

    private void finishOnboarding() {
        prefsManager.saveUserProfile(
                viewModel.gender, viewModel.motivation, viewModel.goal, viewModel.zone,
                viewModel.activityLevel, viewModel.fitnessLevel, viewModel.daysPerWeek,
                viewModel.firstDayOfWeek, viewModel.weight, viewModel.height, viewModel.age
        );
        openMainScreen();
    }

    private void openMainScreen() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}


