# Мобильное приложения для домашних тренировок

**Статус:** В разработке.

**Учебная группа:** К-ИСП-241.

**Учебный год:** 2026–2027. 

## 1. Описание проекта

Мобильное приложение позволяющее поддерживать самостоятельность тренировок в домашних условиях. Такой формат занятий позволяет выбирать удобное время и выполнять упражнения без необходимости посещения спортивного зала. Однако для тренировок пользователю необходимо подобрать упражнения, составить расписание и вести учет результатов.


## 2. Функциональные возможности

### Реализованные функции
- [x] - Онбординг из 7 экранов (имя, пол, цель, акцент на часть тела, уровень, вес/рост)
- [x] - Главный экран с BottomNavigationView на 4 вкладки
- [x] 

### Планируемые функции
- [x] Онбординг из 7 экранов (имя, пол, цель, акцент на часть тела, уровень, вес/рост)
- [ ] Локальная БД SQLite: 7 таблиц (user, workout, exercise, achievement, user_achievement, completed_workout, weight_log)
- [ ] Импорт контента из assets/workouts.json и assets/achievements.json при первом запуске
- [x] Главный экран с BottomNavigationView на 4 вкладки

## 3. Технологический стек

| Компонент | Технология |
|-----------|------------|
| Frontend | XML |
| Backend | Java |
| База данных | SQLite |
| Дизайн | Figma |
| Контроль версий | Git / GitHub |

## 4. Дизайн и прототипы

Дизайн пользовательского интерфейса создан в Figma.

**[Открыть макет в Figma](https://www.figma.com/design/FKQUYZdKOA7x82BQ378zAL/%D0%9F%D1%80%D0%BE%D1%82%D0%BE%D1%82%D0%B8%D0%BF-%D0%BF%D1%80%D0%BE%D0%B5%D0%BA%D1%82%D0%B0?node-id=0-1&t=p33Mc8I4xrfOMVl0-1)**

Основные экраны:
- Онбординг (Welcome, Name, Gender, Goal, TargetMuscle, Level, BodyParams)
- Главная - приветствие + рекомендованные тренировки
- Окно для тренировок (WorkoutDetailActivity) - обложка, описание, шаги
- Квесты - достижения и звания с прогрессом
- Вес - форма, история
- Настройки - тема, анкета, «О приложении», сброс
  
**Главная страница:**
![Главная страница](docs/images/main-page.png)

## 5. База данных

**СУБД:** SQLite

В базе данных используются следующие сущности:
- user - профиль пользователя (цель, уровень, target_muscle, вес, рост)
- workout - тренировки (goal, level, tags с частями тела, screen_type)
- exercise - упражнения тренировки (base_reps, base_duration_sec, difficulty_scale)
- achievement - квесты/звания (kind, target_value, required_level)
- user_achievement - прогресс по достижениям пользователя
- completed_workout - история выполненных тренировок
- weight_log - записи веса по дням (UNIQUE по user_id + date)

**Документация:**
- [Описание базы данных](docs_for_db/database.md)
- [Схемы базы данных](docs_for_db/er-diagram.md)
- [SQL-скрипт создания БД](docs_for_db/schema.sql)

## 6. Архитектура и структура проекта

Это лишь начальное представление проекта, возможны корректировки

```text
app/src/main/
├── java/com/example/hometrainer/
│   ├── data/          # User, Workout, Exercise, Achievement, CompletedWorkout, WeightLog
│   ├── db/            # DatabaseHelper, UserDao, WorkoutDao, AchievementDao, WeightDao
│   ├── seed/          # SeedImporter (импорт JSON из assets)
│   ├── repository/    # UserRepository, WorkoutRepository, AchievementRepository, WeightRepository
│   ├── ui/
│   │   ├── onboarding/  # Welcome, Name, Gender, Goal, TargetMuscle, Level, BodyParams
│   │   ├── MainActivity.java (хост + BottomNavigationView)
│   │   ├── home/        # HomeFragment
│   │   ├── quests/      # QuestsFragment
│   │   ├── weight/      # WeightFragment
│   │   ├── settings/    # SettingsFragment
│   │   └── workout/     # WorkoutDetailActivity + StepAdapter
│   └── util/          # ImageLoader, Navigator, Prefs, LevelMultiplier
├── res/               # XML-разметки, стили, drawable
└── assets/
    ├── workouts.json      # Тренировки и упражнения
    └── achievements.json  # Квесты и звания

docs/                  # Документация
├── database.md        # Описание БД
├── architecture.md    # Описание архитектуры
├── er-diagram.png     # Схема БД
└── images/            # Скриншоты
    └── main-page.png
database/
└── schema.sql         # SQL-скрипты
README.md
.gitignore
```

## 7. Установка и запуск

### Требованияs
- Android Studio
- JDK 17
- Android SDK (minSdk 24, targetSdk 34)
- SQLite
- Эмулятор или устройство с Android 8.0+

### Установка

1. Клонировать репозиторий:

   git clone https://github.com/Dream-Team200/Mobile_programm_for_training.git

2. Открыть папку проекта в Android Studio.
3. Дождаться синхронизации Gradle, установить необходимые зависимости.
4. Запустить приложение на эмуляторе или устройстве.


## 8. Команда проекта

| Участник | Зона ответственности | GitHub |
|----------|---------------------|--------|
| Ткачев Алексей | Создание прототипа интерфейса; создание интерфейса программы; создание графических макетов упражнений | [Профиль](https://github.com/Jyorous) |
| Перегудов Александр | Создание структуры базы данных; разработка базы данных и настройка | [Профиль](https://github.com/TeaZami) |
| Новиков Владислав | Разработка системы поощрений за достижение целей тренировок; тестирование и доработка кода приложения | [Профиль](https://github.com/vladnovikov1235) |
| Самутин Александр | Разработка программного кода приложения | [Профиль](https://github.com/AleksandrSamutin) |
