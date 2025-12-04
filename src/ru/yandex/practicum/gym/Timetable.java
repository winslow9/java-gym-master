package ru.yandex.practicum.gym;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Timetable {

    private Map<DayOfWeek, TreeMap<TimeOfDay, ArrayList<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        if (!timetable.containsKey(day)) {
            timetable.put(day, new TreeMap<>());
        }
        TreeMap<TimeOfDay, ArrayList<TrainingSession>> daySchedule = timetable.get(day);
        if (!daySchedule.containsKey(time)) {
            daySchedule.put(time, new ArrayList<>());
        }
        daySchedule.get(time).add(trainingSession);
    }

    public TreeMap<TimeOfDay, ArrayList<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        return timetable.get(dayOfWeek);
    }

    public ArrayList<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        return timetable.get(dayOfWeek).get(timeOfDay);
    }

    public Map<Coach, Integer> getCountByCoaches(Timetable timetable) {
        Map<Coach, Integer> notSortedMap = new HashMap<>();

        //Наполнение несортированного списка
        for (TreeMap<TimeOfDay, ArrayList<TrainingSession>> daySchedule : timetable.timetable.values()) {
            for (ArrayList<TrainingSession> sessions : daySchedule.values()) {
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
