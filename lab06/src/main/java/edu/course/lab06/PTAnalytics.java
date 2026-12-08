package edu.course.lab06;

import java.util.*;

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


    public List<ProjectTask> sortByEstimatedHours(List<ProjectTask> tasks) {
        if (tasks == null || tasks.isEmpty()) {
            return new ArrayList<>();
        }

        List<ProjectTask> copy = new ArrayList<>(tasks);
        Comparator<ProjectTask> byHours = Comparator.comparingInt(ProjectTask::getEstimatedHours);

        quickSort(copy, 0, copy.size() - 1, byHours);
        return copy;
    }

    private void quickSort(List<ProjectTask> arr, int low, int high, Comparator<ProjectTask> comparator) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high, comparator);

            quickSort(arr, low, pivotIndex - 1, comparator);
            quickSort(arr, pivotIndex + 1, high, comparator);
        }
    }

    private int partition(List<ProjectTask> arr, int low, int high, Comparator<ProjectTask> comparator) {
        ProjectTask pivot = arr.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (comparator.compare(arr.get(j), pivot) <= 0) {
                i++;
                Collections.swap(arr, i, j);
            }
        }

        Collections.swap(arr, i + 1, high);
        return i + 1;
    }


}
