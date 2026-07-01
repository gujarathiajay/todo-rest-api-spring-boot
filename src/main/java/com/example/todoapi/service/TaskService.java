package com.example.todoapi.service;

import com.example.todoapi.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    private List<Task> tasks = new ArrayList<>();

    public List<Task> getAllTasks() {
        return tasks;
    }

    public Task addTask(Task task) {
        tasks.add(task);
        return task;
    }

    public Task updateTask(int id, Task updatedTask) {

        for (Task task : tasks) {

            if (task.getId() == id) {

                task.setTitle(updatedTask.getTitle());
                task.setCompleted(updatedTask.isCompleted());

                return task;
            }
        }

        return null;
    }

    public void deleteTask(int id) {

        tasks.removeIf(task -> task.getId() == id);
    }
}