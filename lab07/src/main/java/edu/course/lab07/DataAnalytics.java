package edu.course.lab07;

import java.util.*;
import java.util.stream.Collectors;

public class DataAnalytics {

    public List<ProjectTask> filterByStatus(List<ProjectTask> lst, TaskStatus status) {
        return lst.stream().filter(task -> task.getStatus() == status).toList();
    }

    public List<String> sortedCategoryList(List<ProjectTask> lst){
        return lst.stream()
                .map(ProjectTask::getCategory)
                .filter(Objects::nonNull)
                .map(String::trim)
                .map(String::toLowerCase)
                .distinct()
                .sorted()
                .toList();


    }

    public long countTasksByCategory(List<ProjectTask> lst, String category){
        Map<String, List<ProjectTask>> group = lst.stream().collect(Collectors.groupingBy(ProjectTask::getCategory));

        return group.get(category).size();
    }

    public Optional<ProjectTask> maxHoursTask(List<ProjectTask> lst){
        return lst.stream().max(Comparator.comparingInt(ProjectTask::getEstimatedHours));
    }

    public List<ProjectTask> sortListBy2Keys(List<ProjectTask> lst){
        return lst.stream().sorted(Comparator.comparingInt(ProjectTask::getEstimatedHours).thenComparing(ProjectTask::getTitle)).toList();
    }

    public static Map<String, Double> averageByCategory(List<ProjectTask> lst) {
        if (lst == null) {
            return Map.of();
        }

        return lst.stream()
                .filter(Objects::nonNull)
                .filter(task -> task.getCategory() != null) // защита от NPE в groupingBy
                .collect(Collectors.groupingBy(
                        ProjectTask::getCategory,
                        Collectors.averagingDouble(ProjectTask::getEstimatedHours)
                ));
    }
}
