package com.example.homeworkout.ui.onboarding.steps;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.homeworkout.R;
import com.example.homeworkout.ui.onboarding.OnboardingViewModel;
import java.util.ArrayList;
import java.util.List;

public class WeeklyGoalFragment extends Fragment {

    private OnboardingViewModel viewModel;
    private final List<TextView> dayButtons = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_weekly_goal, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(requireActivity()).get(OnboardingViewModel.class);
        LinearLayout containerDays = view.findViewById(R.id.containerDays);
        Spinner spinnerFirstDay = view.findViewById(R.id.spinnerFirstDay);

        dayButtons.clear();
        for (int day = 1; day <= 7; day++) {
            final int selectedDay = day;
            TextView btn = new TextView(getContext());
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, 120, 1f);
            params.setMargins(6, 0, 6, 0);
            btn.setLayoutParams(params);
            btn.setGravity(Gravity.CENTER);
            btn.setText(String.valueOf(day));
            btn.setTextColor(Color.WHITE);
            btn.setTextSize(16f);

            btn.setOnClickListener(v -> {
                viewModel.daysPerWeek = selectedDay;
                updateDaySelection(selectedDay);
            });

            containerDays.addView(btn);
            dayButtons.add(btn);
        }
        updateDaySelection(viewModel.daysPerWeek);

        String[] weekDays = {"Понедельник", "Воскресенье"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_dropdown_item, weekDays);
        spinnerFirstDay.setAdapter(adapter);
        spinnerFirstDay.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View v, int pos, long id) {
                viewModel.firstDayOfWeek = weekDays[pos];
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void updateDaySelection(int selectedDay) {
        for (int i = 0; i < dayButtons.size(); i++) {
            dayButtons.get(i).setBackgroundResource(
                    (i + 1 == selectedDay) ? R.drawable.bg_card_selected : R.drawable.bg_card_unselected
            );
        }
    }
}

