package ru.yandex.practicum.gym;

import org.junit.Test;
import org.junit.jupiter.api.Assertions;

import java.util.ArrayList;
import java.util.List;

import static ru.yandex.practicum.gym.DayOfWeek.MONDAY;
import static ru.yandex.practicum.gym.DayOfWeek.THURSDAY;

public class TimetableTest {

    //Заметка ревьюеру: Я специально не выносил создание объектов и их добавления в BeforeALL что бы не ломать предза-
    //готовленные тесты

    @Test
    public void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        Assertions.assertNotNull(timetable.getTrainingSessionsForDay(MONDAY));
        Assertions.assertTrue(timetable.getTrainingSessionsForDay(THURSDAY).isEmpty());
    }

    @Test
    public void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        int mondaySessionsCount = timetable.getTrainingSessionsForDay(MONDAY).size();
        Assertions.assertEquals(1, mondaySessionsCount);
        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        Assertions.assertEquals(2, timetable.getTrainingSessionsForDay(THURSDAY).size());
        Assertions.assertEquals(13, timetable.getTrainingSessionsForDay(THURSDAY).firstEntry().getKey().getHours());
        Assertions.assertEquals(00, timetable.getTrainingSessionsForDay(THURSDAY).firstEntry().getKey().getMinutes());
        Assertions.assertEquals(20, timetable.getTrainingSessionsForDay(THURSDAY).lastEntry().getKey().getHours());
        Assertions.assertEquals(00, timetable.getTrainingSessionsForDay(THURSDAY).firstEntry().getKey().getMinutes());
        // Проверить, что за вторник не вернулось занятий
        Assertions.assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).isEmpty());
    }

    @Test
    public void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        TimeOfDay oneHour = new TimeOfDay(13, 00);
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(MONDAY).get(oneHour).size());
        //Проверить, что за понедельник в 14:00 не вернулось занятий
        TimeOfDay twoHour = new TimeOfDay(14, 00);
        Assertions.assertNull(timetable.getTrainingSessionsForDay(MONDAY).get(twoHour));
    }

    //Проверяем что в timetable нет дней, кроме MONDAY
    @Test
    public void testEmptyDaysDoesntExist() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        Assertions.assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.SUNDAY).isEmpty());
        Assertions.assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.SATURDAY).isEmpty());
        Assertions.assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.FRIDAY).isEmpty());
        Assertions.assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).isEmpty());
        Assertions.assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.WEDNESDAY).isEmpty());
        Assertions.assertTrue(timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).isEmpty());
    }

    //Проверяем правильность подсчета тренеровок по дням
    @Test
    public void testRightSessionCountingByDay() {
        Timetable timetable = new Timetable();
        // Создаем тестовые данные
        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Петров", "Петр", "Петрович");
        Coach coach3 = new Coach("Сидорова", "Анна", "Сергеевна");
        Coach coach4 = new Coach("Козлов", "Алексей", "Дмитриевич");
        Coach coach5 = new Coach("Дазнт", "Экзист", "Энимор");

        Group group1 = new Group("Начинающие взрослые", Age.ADULT, 60);
        Group group2 = new Group("Детская группа", Age.CHILD, 45);
        Group group3 = new Group("Продвинутые", Age.ADULT, 90);
        Group group4 = new Group("Йога", Age.ADULT, 60);

        // Добавляем тренировки
        timetable.addNewTrainingSession(new TrainingSession(group1, coach1, DayOfWeek.MONDAY, new TimeOfDay(9, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach2, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group3, coach1, DayOfWeek.MONDAY, new TimeOfDay(18, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group4, coach3, DayOfWeek.TUESDAY, new TimeOfDay(11, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach2, DayOfWeek.TUESDAY, new TimeOfDay(16, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach4, DayOfWeek.WEDNESDAY, new TimeOfDay(9, 30)));
        timetable.addNewTrainingSession(new TrainingSession(group3, coach1, DayOfWeek.THURSDAY, new TimeOfDay(17, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group4, coach3, DayOfWeek.FRIDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach2, DayOfWeek.SATURDAY, new TimeOfDay(12, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach4, DayOfWeek.SUNDAY, new TimeOfDay(11, 0)));

        Assertions.assertEquals(3, timetable.getTrainingSessionsForDay(MONDAY).size());
        Assertions.assertEquals(2, timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY).size());
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.WEDNESDAY).size());
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY).size());
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.FRIDAY).size());
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.SATURDAY).size());
        Assertions.assertEquals(1, timetable.getTrainingSessionsForDay(DayOfWeek.SUNDAY).size());
    }

    //Проверяем что getTrainingSessionsForDayAndTime не существует, если передать правильный день и неправильное время
    @Test
    public void testRightDayAndWrongTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        TimeOfDay timeOfDay = new TimeOfDay(13, 00);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                MONDAY, timeOfDay);

        timetable.addNewTrainingSession(singleTrainingSession);

        TimeOfDay wrongTimeOfDay = new TimeOfDay(14, 00);
        Assertions.assertTrue(timetable.getTrainingSessionsForDayAndTime(MONDAY, wrongTimeOfDay).isEmpty());
    }

    //Проверяем количество тренеровок у тренера 1
    @Test
    public void testGetCountByCoach1() {
        Timetable timetable = new Timetable();
        // Создаем тестовые данные
        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Петров", "Петр", "Петрович");
        Coach coach3 = new Coach("Сидорова", "Анна", "Сергеевна");
        Coach coach4 = new Coach("Козлов", "Алексей", "Дмитриевич");

        Group group1 = new Group("Начинающие взрослые", Age.ADULT, 60);
        Group group2 = new Group("Детская группа", Age.CHILD, 45);
        Group group3 = new Group("Продвинутые", Age.ADULT, 90);
        Group group4 = new Group("Йога", Age.ADULT, 60);

        // Добавляем тренировки
        timetable.addNewTrainingSession(new TrainingSession(group1, coach1, DayOfWeek.MONDAY, new TimeOfDay(9, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach2, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group3, coach1, DayOfWeek.MONDAY, new TimeOfDay(18, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group4, coach3, DayOfWeek.TUESDAY, new TimeOfDay(11, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach2, DayOfWeek.TUESDAY, new TimeOfDay(16, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach4, DayOfWeek.WEDNESDAY, new TimeOfDay(9, 30)));
        timetable.addNewTrainingSession(new TrainingSession(group3, coach1, DayOfWeek.THURSDAY, new TimeOfDay(17, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group4, coach3, DayOfWeek.FRIDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach2, DayOfWeek.SATURDAY, new TimeOfDay(12, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach4, DayOfWeek.SUNDAY, new TimeOfDay(11, 0)));

        Assertions.assertEquals(3, timetable.getCountByCoaches(timetable).get(coach1));
    }

    //Проверяем количество тренеровок у тренера 4
    @Test
    public void testGetCountByCoach4() {
        Timetable timetable = new Timetable();
        // Создаем тестовые данные
        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Петров", "Петр", "Петрович");
        Coach coach3 = new Coach("Сидорова", "Анна", "Сергеевна");
        Coach coach4 = new Coach("Козлов", "Алексей", "Дмитриевич");

        Group group1 = new Group("Начинающие взрослые", Age.ADULT, 60);
        Group group2 = new Group("Детская группа", Age.CHILD, 45);
        Group group3 = new Group("Продвинутые", Age.ADULT, 90);
        Group group4 = new Group("Йога", Age.ADULT, 60);

        // Добавляем тренировки
        timetable.addNewTrainingSession(new TrainingSession(group1, coach1, DayOfWeek.MONDAY, new TimeOfDay(9, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach2, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group3, coach1, DayOfWeek.MONDAY, new TimeOfDay(18, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group4, coach3, DayOfWeek.TUESDAY, new TimeOfDay(11, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach2, DayOfWeek.TUESDAY, new TimeOfDay(16, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach4, DayOfWeek.WEDNESDAY, new TimeOfDay(9, 30)));
        timetable.addNewTrainingSession(new TrainingSession(group3, coach1, DayOfWeek.THURSDAY, new TimeOfDay(17, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group4, coach3, DayOfWeek.FRIDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach2, DayOfWeek.SATURDAY, new TimeOfDay(12, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach4, DayOfWeek.SUNDAY, new TimeOfDay(11, 0)));

        Assertions.assertEquals(2, timetable.getCountByCoaches(timetable).get(coach4));
    }


    //Проверяем что тренер 5 не попал в TreeMap
    @Test
    public void testGetCountByCoach5() {
        Timetable timetable = new Timetable();
        // Создаем тестовые данные
        Coach coach1 = new Coach("Иванов", "Иван", "Иванович");
        Coach coach2 = new Coach("Петров", "Петр", "Петрович");
        Coach coach3 = new Coach("Сидорова", "Анна", "Сергеевна");
        Coach coach4 = new Coach("Козлов", "Алексей", "Дмитриевич");
        Coach coach5 = new Coach("Дазнт", "Экзист", "Энимор");

        Group group1 = new Group("Начинающие взрослые", Age.ADULT, 60);
        Group group2 = new Group("Детская группа", Age.CHILD, 45);
        Group group3 = new Group("Продвинутые", Age.ADULT, 90);
        Group group4 = new Group("Йога", Age.ADULT, 60);

        // Добавляем тренировки
        timetable.addNewTrainingSession(new TrainingSession(group1, coach1, DayOfWeek.MONDAY, new TimeOfDay(9, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach2, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group3, coach1, DayOfWeek.MONDAY, new TimeOfDay(18, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group4, coach3, DayOfWeek.TUESDAY, new TimeOfDay(11, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach2, DayOfWeek.TUESDAY, new TimeOfDay(16, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach4, DayOfWeek.WEDNESDAY, new TimeOfDay(9, 30)));
        timetable.addNewTrainingSession(new TrainingSession(group3, coach1, DayOfWeek.THURSDAY, new TimeOfDay(17, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group4, coach3, DayOfWeek.FRIDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach2, DayOfWeek.SATURDAY, new TimeOfDay(12, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach4, DayOfWeek.SUNDAY, new TimeOfDay(11, 0)));

        List<Coach> onlyCoaches = new ArrayList<>();
        for (Coach c : timetable.getCountByCoaches(timetable).keySet()) {
            onlyCoaches.add(c);
        }
        Assertions.assertFalse(onlyCoaches.contains(coach5));
    }
}
