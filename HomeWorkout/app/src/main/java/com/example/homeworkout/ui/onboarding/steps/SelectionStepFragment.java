package com.example.homeworkout.ui.onboarding.steps;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.homeworkout.R;
import com.example.homeworkout.ui.onboarding.OnboardingViewModel;
import java.util.ArrayList;
import java.util.List;

public class SelectionStepFragment extends Fragment {

    private static final String ARG_STEP = "step_index";
    private int stepIndex;
    private OnboardingViewModel viewModel;
    private final List<View> cardViews = new ArrayList<>();

    public static SelectionStepFragment newInstance(int stepIndex) {
        SelectionStepFragment fragment = new SelectionStepFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_STEP, stepIndex);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            stepIndex = getArguments().getInt(ARG_STEP);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_selection_step, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        viewModel = new ViewModelProvider(requireActivity()).get(OnboardingViewModel.class);
        TextView tvTitle = view.findViewById(R.id.tvStepTitle);
        TextView tvSubtitle = view.findViewById(R.id.tvStepSubtitle);
        LinearLayout container = view.findViewById(R.id.containerOptions);

        String[][] options = setupStepContent(tvTitle, tvSubtitle);
        cardViews.clear();

        for (int i = 0; i < options.length; i++) {
            final int index = i;
            String title = options[i][0];
            String desc = options[i].length > 1 ? options[i][1] : "";

            View card = LayoutInflater.from(getContext()).inflate(R.layout.item_option_card, container, false);
            TextView tvOptTitle = card.findViewById(R.id.tvOptionTitle);
            TextView tvOptDesc = card.findViewById(R.id.tvOptionDesc);

            tvOptTitle.setText(title);
            if (!desc.isEmpty()) {
                tvOptDesc.setText(desc);
                tvOptDesc.setVisibility(View.VISIBLE);
            }

            card.setOnClickListener(v -> {
                saveSelection(index, title);
                highlightCard(index);
            });

            container.addView(card);
            cardViews.add(card);
        }

        highlightCard(getDefaultIndex());
    }

    private String[][] setupStepContent(TextView title, TextView subtitle) {
        switch (stepIndex) {
            case 0:
                title.setText("Давайте познакомимся");
                subtitle.setText("Настроим тренировки под вас");
                return new String[][]{{"Мужской"}, {"Женский"}};
            case 1:
                title.setText("Что вас мотивирует?");
                subtitle.setText("Выберите, что для вас важнее всего");
                return new String[][]{
                        {"Уверенность в себе"}, {"Меньше стресса"},
                        {"Хорошее самочувствие"}, {"Больше энергии"}
                };
            case 2:
                title.setText("Ваша главная цель");
                subtitle.setText("Выберите основное направление");
                return new String[][]{{"Снизить вес"}, {"Набрать мышцы"}, {"Быть в форме"}};
            case 3:
                title.setText("Выберите зону");
                subtitle.setText("На чём хотите сосредоточиться?");
                return new String[][]{{"Всё тело"}, {"Руки"}, {"Грудь"}, {"Пресс"}, {"Ноги"}};
            case 4:
                title.setText("Уровень активности");
                subtitle.setText("Выберите, какой образ жизни вам ближе");
                return new String[][]{
                        {"Сидячий образ жизни"}, {"Лёгкая активность"},
                        {"Умеренная активность"}, {"Высокая активность"}
                };
            case 5:
            default:
                title.setText("Ваш уровень подготовки");
                subtitle.setText("Сколько раз вы можете отжаться?");
                return new String[][]{
                        {"Новичок", "0–5 отжиманий"},
                        {"Продолжающий", "6–10 отжиманий"},
                        {"Продвинутый", "Больше 10 отжиманий"}
                };
        }
    }

    private void saveSelection(int index, String value) {
        switch (stepIndex) {
            case 0: viewModel.gender = value; break;
            case 1: viewModel.motivation = value; break;
            case 2: viewModel.goal = value; break;
            case 3: viewModel.zone = value; break;
            case 4: viewModel.activityLevel = value; break;
            case 5: viewModel.fitnessLevel = index + 1; break;
        }
    }

    private int getDefaultIndex() {
        switch (stepIndex) {
            case 1: return 3; // Больше энергии
            case 2: return 2; // Быть в форме
            case 4: return 1; // Лёгкая активность
            case 5: return 1; // Продолжающий
            default: return 0;
        }
    }

    private void highlightCard(int selectedIndex) {
        for (int i = 0; i < cardViews.size(); i++) {
            View card = cardViews.get(i);
            RadioButton rb = card.findViewById(R.id.rbOption);
            boolean isSelected = (i == selectedIndex);
            card.setBackgroundResource(isSelected ? R.drawable.bg_card_selected : R.drawable.bg_card_unselected);
            rb.setChecked(isSelected);
        }
    }
}

