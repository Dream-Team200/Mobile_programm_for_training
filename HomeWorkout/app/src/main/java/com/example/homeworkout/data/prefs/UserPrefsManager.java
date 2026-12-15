package com.example.homeworkout.data.prefs;

import android.content.Context;
import android.content.SharedPreferences;

public class UserPrefsManager {
    private static final String PREF_NAME = "workout_user_prefs";
    private final SharedPreferences prefs;

    public UserPrefsManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void saveUserProfile(String gender, String motivation, String goal, String zone,
                                String activity, int level, int daysPerWeek, String firstDay,
                                float weight, int height, int age) {
        prefs.edit()
                .putBoolean("is_onboarding_done", true)
                .putString("gender", gender)
                .putString("motivation", motivation)
                .putString("goal", goal)
                .putString("zone", zone)
                .putString("activity", activity)
                .putInt("level", level)
                .putInt("days_per_week", daysPerWeek)
                .putString("first_day", firstDay)
                .putFloat("weight", weight)
                .putInt("height", height)
                .putInt("age", age)
                .apply();
    }

    public boolean isOnboardingDone() {
        return prefs.getBoolean("is_onboarding_done", false);
    }

    public void resetOnboarding() {
        prefs.edit().putBoolean("is_onboarding_done", false).apply();
    }

    public String getSummaryText() {
        return "Пол: " + prefs.getString("gender", "-") + "\n" +
                "Цель: " + prefs.getString("goal", "-") + "\n" +
                "Зона: " + prefs.getString("zone", "-") + "\n" +
                "Уровень: " + prefs.getInt("level", 1) + "\n" +
                "Тренировок в неделю: " + prefs.getInt("days_per_week", 3) + "\n" +
                "Вес / Рост / Возраст: " + prefs.getFloat("weight", 75f) + " кг / " +
                prefs.getInt("height", 175) + " см / " + prefs.getInt("age", 25) + " лет";
    }
}