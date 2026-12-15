package com.example.homeworkout.ui.onboarding.steps;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.homeworkout.R;
import com.example.homeworkout.ui.onboarding.OnboardingViewModel;
import java.util.Locale;

public class BodyParamsFragment extends Fragment {

    private OnboardingViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_body_params, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(requireActivity()).get(OnboardingViewModel.class);

        TextView tvWeight = view.findViewById(R.id.tvWeightValue);
        TextView tvHeight = view.findViewById(R.id.tvHeightValue);
        TextView tvAge = view.findViewById(R.id.tvAgeValue);

        // Вес
        view.findViewById(R.id.btnWeightMinus).setOnClickListener(v -> {
            if (viewModel.weight > 35f) viewModel.weight -= 0.5f;
            tvWeight.setText(String.format(Locale.US, "%.1f кг", viewModel.weight));
        });
        view.findViewById(R.id.btnWeightPlus).setOnClickListener(v -> {
            if (viewModel.weight < 200f) viewModel.weight += 0.5f;
            tvWeight.setText(String.format(Locale.US, "%.1f кг", viewModel.weight));
        });

        // Рост
        view.findViewById(R.id.btnHeightMinus).setOnClickListener(v -> {
            if (viewModel.height > 120) viewModel.height -= 1;
            tvHeight.setText(viewModel.height + " см");
        });
        view.findViewById(R.id.btnHeightPlus).setOnClickListener(v -> {
            if (viewModel.height < 230) viewModel.height += 1;
            tvHeight.setText(viewModel.height + " см");
        });

        // Возраст
        view.findViewById(R.id.btnAgeMinus).setOnClickListener(v -> {
            if (viewModel.age > 12) viewModel.age -= 1;
            tvAge.setText(viewModel.age + " лет");
        });
        view.findViewById(R.id.btnAgePlus).setOnClickListener(v -> {
            if (viewModel.age < 90) viewModel.age += 1;
            tvAge.setText(viewModel.age + " лет");
        });
    }
}

