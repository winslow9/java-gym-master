package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        if (!timetable.containsKey(day)) {
            timetable.put(day, new TreeMap<>());
        }
        TreeMap<TimeOfDay, List<TrainingSession>> daySchedule = timetable.get(day);
        if (!daySchedule.containsKey(time)) {
            daySchedule.put(time, new ArrayList<>());
        }
        daySchedule.get(time).add(trainingSession);
    }

    public TreeMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        TreeMap<TimeOfDay, List<TrainingSession>> trainingsForDay = timetable.get(dayOfWeek);
        if (trainingsForDay == null) {
            return new TreeMap<>();
        }

        return trainingsForDay;
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        List<TrainingSession> trainingsForDay = timetable.get(dayOfWeek).get(timeOfDay);
        if (trainingsForDay == null) {
            return new ArrayList<>();
        }

        return trainingsForDay;
    }

    public Map<Coach, Integer> getCountByCoaches(Timetable timetable) {
        Map<Coach, Integer> notSortedMap = new HashMap<>();

        //Наполнение несортированного списка
        for (TreeMap<TimeOfDay, List<TrainingSession>> daySchedule : timetable.timetable.values()) {
            for (List<TrainingSession> sessions : daySchedule.values()) {
                for (TrainingSession session : sessions) {
                    Coach coach = session.getCoach();
                    notSortedMap.put(coach, notSortedMap.getOrDefault(coach, 0) + 1);
                }
            }
        }

        //Перекладка в TreeMap с компаратором
        Map<Coach, Integer> sortedMap = new TreeMap<>((coach1, coach2) -> {
            int count1 = notSortedMap.get(coach1);
            int count2 = notSortedMap.get(coach2);

            // Сначала сравниваем по количеству (убывающий порядок)
            int countCompare = Integer.compare(count2, count1);

            // Если количество одинаковое, сравниваем по имени тренера
            if (countCompare == 0) {
                return coach1.getName().compareTo(coach2.getName());
            }

            return countCompare;
        });

        sortedMap.putAll(notSortedMap);

        return sortedMap;
    }
}
