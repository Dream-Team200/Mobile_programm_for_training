package com.example.homeworkout.ui.onboarding;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.example.homeworkout.ui.onboarding.steps.BodyParamsFragment;
import com.example.homeworkout.ui.onboarding.steps.SelectionStepFragment;
import com.example.homeworkout.ui.onboarding.steps.WeeklyGoalFragment;

public class OnboardingAdapter extends FragmentStateAdapter {

    public OnboardingAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position <= 5) {
            return SelectionStepFragment.newInstance(position);
        } else if (position == 6) {
            return new WeeklyGoalFragment();
        } else {
            return new BodyParamsFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 8;
    }
}

