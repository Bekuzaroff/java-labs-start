package edu.course.lab06;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

public class PTAnalytics {
    public ArrayList<ProjectTask> tasks;
    public PTAnalytics(ArrayList<ProjectTask> tasks){
        this.tasks = tasks;
    }

    public HashMap<TaskStatus, ArrayList<ProjectTask>> tasksByStatus() {
        HashMap<TaskStatus, ArrayList<ProjectTask>> taskByStatus = new HashMap<>();


        for (ProjectTask task : this.tasks) {
            if(!taskByStatus.containsKey(task.getStatus())){
                taskByStatus.put(task.getStatus(), new ArrayList<>());
            }
            switch (task.getStatus()) {
                case TODO -> taskByStatus.get(TaskStatus.TODO).add(task);
                case COMPLETED -> taskByStatus.get(TaskStatus.COMPLETED).add(task);
                case LOADING -> taskByStatus.get(TaskStatus.LOADING).add(task);
                case READY -> taskByStatus.get(TaskStatus.READY).add(task);
            }
        }

        return taskByStatus;
    }

    public HashSet<String> uniqueCategories(){
        HashSet<String> categories = new HashSet<>();

        for (ProjectTask task : this.tasks){
            categories.add(task.getCategory());
        }

        return categories;
    }


    public void sortByEstimatedHours(ArrayList<ProjectTask> arr, int low, int high) {
        if (low < high) {

            int pivotIndex = partition(arr, low, high);


            sortByEstimatedHours(arr, low, pivotIndex - 1);
            sortByEstimatedHours(arr, pivotIndex + 1, high);
        }
    }

    private static int partition(ArrayList<ProjectTask> arr, int low, int high) {

        int pivot = arr.get(high).getEstimatedHours();
        int i = low - 1;
        for (int j = low; j < high; j++) {

            if (arr.get(j).getEstimatedHours() <= pivot) {
                i++;
                Collections.swap(arr, i, j);
            }
        }


        Collections.swap(arr, i + 1, high);
        return i + 1;
    }


}
