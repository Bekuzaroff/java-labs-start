package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestDataAnalytics {
    private final DataAnalytics analytics = new DataAnalytics();

    private List<ProjectTask> sampleTasks() {
        return List.of(
                new ProjectTask("id-1","Fix bug", "Backend", 4, TaskStatus.LOADING),
                new ProjectTask("id-2","Add button", "frontend", 2, TaskStatus.COMPLETED),
                new ProjectTask("id-3","Write API", " Backend ", 8, TaskStatus.TODO),
                new ProjectTask("id-4","Design UI", "Frontend", 4, TaskStatus.COMPLETED)
        );
    }

    @Test
    public void testFilterByStatus() {
        List<ProjectTask> result = analytics.filterByStatus(sampleTasks(), TaskStatus.TODO);
        assertEquals(1, result.size());
    }

    @Test
    public void testSortedCategoryList() {
        List<String> result = analytics.sortedCategoryList(sampleTasks());
        assertEquals(List.of("backend", "frontend"), result);
    }

    @Test
    public void testCountTasksByCategory() {
        long count = analytics.countTasksByCategory(sampleTasks(), "Frontend");
        assertEquals(1, count);
    }

    @Test
    public void testMaxHoursTask() {
        Optional<ProjectTask> result = analytics.maxHoursTask(sampleTasks());
        assertTrue(result.isPresent());
        assertEquals("Write API", result.get().getTitle());
    }

    @Test
    public void testSortListBy2Keys() {
        List<ProjectTask> result = analytics.sortListBy2Keys(sampleTasks());
        assertEquals("Add button", result.get(0).getTitle());
        assertEquals("Design UI", result.get(1).getTitle());
        assertEquals("Fix bug", result.get(2).getTitle());
        assertEquals("Write API", result.get(3).getTitle());
    }

    @Test
    public void testAverageByCategory() {
        Map<String, Double> result = DataAnalytics.averageByCategory(sampleTasks());
        assertEquals(4.0, result.get("Backend"));
        assertEquals(4.0, result.get("Frontend"));
    }
}
