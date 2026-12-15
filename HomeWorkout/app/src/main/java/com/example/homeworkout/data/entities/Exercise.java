package com.example.homeworkout.data.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "exercises")
public class Exercise {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;           // Название (например, "Отжимания")
    public String targetZone;     // Зона ("full_body", "arms", "chest", "abs", "legs")
    public int difficultyLevel;   // 1 - Новичок, 2 - Продолжающий, 3 - Продвинутый
    public int baseDurationSec;   // Базовое время или кол-во повторений
    public double caloriesPerMin; // Коэффициент расхода калорий
}