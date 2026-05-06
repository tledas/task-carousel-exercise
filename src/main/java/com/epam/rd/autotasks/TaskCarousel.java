package com.epam.rd.autotasks;

public class TaskCarousel {

 import java.util.ArrayList;
import java.util.List;

    public class TaskCarousel {

        private final int capacity;
        private final List<Task> tasks = new ArrayList<>();
        private int currentIndex = 0;

        public TaskCarousel(int capacity) {
            this.capacity = capacity;
        }

        public boolean isEmpty() {
            return tasks.isEmpty();
        }

        public boolean isFull() {
            return tasks.size() == capacity;
        }

        public boolean addTask(Task task) {
            if (task == null || task.isFinished() || isFull()) {
                return false;
            }
            tasks.add(task);
            return true;
        }

        public boolean execute() {
            if (tasks.isEmpty()) {
                return false;
            }


            if (currentIndex >= tasks.size()) {
                currentIndex = 0;
            }

            Task task = tasks.get(currentIndex);
            task.execute();


            if (task.isFinished()) {
                tasks.remove(currentIndex);


                if (currentIndex >= tasks.size()) {
                    currentIndex = 0;
                }
            } else {

                currentIndex = (currentIndex + 1) % tasks.size();
            }

            return true;
        }
    }

}
