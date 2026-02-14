package com.example.tasktracker.service;

import com.example.tasktracker.model.entity.Task;
import com.example.tasktracker.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TaskService {
    private final TaskRepository repo;

    TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public List<Task> getAllTasks(){

        return repo.findAll();
    }

    public Task getTask(Long id){
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public Task saveTask(Task t){

        return repo.save(t);
    }

    public void deleteTask(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Task existiert gar nicht!");
        }
        repo.deleteById(id);
    }
    public Task updateTask(Long id,Task t){
        Task task = getTask(id);

        task.setTitle(t.getTitle());
        task.setDescription(t.getDescription());
        task.setStatus(t.getStatus());
        task.setDueDate(t.getDueDate());

        return saveTask(task);
    }

}

