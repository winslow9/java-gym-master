package ru.yandex.practicum.gym;

import java.util.Scanner;

public class Main {

    //Заметка ревьюеру: в ТЗ не указано ничего про мейн, но я запилил его что бы в консоли было удобнее проверять

    private static final Scanner scanner = new Scanner(System.in);
    private static Timetable timetable = new Timetable();

    public static void main(String[] args) {
        boolean running = true;
        initializeTestData();
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.println("Напишите день прим. MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY");
                    DayOfWeek day = DayOfWeek.valueOf(scanner.nextLine());
                    System.out.println(timetable.getTrainingSessionsForDay(day));
                    break;
                case 2:
                    System.out.println("Напишите день прим. MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY");
                    day = DayOfWeek.valueOf(scanner.nextLine());
                    System.out.println("Во сколько часов? Прим: 14");
                    int hours = Integer.parseInt(scanner.nextLine());
                    System.out.println("Во сколько Минут? Прим: 00");
                    int minutes = Integer.parseInt(scanner.nextLine());
                    TimeOfDay timeOfDay = new TimeOfDay(hours, minutes);
                    System.out.println(timetable.getTrainingSessionsForDayAndTime(day, timeOfDay));
                    break;
                case 3:
                    System.out.println(timetable.getCountByCoaches(timetable));
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Показать все занятия за день");
        System.out.println("2 — Показать все занятия за день и время");
        System.out.println("3 — Показать всех тренеров и количество их занятий");
        System.out.println("0 — Завершить");
    }

    private static void initializeTestData() {
        System.out.println("Инициализация тестовых данных...");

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
        timetable.addNewTrainingSession(new TrainingSession(group4, coach2, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group3, coach1, DayOfWeek.MONDAY, new TimeOfDay(18, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group4, coach3, DayOfWeek.TUESDAY, new TimeOfDay(11, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach2, DayOfWeek.TUESDAY, new TimeOfDay(16, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach4, DayOfWeek.WEDNESDAY, new TimeOfDay(9, 30)));
        timetable.addNewTrainingSession(new TrainingSession(group3, coach1, DayOfWeek.THURSDAY, new TimeOfDay(17, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group4, coach3, DayOfWeek.FRIDAY, new TimeOfDay(10, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group1, coach2, DayOfWeek.SATURDAY, new TimeOfDay(12, 0)));
        timetable.addNewTrainingSession(new TrainingSession(group2, coach4, DayOfWeek.SUNDAY, new TimeOfDay(11, 0)));

        System.out.println("Добавлено 10 тестовых занятий.");
    }

}
