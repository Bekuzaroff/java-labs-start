package edu.course.lab06;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestAnalytics {

    public class Helper{
        private ArrayList<ProjectTask> tasks = new ArrayList<>();

        public Helper(){

            this.tasks.add(new ProjectTask("id-3", "Wait LLM reply", "IO-bound", 4, TaskStatus.COMPLETED));
            this.tasks.add(new ProjectTask("id-1", "Math", "CPU-bound", 1, TaskStatus.TODO));


        }
    }

    @Test
    public void testAllAnalytics(){
        Helper h = new Helper();

        ArrayList<ProjectTask> arr1 = new ArrayList<>();
        arr1.add(h.tasks.get(0));

        ArrayList<ProjectTask> arr2 = new ArrayList<>();
        arr2.add(h.tasks.get(1));

        HashMap<TaskStatus, ArrayList<ProjectTask>> tasksByStatus = new HashMap<>();

        tasksByStatus.put(TaskStatus.COMPLETED, arr1);
        tasksByStatus.put(TaskStatus.TODO, arr2);

        PTAnalytics analytics = new PTAnalytics(h.tasks);

        assertEquals(tasksByStatus, analytics.tasksByStatus());
    }

    @Test
    public void testUniqueCategories(){
        Helper h = new Helper();

        PTAnalytics analytics = new PTAnalytics(h.tasks);

        HashSet<String> uniqueCategories = new HashSet<>();

        uniqueCategories.add("CPU-bound");
        uniqueCategories.add("IO-bound");

        assertEquals(uniqueCategories, analytics.uniqueCategories());
    }

    @Test
    public void testSortByHours() {
        Helper h = new Helper();
        ArrayList<ProjectTask> originalTasks = new ArrayList<>(h.tasks);

        PTAnalytics analytics = new PTAnalytics(h.tasks);

        ArrayList<ProjectTask> expected = new ArrayList<>();
        expected.add(h.tasks.get(1));
        expected.add(h.tasks.get(0));

        List<ProjectTask> actual = analytics.sortByEstimatedHours(h.tasks);

        assertEquals(expected, actual);
        assertEquals(originalTasks, h.tasks);
    }

}
